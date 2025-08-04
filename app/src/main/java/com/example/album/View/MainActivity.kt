package com.example.album

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.graphics.drawable.BitmapDrawable
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.ViewModelFactoryDsl
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.RecyclerView.LayoutManager
import com.example.album.Model.Album
import com.example.album.View.Adaper
import com.example.album.View.Add_pic
import com.example.album.View.AlbumApplication
import com.example.album.View.Convert
import com.example.album.ViewModel.AlbumViewModel
import com.example.album.ViewModel.ViewModelFactory
import com.example.album.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    lateinit var biniding : ActivityMainBinding
    lateinit var adaper: Adaper
    lateinit var resultAddLauncher: ActivityResultLauncher<Intent>
    lateinit var resultUpdateLauncher: ActivityResultLauncher<Intent>

    lateinit var viewModel: AlbumViewModel
    @SuppressLint("WrongThread")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        biniding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(biniding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        biniding.recycleView.layoutManager = LinearLayoutManager(this)
        adaper = Adaper(this)
        biniding.recycleView.adapter = adaper

        val factory = ViewModelFactory((application as AlbumApplication).repository)
        viewModel = ViewModelProvider(this,factory).get(AlbumViewModel::class.java)

        biniding.addpic.setOnClickListener {
            val intent = Intent(this , Add_pic::class.java)
            resultAddLauncher.launch(intent)
        }
        ItemTouchHelper(object : ItemTouchHelper.SimpleCallback(0, ItemTouchHelper.LEFT or ItemTouchHelper.RIGHT) {
            override fun onMove(
                recyclerView: RecyclerView,
                viewHolder: RecyclerView.ViewHolder,
                target: RecyclerView.ViewHolder
            ): Boolean {
                TODO("Not yet implemented")
            }

            override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) {
                val position = viewHolder.adapterPosition
                val album = adaper.getPic(position)
                viewModel.deleteAlbum(album)
                Toast.makeText(this@MainActivity, "Image deleted", Toast.LENGTH_SHORT).show()
            }

        }).attachToRecyclerView(biniding.recycleView)
        registerResult()
        insertManually(this)
        viewModel.getAllAlbums().observe(this, Observer { images ->

                adaper.setImage(images)

        })





    }
    fun insertManually(context: Context) {
        val drawable = context.getDrawable(R.drawable.okba1)
        val bitmap = (drawable as BitmapDrawable).bitmap

        val byteArray = Convert.convertToString(bitmap) // or Convert.convertToString(bitmap)

        viewModel.insertAlbum(
            Album(
                title = "Okba",
                description = "Li rba7 hani betmas5ir",
                imageUrl = byteArray!!
            )
        )
    }

    fun registerResult() {
        resultAddLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            val resultCode = result.resultCode
            if (resultCode == RESULT_OK) {
                val data = result.data
                if (data != null) {
                    val title = data.getStringExtra("title")
                    val description = data.getStringExtra("description")
                    val image = data.getStringExtra("image")
                    viewModel.insertAlbum(Album(title!!, description!!, image!!))
                    Toast.makeText(this, "Image added", Toast.LENGTH_SHORT).show()
                }

            }
        }
        resultUpdateLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            val resultCode = result.resultCode
            if (resultCode == RESULT_OK) {
                val data = result.data
                if (data != null) {
                    val title = data.getStringExtra("title")
                    val description = data.getStringExtra("description")
                    val image = data.getStringExtra("image")
                    val id = data.getIntExtra("id", -1)
                    if(id != -1) {
                        val album = Album(title!!, description!!, image!!)
                        album.id = id
                        viewModel.updateAlbum(album)
                        Toast.makeText(this, "Image updated", Toast.LENGTH_SHORT).show()
                    }else {
                        Toast.makeText(this, "Image not updated", Toast.LENGTH_SHORT).show()
                    }
                }
                    }

                }
    }
}