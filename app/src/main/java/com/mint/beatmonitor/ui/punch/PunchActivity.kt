package com.mint.beatmonitor.ui.punch

import android.Manifest
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.BitmapFactory
import android.nfc.NfcAdapter
import android.os.Bundle
import android.view.View
import android.view.WindowManager
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageCapture
import androidx.camera.core.ImageCaptureException
import androidx.camera.core.ImageProxy
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.core.content.ContextCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import com.mint.beatmonitor.databinding.ActivityPunchBinding
import com.mint.beatmonitor.ui.history.HistoryActivity
import com.mint.beatmonitor.ui.login.LoginActivity
import com.mint.beatmonitor.utils.ImageUtils
import java.io.File
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class PunchActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPunchBinding
    private lateinit var viewModel: PunchViewModel
    private var nfcAdapter: NfcAdapter? = null
    private lateinit var nfcPendingIntent: android.app.PendingIntent
    private var imageCapture: ImageCapture? = null
    private var nfcDispatchEnabled = false
    private var modalOpen = false

    private val permissionsLauncher = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { grants ->
        if (grants[Manifest.permission.ACCESS_FINE_LOCATION] == true) {
            viewModel.startLocationUpdates()
        } else {
            Toast.makeText(
                this, "GPS permission required for valid beat check-ins", Toast.LENGTH_LONG
            ).show()
        }
        if (grants[Manifest.permission.CAMERA] == true) {
            startCamera()
        } else {
            binding.tvCameraOff.visibility = View.VISIBLE
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPunchBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // C5: Keep screen on while officer is on patrol
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)

        // C4: Back gesture closes the modal (unless mid-submit); never leaves the screen
        onBackPressedDispatcher.addCallback(
            this,
            object : OnBackPressedCallback(true) {
                override fun handleOnBackPressed() {
                    if (modalOpen && viewModel.punchState.value != PunchState.Submitting) {
                        viewModel.closeModal()
                    }
                }
            }
        )

        viewModel = ViewModelProvider(this)[PunchViewModel::class.java]
        setupNfc()
        setupObservers()
        setupClickListeners()
        requestNeededPermissions()
    }

    private fun requestNeededPermissions() {
        val needed = mutableListOf<String>()
        if (!hasPermission(Manifest.permission.ACCESS_FINE_LOCATION)) {
            needed.add(Manifest.permission.ACCESS_FINE_LOCATION)
        }
        if (!hasPermission(Manifest.permission.CAMERA)) {
            needed.add(Manifest.permission.CAMERA)
        }
        if (needed.isNotEmpty()) {
            permissionsLauncher.launch(needed.toTypedArray())
        } else {
            startCamera()
        }
    }

    private fun hasPermission(permission: String): Boolean =
        ContextCompat.checkSelfPermission(this, permission) == PackageManager.PERMISSION_GRANTED

    // ── Camera ───────────────────────────────────────────────────────────────

    private fun startCamera() {
        binding.tvCameraOff.visibility = View.GONE
        val providerFuture = ProcessCameraProvider.getInstance(this)
        providerFuture.addListener({
            try {
                val provider = providerFuture.get()
                val preview = Preview.Builder().build().also {
                    it.setSurfaceProvider(binding.cameraPreview.surfaceProvider)
                }
                val capture = ImageCapture.Builder()
                    .setCaptureMode(ImageCapture.CAPTURE_MODE_MINIMIZE_LATENCY)
                    .build()
                provider.unbindAll()
                provider.bindToLifecycle(
                    this, CameraSelector.DEFAULT_FRONT_CAMERA, preview, capture
                )
                imageCapture = capture
            } catch (e: Exception) {
                imageCapture = null
                binding.tvCameraOff.text = "📷 Camera unavailable"
                binding.tvCameraOff.visibility = View.VISIBLE
            }
        }, ContextCompat.getMainExecutor(this))
    }

    /**
     * Capture the selfie at the moment "Check in" is pressed — the officer is
     * looking at the screen. Compressed off the main thread; null on failure
     * so the check-in still proceeds (photo is optional server-side).
     */
    private fun captureSelfie(onDone: (File?) -> Unit) {
        val capture = imageCapture
        if (capture == null) {
            Toast.makeText(this, "No selfie — camera unavailable", Toast.LENGTH_SHORT).show()
            onDone(null)
            return
        }
        capture.takePicture(
            ContextCompat.getMainExecutor(this),
            object : ImageCapture.OnImageCapturedCallback() {
                override fun onCaptureSuccess(image: ImageProxy) {
                    val rotation = image.imageInfo.rotationDegrees
                    val buffer = image.planes[0].buffer
                    val bytes = ByteArray(buffer.remaining())
                    buffer.get(bytes)
                    image.close()
                    lifecycleScope.launch(Dispatchers.IO) {
                        val file = File(
                            ImageUtils.photosDir(this@PunchActivity),
                            "selfie_${System.currentTimeMillis()}.jpg"
                        )
                        val ok = ImageUtils.compressToFile(bytes, rotation, file)
                        withContext(Dispatchers.Main) { onDone(if (ok) file else null) }
                    }
                }

                override fun onError(exception: ImageCaptureException) {
                    Toast.makeText(
                        this@PunchActivity, "No selfie — capture failed", Toast.LENGTH_SHORT
                    ).show()
                    onDone(null)
                }
            }
        )
    }

    // ── NFC: foreground dispatch only while the check-in modal is open ──────

    private fun setupNfc() {
        nfcAdapter = NfcAdapter.getDefaultAdapter(this)
        if (nfcAdapter == null) {
            showNfcDialog("NFC Not Available", "This device does not support NFC.")
            return
        }
        nfcPendingIntent = android.app.PendingIntent.getActivity(
            this, 0,
            Intent(this, javaClass).addFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP),
            android.app.PendingIntent.FLAG_MUTABLE
        )
    }

    private fun updateNfcDispatch() {
        val adapter = nfcAdapter ?: return
        val shouldListen = modalOpen &&
            lifecycle.currentState.isAtLeast(Lifecycle.State.RESUMED) &&
            adapter.isEnabled
        if (shouldListen && !nfcDispatchEnabled) {
            adapter.enableForegroundDispatch(this, nfcPendingIntent, null, null)
            nfcDispatchEnabled = true
        } else if (!shouldListen && nfcDispatchEnabled) {
            adapter.disableForegroundDispatch(this)
            nfcDispatchEnabled = false
        }
    }

    override fun onResume() {
        super.onResume()
        viewModel.startLocationUpdates()
        nfcAdapter?.let { adapter ->
            if (!adapter.isEnabled) {
                showNfcDialog("NFC Disabled", "Please enable NFC to use Beat Monitor.")
            }
        }
        updateNfcDispatch()
    }

    override fun onPause() {
        super.onPause()
        viewModel.stopLocationUpdates()
        if (nfcDispatchEnabled) {
            nfcAdapter?.disableForegroundDispatch(this)
            nfcDispatchEnabled = false
        }
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        if (intent.action == NfcAdapter.ACTION_TAG_DISCOVERED ||
            intent.action == NfcAdapter.ACTION_NDEF_DISCOVERED ||
            intent.action == NfcAdapter.ACTION_TECH_DISCOVERED
        ) {
            val tag = if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.TIRAMISU) {
                intent.getParcelableExtra(NfcAdapter.EXTRA_TAG, android.nfc.Tag::class.java)
            } else {
                @Suppress("DEPRECATION")
                intent.getParcelableExtra(NfcAdapter.EXTRA_TAG)
            }
            val tagId = tag?.id?.joinToString("") { "%02X".format(it) }
            tagId?.let { viewModel.onTagTapped(it) }
        }
    }

    // ── Observers ────────────────────────────────────────────────────────────

    private fun setupObservers() {
        viewModel.officerName.observe(this) { binding.tvOfficerName.text = it }
        viewModel.officerZone.observe(this) { binding.tvZone.text = it }

        viewModel.pendingCount.observe(this) { count ->
            if (count > 0) {
                binding.tvSyncStatus.text = "$count pending syncs"
                binding.tvSyncStatus.setTextColor(
                    ContextCompat.getColor(this, android.R.color.holo_orange_light)
                )
            } else {
                binding.tvSyncStatus.text = "All synced ✓"
                binding.tvSyncStatus.setTextColor(
                    ContextCompat.getColor(this, android.R.color.holo_green_light)
                )
            }
        }

        viewModel.todayCount.observe(this) { count ->
            binding.tvTodayCount.text = "Today: $count beats"
        }

        viewModel.locationUi.observe(this) { renderLocation(it) }

        viewModel.punchState.observe(this) { state ->
            val open = state !is PunchState.Idle && state !is PunchState.CapturingSelfie
            modalOpen = open
            binding.modalOverlay.visibility = if (open) View.VISIBLE else View.GONE
            updateNfcDispatch()
            renderPunchState(state)
        }

        // C3: Navigate to login when session expires
        viewModel.sessionExpired.observe(this) { expired ->
            if (expired) {
                startActivity(Intent(this, LoginActivity::class.java))
                finish()
            }
        }
    }

    private fun renderLocation(ui: LocationUi) {
        val fix = ui.location
        binding.tvCoords.text = fix?.let {
            "%.5f, %.5f".format(it.latitude, it.longitude)
        } ?: "—"
        binding.tvAddress.text = ui.address ?: ""
        binding.tvAddress.visibility = if (ui.address == null) View.GONE else View.VISIBLE

        when (ui.status) {
            GpsStatus.NO_PERMISSION -> {
                binding.tvGpsStatus.text = "Location permission required"
                binding.tvGpsStatus.setTextColor(ContextCompat.getColor(this, com.mint.beatmonitor.R.color.invalid_red))
            }
            GpsStatus.ACQUIRING -> {
                binding.tvGpsStatus.text = "Acquiring GPS…"
                binding.tvGpsStatus.setTextColor(ContextCompat.getColor(this, com.mint.beatmonitor.R.color.warning_yellow))
            }
            GpsStatus.GOOD -> {
                binding.tvGpsStatus.text = "GPS ready · accuracy ±${fix!!.accuracy.toInt()} m"
                binding.tvGpsStatus.setTextColor(ContextCompat.getColor(this, com.mint.beatmonitor.R.color.valid_green))
            }
            GpsStatus.POOR -> {
                val label = if (ui.lowAccuracyAllowed) "Low accuracy" else "Improving accuracy…"
                binding.tvGpsStatus.text = "$label · ±${fix!!.accuracy.toInt()} m"
                binding.tvGpsStatus.setTextColor(ContextCompat.getColor(this, com.mint.beatmonitor.R.color.warning_yellow))
            }
            GpsStatus.LOCATION_OFF -> {
                binding.tvGpsStatus.text = "Location is off — tap here to turn on GPS"
                binding.tvGpsStatus.setTextColor(ContextCompat.getColor(this, com.mint.beatmonitor.R.color.invalid_red))
            }
            GpsStatus.NO_SIGNAL -> {
                binding.tvGpsStatus.text =
                    "Couldn't get GPS signal — move to an open area or near a window, then tap ⟳ Refresh"
                binding.tvGpsStatus.setTextColor(ContextCompat.getColor(this, com.mint.beatmonitor.R.color.warning_yellow))
            }
        }

        // LOCATION_OFF is actionable: tapping the status opens location settings
        if (ui.status == GpsStatus.LOCATION_OFF) {
            binding.tvGpsStatus.setOnClickListener {
                startActivity(Intent(android.provider.Settings.ACTION_LOCATION_SOURCE_SETTINGS))
            }
        } else {
            binding.tvGpsStatus.setOnClickListener(null)
            binding.tvGpsStatus.isClickable = false
        }

        binding.tvLowAccWarning.visibility =
            if (ui.lowAccuracyAllowed) View.VISIBLE else View.GONE
        binding.btnCheckIn.isEnabled = ui.canCheckIn
        binding.btnCheckIn.alpha = if (ui.canCheckIn) 1f else 0.5f
    }

    private fun renderPunchState(state: PunchState) {
        if (!modalOpen) return
        val b = binding

        // Reset modal to a known baseline, then apply the state
        b.progressModal.visibility = View.GONE
        b.tvModalIcon.visibility = View.GONE
        b.ivModalSelfie.visibility = View.GONE
        b.modalDetails.visibility = View.GONE
        b.tvModalSubtitle.visibility = View.VISIBLE
        b.btnModalRetry.visibility = View.GONE
        b.btnModalClose.isEnabled = true
        b.btnModalClose.text = "Close"

        when (state) {
            is PunchState.WaitingForTag -> {
                b.progressModal.visibility = View.VISIBLE
                showSelfieThumb()
                b.tvModalTitle.text = "Hold device near the beat tag"
                b.tvModalSubtitle.text = if (viewModel.sessionPhotoFile() != null)
                    "Photo and location captured — now tap to check in"
                else
                    "Location captured (no selfie) — now tap to check in"
                b.btnModalClose.text = "Cancel"
            }
            is PunchState.Submitting -> {
                b.progressModal.visibility = View.VISIBLE
                b.tvModalTitle.text = "Submitting check-in…"
                b.tvModalSubtitle.text = "Validating with server"
                b.btnModalClose.isEnabled = false
            }
            is PunchState.ReacquiringGps -> {
                b.progressModal.visibility = View.VISIBLE
                b.tvModalTitle.text = "Re-acquiring GPS…"
                b.tvModalSubtitle.text = "Getting a fresh location fix"
                b.btnModalClose.isEnabled = false
            }
            is PunchState.CheckedIn -> {
                b.tvModalIcon.text = "✅"
                b.tvModalIcon.visibility = View.VISIBLE
                b.tvModalTitle.text = "Check-in recorded"
                b.tvModalSubtitle.visibility = View.GONE
                b.modalDetails.visibility = View.VISIBLE
                b.tvModalCheckpoint.text = state.checkpointName
                b.tvModalTime.text = "Time: ${state.time}"
                b.tvModalDistance.text = state.distanceMeters?.let { "Distance: $it m" } ?: ""
                b.btnModalClose.text = "Done"
                vibrateSuccess()
                playBeep()
            }
            is PunchState.TooFar -> {
                b.tvModalIcon.text = "📍"
                b.tvModalIcon.visibility = View.VISIBLE
                b.tvModalTitle.text = "Too far from checkpoint"
                b.tvModalSubtitle.text = state.distanceMeters?.let {
                    "You are $it m away. Move closer to the checkpoint, then retry."
                } ?: "Move closer to the checkpoint, then retry."
                b.btnModalRetry.visibility = View.VISIBLE
                b.btnModalClose.text = "Cancel"
                vibrateError()
            }
            is PunchState.Rejected -> {
                b.tvModalIcon.text = "🚫"
                b.tvModalIcon.visibility = View.VISIBLE
                b.tvModalTitle.text = state.title
                b.tvModalSubtitle.text = state.message
                vibrateError()
            }
            is PunchState.SavedOffline -> {
                b.tvModalIcon.text = "📴"
                b.tvModalIcon.visibility = View.VISIBLE
                b.tvModalTitle.text = "Saved offline"
                b.tvModalSubtitle.text =
                    "No connection — the check-in and photo are stored on this device and will sync automatically when online. Validity is confirmed by the server after sync."
                b.btnModalClose.text = "Done"
                vibrateSuccess()
            }
            is PunchState.Failed -> {
                b.tvModalIcon.text = "❌"
                b.tvModalIcon.visibility = View.VISIBLE
                b.tvModalTitle.text = "Check-in failed"
                b.tvModalSubtitle.text = state.message
                vibrateError()
            }
            else -> Unit
        }
    }

    private fun showSelfieThumb() {
        val file = viewModel.sessionPhotoFile() ?: return
        try {
            val bmp = BitmapFactory.decodeFile(file.absolutePath) ?: return
            binding.ivModalSelfie.setImageBitmap(bmp)
            binding.ivModalSelfie.visibility = View.VISIBLE
        } catch (e: Exception) {
            // Thumbnail is cosmetic — ignore decode failures
        }
    }

    // ── Clicks ───────────────────────────────────────────────────────────────

    private fun setupClickListeners() {
        binding.btnCheckIn.setOnClickListener {
            if (!hasPermission(Manifest.permission.CAMERA)) {
                permissionsLauncher.launch(arrayOf(Manifest.permission.CAMERA))
                return@setOnClickListener
            }
            if (viewModel.beginCheckIn()) {
                captureSelfie { file -> viewModel.onSelfieCaptured(file) }
            }
        }

        binding.btnRefreshLocation.setOnClickListener {
            if (!hasPermission(Manifest.permission.ACCESS_FINE_LOCATION)) {
                permissionsLauncher.launch(arrayOf(Manifest.permission.ACCESS_FINE_LOCATION))
            } else {
                viewModel.refreshLocation()
            }
        }

        binding.tvCameraOff.setOnClickListener {
            permissionsLauncher.launch(arrayOf(Manifest.permission.CAMERA))
        }

        binding.btnModalRetry.setOnClickListener { viewModel.retryAfterTooFar() }
        binding.btnModalClose.setOnClickListener { viewModel.closeModal() }

        binding.btnLogout.setOnClickListener {
            viewModel.logout()
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }

        binding.btnHistory.setOnClickListener {
            startActivity(Intent(this, HistoryActivity::class.java))
        }
    }

    // ── Feedback helpers ─────────────────────────────────────────────────────

    private fun vibrateSuccess() {
        val vibrator = if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.S) {
            val vm = getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as android.os.VibratorManager
            vm.defaultVibrator
        } else {
            @Suppress("DEPRECATION")
            getSystemService(Context.VIBRATOR_SERVICE) as android.os.Vibrator
        }
        vibrator.vibrate(
            android.os.VibrationEffect.createOneShot(
                200, android.os.VibrationEffect.DEFAULT_AMPLITUDE
            )
        )
    }

    private fun vibrateError() {
        val vibrator = if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.S) {
            val vm = getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as android.os.VibratorManager
            vm.defaultVibrator
        } else {
            @Suppress("DEPRECATION")
            getSystemService(Context.VIBRATOR_SERVICE) as android.os.Vibrator
        }
        vibrator.vibrate(
            android.os.VibrationEffect.createWaveform(longArrayOf(0, 100, 100, 100), -1)
        )
    }

    private fun playBeep() {
        try {
            val toneGen = android.media.ToneGenerator(
                android.media.AudioManager.STREAM_NOTIFICATION, 100
            )
            toneGen.startTone(android.media.ToneGenerator.TONE_PROP_BEEP, 150)
        } catch (e: Exception) {
            // Ignore audio errors
        }
    }

    // W6: NFC dialog opens system NFC settings instead of just dismissing
    private fun showNfcDialog(title: String, message: String) {
        androidx.appcompat.app.AlertDialog.Builder(this)
            .setTitle(title)
            .setMessage(message)
            .setPositiveButton("Open Settings") { _, _ ->
                startActivity(Intent(android.provider.Settings.ACTION_NFC_SETTINGS))
            }
            .setNegativeButton("Cancel") { _, _ -> }
            .show()
    }
}
