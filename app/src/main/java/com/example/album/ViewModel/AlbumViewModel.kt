package com.example.album.ViewModel

import androidx.annotation.WorkerThread
import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.album.Model.Album
import com.example.album.Repository.AlbumRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class AlbumViewModel(private val albumRepository: AlbumRepository) : ViewModel() {
    private var myAllNotes: LiveData<List<Album>> = albumRepository.getAllAlbums()

    @WorkerThread
    fun insertAlbum(album: Album) = viewModelScope.launch(Dispatchers.IO) {
        albumRepository.insertAlbum(album)
    }
    @WorkerThread
    fun updateAlbum(album: Album) = viewModelScope.launch(Dispatchers.IO) {
        albumRepository.updateAlbum(album)
    }
    @WorkerThread
    fun deleteAlbum(album: Album) = viewModelScope.launch(Dispatchers.IO) {
        albumRepository.deleteAlbum(album)
    }
    @WorkerThread
    fun getAllAlbums(): LiveData<List<Album>> {
        return myAllNotes
    }


}

class ViewModelFactory(private val albumRepository: AlbumRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(AlbumViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return AlbumViewModel(albumRepository) as T
        }else{
            throw IllegalArgumentException("Unknown ViewModel class")
        }

        }
}