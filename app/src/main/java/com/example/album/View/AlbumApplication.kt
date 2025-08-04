package com.example.album.View

import android.app.Application
import com.example.album.Repository.AlbumRepository
import com.example.album.Room.AlbumDataBase

class AlbumApplication : Application() {

    val database by lazy { AlbumDataBase.getDatabase(this) }
    val repository by lazy { AlbumRepository(database.getDao()) }

}