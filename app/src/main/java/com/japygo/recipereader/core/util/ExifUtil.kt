package com.japygo.recipereader.core.util

import android.content.Context
import android.net.Uri
import androidx.exifinterface.media.ExifInterface
import java.io.InputStream

object ExifUtil {
    fun getExifInfo(context: Context, uri: Uri): Map<String, String> {
        val exifInfo = mutableMapOf<String, String>()
        var inputStream: InputStream? = null
        try {
            inputStream = context.contentResolver.openInputStream(uri)
            if (inputStream != null) {
                val exif = ExifInterface(inputStream)

                // Extract common EXIF tags
                exif.getAttribute(ExifInterface.TAG_DATETIME)
                    ?.let { exifInfo["Date Information"] = it }
                exif.getAttribute(ExifInterface.TAG_MAKE)?.let { exifInfo["Camera Make"] = it }
                exif.getAttribute(ExifInterface.TAG_MODEL)?.let { exifInfo["Camera Model"] = it }
                exif.getAttribute(ExifInterface.TAG_F_NUMBER)
                    ?.let { exifInfo["Focal Ration"] = "f/$it" }
                exif.getAttribute(ExifInterface.TAG_EXPOSURE_TIME)
                    ?.let { exifInfo["Shutter Speed"] = "${it}s" }
                exif.getAttribute(ExifInterface.TAG_ISO_SPEED_RATINGS)?.let { exifInfo["ISO"] = it }
                exif.getAttribute(ExifInterface.TAG_FOCAL_LENGTH)
                    ?.let { exifInfo["Focal Length"] = "${it}mm" }

                // Add image dimensions
                val width = exif.getAttribute(ExifInterface.TAG_IMAGE_WIDTH)
                val height = exif.getAttribute(ExifInterface.TAG_IMAGE_LENGTH)
                if (width != null && height != null) {
                    exifInfo["Resolution"] = "$width x $height"
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
        } finally {
            inputStream?.close()
        }
        return exifInfo
    }
}
