package com.example.cinemalog

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.cinemalog.entities.Movie

/**
 * MovieAdapter - RecyclerView adapter for displaying movie list
 */
class MovieAdapter(
    private val movies: List<Movie>,
    private val onItemClick: (Movie) -> Unit,
    private val onEditClick: (Movie) -> Unit,
    private val onDeleteClick: (Movie) -> Unit
) : RecyclerView.Adapter<MovieAdapter.MovieViewHolder>() {

    inner class MovieViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgPoster: ImageView = itemView.findViewById(R.id.imgPoster)
        val txtTitle: TextView = itemView.findViewById(R.id.txtTitle)
        val txtYear: TextView = itemView.findViewById(R.id.txtYear)
        val txtGenre: TextView = itemView.findViewById(R.id.txtGenre)
        val txtRating: TextView = itemView.findViewById(R.id.txtRating)
        val btnEdit: ImageButton = itemView.findViewById(R.id.btnEdit)
        val btnDelete: ImageButton = itemView.findViewById(R.id.btnDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MovieViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_movie, parent, false)
        return MovieViewHolder(view)
    }

    override fun onBindViewHolder(holder: MovieViewHolder, position: Int) {
        val movie = movies[position]

        // Set data
        holder.txtTitle.text = movie.title
        holder.txtYear.text = movie.year.toString()
        holder.txtGenre.text = movie.genre
        holder.txtRating.text = movie.getRatingStars()

        // Set poster image
        if (movie.poster != null) {
            holder.imgPoster.setImageBitmap(movie.poster)
        } else {
            holder.imgPoster.setImageResource(android.R.drawable.ic_menu_gallery)
        }

        // Set click listeners
        holder.itemView.setOnClickListener {
            onItemClick(movie)
        }

        holder.btnEdit.setOnClickListener {
            onEditClick(movie)
        }

        holder.btnDelete.setOnClickListener {
            onDeleteClick(movie)
        }
    }

    override fun getItemCount(): Int = movies.size
}