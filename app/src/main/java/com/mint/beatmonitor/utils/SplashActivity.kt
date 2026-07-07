package com.mint.beatmonitor.utils

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.mint.beatmonitor.R
import com.mint.beatmonitor.ui.login.LoginActivity
import com.mint.beatmonitor.ui.punch.PunchActivity
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class SplashActivity : AppCompatActivity() {

    private lateinit var prefsManager: PrefsManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)
        prefsManager = PrefsManager(this)

        lifecycleScope.launch {
            delay(1500)
            if (prefsManager.isLoggedIn()) {
                startActivity(Intent(this@SplashActivity, PunchActivity::class.java))
            } else {
                startActivity(Intent(this@SplashActivity, LoginActivity::class.java))
            }
            finish()
        }
    }
}
