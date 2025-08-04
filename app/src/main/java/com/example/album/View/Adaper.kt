package com.example.album.View

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.example.album.MainActivity
import com.example.album.Model.Album
import com.example.album.R

class Adaper(val activity: MainActivity) : RecyclerView.Adapter<Adaper.resViewHolder>() {


    var myAllAlbums :  List<Album> = ArrayList()

    fun setImage(image : List<Album>) {
        myAllAlbums = image
        notifyDataSetChanged()
    }
    class resViewHolder(val itemView : View) : ViewHolder(itemView) {
        val title : TextView = itemView.findViewById(R.id.title)
        val description : TextView = itemView.findViewById(R.id.description)
        val image : ImageView = itemView.findViewById(R.id.imageView)
        val card : CardView = itemView.findViewById(R.id.cardView)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): resViewHolder {
        val view : View = LayoutInflater.from(parent.context).inflate(R.layout.component,parent,false)
        return resViewHolder(view)
    }

    override fun getItemCount(): Int {
        return myAllAlbums.size
    }

    override fun onBindViewHolder(holder: resViewHolder, position: Int) {
        val image = myAllAlbums[position]

        holder.title.text = myAllAlbums[position].title
        holder.description.text = myAllAlbums[position].description
        val imageAsBitmap = Convert.convertToBitmap(image.imageUrl)
        holder.image.setImageBitmap(imageAsBitmap)
        holder.card.setOnClickListener {
            val intent = Intent(holder.itemView.context, Update::class.java)
            intent.putExtra("title" ,myAllAlbums[position].title)
            intent.putExtra("description" ,myAllAlbums[position].description)
            intent.putExtra("image" ,myAllAlbums[position].imageUrl)
            intent.putExtra("id" , myAllAlbums[position].id)
            activity.resultUpdateLauncher.launch(intent)
        }

    }
    fun getPic(position: Int) : Album {
        return myAllAlbums[position]
    }
}