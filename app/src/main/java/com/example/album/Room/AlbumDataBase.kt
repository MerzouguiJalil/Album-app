package com.example.album.Room

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.album.Model.Album

@Database(entities = [Album::class], version = 1)
abstract class AlbumDataBase : RoomDatabase() {

    abstract fun getDao() : AlbumDao

    companion object {
        private var Instace : AlbumDataBase? = null
        fun getDatabase(context : Context) : AlbumDataBase {
            return Instace?: synchronized(this) {
                val instace = Room.databaseBuilder(
                    context.applicationContext,
                    AlbumDataBase::class.java,
                    "album_database"
                ).build()
                Instace = instace
                instace
            }
        }
    }
}