package com.mint.beatmonitor.utils

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Matrix
import java.io.File

object ImageUtils {

    private const val PHOTOS_DIR = "checkin_photos"

    fun photosDir(context: android.content.Context): File =
        File(context.filesDir, PHOTOS_DIR).apply { mkdirs() }

    /**
     * Decode a captured JPEG, downscale to max [Constants.PHOTO_MAX_DIMENSION_PX]
     * on the longest side, apply the sensor rotation, and write it to [outFile]
     * as JPEG at [Constants.PHOTO_JPEG_QUALITY]. Returns false on any failure.
     */
    fun compressToFile(jpegBytes: ByteArray, rotationDegrees: Int, outFile: File): Boolean {
        return try {
            // Bounds-only pass to pick a power-of-two sample size near the target
            val bounds = BitmapFactory.Options().apply { inJustDecodeBounds = true }
            BitmapFactory.decodeByteArray(jpegBytes, 0, jpegBytes.size, bounds)
            if (bounds.outWidth <= 0 || bounds.outHeight <= 0) return false

            val maxDim = Constants.PHOTO_MAX_DIMENSION_PX
            var sampleSize = 1
            while (maxOf(bounds.outWidth, bounds.outHeight) / (sampleSize * 2) >= maxDim) {
                sampleSize *= 2
            }

            val opts = BitmapFactory.Options().apply { inSampleSize = sampleSize }
            var bitmap = BitmapFactory.decodeByteArray(jpegBytes, 0, jpegBytes.size, opts)
                ?: return false

            // Exact scale down to the target if sampling left it larger
            val longest = maxOf(bitmap.width, bitmap.height)
            if (longest > maxDim) {
                val scale = maxDim.toFloat() / longest
                val scaled = Bitmap.createScaledBitmap(
                    bitmap,
                    (bitmap.width * scale).toInt().coerceAtLeast(1),
                    (bitmap.height * scale).toInt().coerceAtLeast(1),
                    true
                )
                if (scaled != bitmap) bitmap.recycle()
                bitmap = scaled
            }

            if (rotationDegrees != 0) {
                val matrix = Matrix().apply { postRotate(rotationDegrees.toFloat()) }
                val rotated = Bitmap.createBitmap(
                    bitmap, 0, 0, bitmap.width, bitmap.height, matrix, true
                )
                if (rotated != bitmap) bitmap.recycle()
                bitmap = rotated
            }

            outFile.outputStream().use { stream ->
                bitmap.compress(Bitmap.CompressFormat.JPEG, Constants.PHOTO_JPEG_QUALITY, stream)
            }
            bitmap.recycle()
            true
        } catch (e: Exception) {
            android.util.Log.e("ImageUtils", "Selfie compression failed: ${e.message}")
            outFile.delete()
            false
        }
    }

    fun deletePhoto(path: String?) {
        if (path.isNullOrEmpty()) return
        try {
            File(path).delete()
        } catch (e: Exception) {
            // Best-effort cleanup; an orphaned file is harmless
        }
    }
}
