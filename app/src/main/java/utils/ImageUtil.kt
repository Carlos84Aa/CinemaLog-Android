package com.example.cinemalog.utils

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.util.Base64
import java.io.ByteArrayOutputStream
import java.io.InputStream

/**
 * ImageUtil object
 * Provides utility methods for image/bitmap operations
 * Simplified version without ExifInterface
 */
object ImageUtil {

    private const val MAX_WIDTH = 800
    private const val MAX_HEIGHT = 1200

    /**
     * Decodes a bitmap from URI with size constraints
     */
    fun decodeBitmapFromUri(context: Context, uri: Uri): Bitmap? {
        return try {
            val input: InputStream? = context.contentResolver.openInputStream(uri)
            if (input == null) return null

            // First decode with inJustDecodeBounds=true to check dimensions
            val options = BitmapFactory.Options()
            options.inJustDecodeBounds = true
            BitmapFactory.decodeStream(input, null, options)
            input.close()

            // Calculate inSampleSize
            options.inSampleSize = calculateInSampleSize(options, MAX_WIDTH, MAX_HEIGHT)

            // Decode bitmap with inSampleSize set
            options.inJustDecodeBounds = false
            val newInput = context.contentResolver.openInputStream(uri)
            val bitmap = BitmapFactory.decodeStream(newInput, null, options)
            newInput?.close()

            bitmap
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    /**
     * Calculates sample size for bitmap decoding
     */
    private fun calculateInSampleSize(
        options: BitmapFactory.Options,
        reqWidth: Int,
        reqHeight: Int
    ): Int {
        val height = options.outHeight
        val width = options.outWidth
        var inSampleSize = 1

        if (height > reqHeight || width > reqWidth) {
            val halfHeight = height / 2
            val halfWidth = width / 2

            while (halfHeight / inSampleSize >= reqHeight &&
                halfWidth / inSampleSize >= reqWidth) {
                inSampleSize *= 2
            }
        }

        return inSampleSize
    }

    /**
     * Scales a bitmap to fit within max dimensions while maintaining aspect ratio
     */
    fun scaleBitmap(bitmap: Bitmap?, maxWidth: Int, maxHeight: Int): Bitmap? {
        if (bitmap == null) return null

        val width = bitmap.width
        val height = bitmap.height

        val ratioBitmap = width.toFloat() / height.toFloat()
        val ratioMax = maxWidth.toFloat() / maxHeight.toFloat()

        var finalWidth = maxWidth
        var finalHeight = maxHeight

        if (ratioMax > ratioBitmap) {
            finalWidth = (maxHeight.toFloat() * ratioBitmap).toInt()
        } else {
            finalHeight = (maxWidth.toFloat() / ratioBitmap).toInt()
        }

        return Bitmap.createScaledBitmap(bitmap, finalWidth, finalHeight, true)
    }

    /**
     * Converts bitmap to Base64 string for storage/transmission
     */
    fun bitmapToBase64(bitmap: Bitmap?): String? {
        if (bitmap == null) return null

        val byteArrayOutputStream = ByteArrayOutputStream()
        bitmap.compress(Bitmap.CompressFormat.JPEG, 80, byteArrayOutputStream)
        val byteArray = byteArrayOutputStream.toByteArray()
        return Base64.encodeToString(byteArray, Base64.DEFAULT)
    }

    /**
     * Converts Base64 string back to bitmap
     */
    fun base64ToBitmap(base64String: String?): Bitmap? {
        if (base64String.isNullOrEmpty()) return null

        return try {
            val decodedBytes = Base64.decode(base64String, Base64.DEFAULT)
            BitmapFactory.decodeByteArray(decodedBytes, 0, decodedBytes.size)
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    /**
     * Compresses bitmap to reduce memory usage
     */
    fun compressBitmap(bitmap: Bitmap?, quality: Int): Bitmap? {
        if (bitmap == null) return null

        val stream = ByteArrayOutputStream()
        bitmap.compress(Bitmap.CompressFormat.JPEG, quality, stream)
        val byteArray = stream.toByteArray()
        return BitmapFactory.decodeByteArray(byteArray, 0, byteArray.size)
    }

    /**
     * Checks if bitmap size is within acceptable limits
     */
    fun isBitmapSizeAcceptable(bitmap: Bitmap?): Boolean {
        if (bitmap == null) return false

        val width = bitmap.width
        val height = bitmap.height
        val bytes = bitmap.byteCount
        val maxBytes = 5 * 1024 * 1024 // 5 MB

        return width <= MAX_WIDTH * 2 && height <= MAX_HEIGHT * 2 && bytes <= maxBytes
    }
}