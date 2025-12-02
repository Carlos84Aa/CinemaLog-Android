package com.example.cinemalog

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.cinemalog.controllers.MovieController
import com.example.cinemalog.entities.Movie
import com.example.cinemalog.utils.DateUtil

class MovieDetailActivity : AppCompatActivity() {

    private lateinit var imgPosterDetail: ImageView
    private lateinit var txtTitleDetail: TextView
    private lateinit var txtYearDetail: TextView
    private lateinit var txtGenreDetail: TextView
    private lateinit var txtDirectorDetail: TextView
    private lateinit var txtRatingDetail: TextView
    private lateinit var txtSynopsisDetail: TextView
    private lateinit var txtDateAdded: TextView

    private var currentMovie: Movie? = null
    private var movieId: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_movie_detail)

        movieId = intent.getStringExtra("MOVIE_ID")

        if (movieId == null) {
            Toast.makeText(this, R.string.error_no_movie_found, Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        setSupportActionBar(findViewById(R.id.toolbar))
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = getString(R.string.movie_details)

        initViews()
        loadMovieDetails()
    }

    private fun initViews() {
        imgPosterDetail = findViewById(R.id.imgPosterDetail)
        txtTitleDetail = findViewById(R.id.txtTitleDetail)
        txtYearDetail = findViewById(R.id.txtYearDetail)
        txtGenreDetail = findViewById(R.id.txtGenreDetail)
        txtDirectorDetail = findViewById(R.id.txtDirectorDetail)
        txtRatingDetail = findViewById(R.id.txtRatingDetail)
        txtSynopsisDetail = findViewById(R.id.txtSynopsisDetail)
        txtDateAdded = findViewById(R.id.txtDateAdded)
    }

    private fun loadMovieDetails() {
        currentMovie = MovieController.getMovie(movieId!!)

        if (currentMovie == null) {
            Toast.makeText(this, R.string.error_no_movie_found, Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        displayMovieData()
    }

    private fun displayMovieData() {
        currentMovie?.let { movie ->
            txtTitleDetail.text = movie.title
            txtYearDetail.text = movie.year.toString()
            txtGenreDetail.text = movie.genre

            if (movie.director.isNotBlank()) {
                txtDirectorDetail.text = movie.director
            } else {
                txtDirectorDetail.text = getString(R.string.no_director)
            }

            txtRatingDetail.text = movie.getRatingStars()

            if (movie.synopsis.isNotBlank()) {
                txtSynopsisDetail.text = movie.synopsis
            } else {
                txtSynopsisDetail.text = getString(R.string.no_synopsis)
            }

            val dateStr = DateUtil.formatDateFull(movie.dateAdded)
            txtDateAdded.text = getString(R.string.date_added, dateStr)

            if (movie.poster != null) {
                imgPosterDetail.setImageBitmap(movie.poster)
            } else {
                imgPosterDetail.setImageResource(android.R.drawable.ic_menu_gallery)
            }
        }
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_detail, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_edit -> {
                editMovie()
                true
            }
            R.id.action_delete -> {
                showDeleteDialog()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    private fun editMovie() {
        val intent = Intent(this, AddEditMovieActivity::class.java)
        intent.putExtra("MOVIE_ID", movieId)
        intent.putExtra("EDIT_MODE", true)
        startActivity(intent)
    }

    private fun showDeleteDialog() {
        currentMovie?.let { movie ->
            AlertDialog.Builder(this)
                .setTitle(R.string.delete_movie_title)
                .setMessage(getString(R.string.delete_movie_message, movie.title))
                .setPositiveButton(R.string.delete) { _, _ ->
                    deleteMovie()
                }
                .setNegativeButton(R.string.cancel, null)
                .show()
        }
    }

    private fun deleteMovie() {
        val result = MovieController.deleteMovie(movieId!!)
        if (result.success) {
            Toast.makeText(this, R.string.movie_deleted_success, Toast.LENGTH_SHORT).show()
            finish()
        } else {
            Toast.makeText(this, R.string.error_deleting_movie, Toast.LENGTH_SHORT).show()
        }
    }

    override fun onResume() {
        super.onResume()
        if (movieId != null) {
            loadMovieDetails()
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}