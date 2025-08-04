package com.example.album.View

import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.os.Build
import android.util.Base64
import java.io.ByteArrayOutputStream

class Convert {
    companion object {

        fun convertToString(bitmap: Bitmap): String? {
            val stream = ByteArrayOutputStream()
            val resultCompress = bitmap.compress(Bitmap.CompressFormat.PNG, 100, stream)
            return if (resultCompress) {
                val byteArray = stream.toByteArray()
                // Utilise toujours android.util.Base64 pour compatibilité
                Base64.encodeToString(byteArray, Base64.DEFAULT)
            } else {
                null
            }
        }

        fun convertToBitmap(base64String: String): Bitmap {
            // Utilise android.util.Base64 pour éviter les problèmes sur Android < 26
            val decodedBytes = Base64.decode(base64String, Base64.DEFAULT)
            return BitmapFactory.decodeByteArray(decodedBytes, 0, decodedBytes.size)
        }
    }
}
