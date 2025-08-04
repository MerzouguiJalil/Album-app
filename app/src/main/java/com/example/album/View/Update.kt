package com.example.album.View

import android.content.Intent
import android.graphics.Bitmap
import android.graphics.ImageDecoder
import android.os.Build
import android.os.Bundle
import android.provider.MediaStore
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.album.R
import com.example.album.databinding.ActivityMainBinding
import com.example.album.databinding.ActivityUpdateBinding

class Update : AppCompatActivity() {
    lateinit var binding: ActivityUpdateBinding
    lateinit var resultLauncher: ActivityResultLauncher<Intent>
    var sel :Boolean = false
    lateinit var selectedImg : Bitmap


    var id : Int = -1
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityUpdateBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        set()
        binding.toolbar.setNavigationOnClickListener{
            finish()
        }

        registerForActivityResult()
        binding.Select.setOnClickListener {
            if(CheckPermission().checkPermission(this)){
                val intent = Intent(Intent.ACTION_PICK, android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
                resultLauncher.launch(intent)
            }else {
                if(android.os.Build.VERSION.SDK_INT >= 33){
                    ActivityCompat.requestPermissions(this , arrayOf(android.Manifest.permission.READ_MEDIA_IMAGES),1)
                } else {
                    ActivityCompat.requestPermissions(this , arrayOf(android.Manifest.permission.READ_EXTERNAL_STORAGE),1)
                }
            }
        }
        binding.submit.setOnClickListener {
            if(sel) {
                val text: String = binding.title.text.toString()
                val description: String = binding.Descr.text.toString()
                val img = Convert.convertToString(selectedImg)
                val intent = Intent()
                intent.putExtra("title", text)
                intent.putExtra("description", description)
                intent.putExtra("image", img)
                intent.putExtra("id", id)
                setResult(RESULT_OK, intent)
                finish()

            }else{
                Toast.makeText(this , "Select a picture" , Toast.LENGTH_SHORT).show()
            }
        }

    }

    fun set() {
        binding.title.setText(intent.getStringExtra("title"))
        binding.Descr.setText(intent.getStringExtra("description"))
        intent.getStringExtra("image")?.let {
            binding.Select.setImageBitmap(Convert.convertToBitmap(it))
        }
        id = intent.getIntExtra("id", -1)

    }
    fun registerForActivityResult(){
        resultLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            val resultCode = result.resultCode
            val imageData = result.data
            if(resultCode == RESULT_OK && imageData != null){
                val imageUri = imageData.data
                imageUri?.let {
                    selectedImg = if(Build.VERSION.SDK_INT >= 28){
                        val source = ImageDecoder.createSource(contentResolver, it)
                        ImageDecoder.decodeBitmap(source)
                    } else {
                        MediaStore.Images.Media.getBitmap(contentResolver, it)
                    }
                    binding.Select.setImageBitmap(selectedImg) // ✅ METTRE ICI !
                    sel = true
                }
            }
        }
    }


    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray,
        deviceId: Int
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults, deviceId)
        if(requestCode == 1 && grantResults.isNotEmpty() && grantResults[0] == android.content.pm.PackageManager.PERMISSION_GRANTED){
            val intent = Intent(Intent.ACTION_PICK, android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
            resultLauncher.launch(intent)
        }
    }
}