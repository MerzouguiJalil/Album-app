package com.example.album.Repository

import androidx.lifecycle.LiveData
import com.example.album.Model.Album
import com.example.album.Room.AlbumDao

class AlbumRepository(private val albumDao: AlbumDao) {
    suspend fun insertAlbum(album: Album) {
        albumDao.insertAlbum(album)
    }

    suspend fun updateAlbum(album: Album) {
        albumDao.updateAlbum(album)
    }

    suspend fun deleteAlbum(album: Album) {
        albumDao.deleteAlbum(album)
    }

     fun getAllAlbums(): LiveData<List<Album>> {
        return albumDao.getAllAlbums()
    }
}