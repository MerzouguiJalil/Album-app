package com.example.album.View

import android.content.Context
import android.os.Build
import androidx.core.content.ContextCompat
import java.util.jar.Manifest

class CheckPermission {
    fun checkPermission(context : Context) : Boolean{
         return if(Build.VERSION.SDK_INT >= 33){
            ContextCompat.checkSelfPermission(context , android.Manifest.permission.READ_MEDIA_IMAGES) == android.content.pm.PackageManager.PERMISSION_GRANTED
         }else {
             ContextCompat.checkSelfPermission(context , android.Manifest.permission.READ_EXTERNAL_STORAGE) == android.content.pm.PackageManager.PERMISSION_GRANTED
         }
    }

}