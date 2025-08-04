package com.example.album.Model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "albums")
class Album(val title : String, val description : String, val imageUrl : String) {
    @PrimaryKey(autoGenerate = true)
    var id : Int = 0

}