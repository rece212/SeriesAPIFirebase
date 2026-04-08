package com.example.seriesapifirebase

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class TvShowAdapter(
    private val shows:List<TvShow>,
    private val onFavoriteClick:(TvShow)-> Unit): RecyclerView.Adapter<TvShowAdapter.ShowViewHolder>() {
    class ShowViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvShowName: TextView = view.findViewById(R.id.tvShowName)
        val btnFavorite: Button = view.findViewById(R.id.btnFavorite)
        val imgPoster: ImageView = view.findViewById(R.id.imgPoster)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ShowViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(
            R.layout.item_tv_show, parent, false
        )
        return ShowViewHolder(view)
    }

    override fun onBindViewHolder(holder: ShowViewHolder, position: Int) {
        val show = shows[position]
        holder.tvShowName.text = show.name

        // 1. Ask Glide to take the URL and load it into the ImageView
        Glide.with(holder.itemView.context)
            .load(show.getImageURL())
            .placeholder(android.R.drawable.progress_horizontal) // Optional: shows a tiny loading graphic
            .error(android.R.drawable.stat_notify_error)         // Optional: shows an error icon if URL is broken
            .into(holder.imgPoster)
        // Trigger the lambda function we passed in from the Fragment
        holder.btnFavorite.setOnClickListener {
            onFavoriteClick(show)
        }

    }

    override fun getItemCount(): Int {
        return shows.size
    }
}