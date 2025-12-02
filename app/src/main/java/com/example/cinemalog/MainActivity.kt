package com.example.cinemalog

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.cinemalog.controllers.MovieController
import com.example.cinemalog.entities.Movie
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var fabAddMovie: FloatingActionButton
    private lateinit var movieAdapter: MovieAdapter
    private var movieList = mutableListOf<Movie>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        setSupportActionBar(findViewById(R.id.toolbar))
        supportActionBar?.title = getString(R.string.movie_list_title)

        initViews()
        setupRecyclerView()
        setupFab()
        loadMovies()
    }

    private fun initViews() {
        recyclerView = findViewById(R.id.recyclerViewMovies)
        fabAddMovie = findViewById(R.id.fabAddMovie)
    }

    private fun setupRecyclerView() {
        recyclerView.layoutManager = LinearLayoutManager(this)
        movieAdapter = MovieAdapter(
            movieList,
            onItemClick = { movie -> openMovieDetail(movie) },
            onEditClick = { movie -> openEditMovie(movie) },
            onDeleteClick = { movie -> showDeleteDialog(movie) }
        )
        recyclerView.adapter = movieAdapter
    }

    private fun setupFab() {
        fabAddMovie.setOnClickListener {
            openAddMovie()
        }
    }

    private fun loadMovies() {
        movieList.clear()
        movieList.addAll(MovieController.getAllMovies())
        movieAdapter.notifyDataSetChanged()

        if (movieList.isEmpty()) {
            Toast.makeText(this, R.string.empty_catalog, Toast.LENGTH_SHORT).show()
        }
    }

    private fun openAddMovie() {
        val intent = Intent(this, AddEditMovieActivity::class.java)
        startActivity(intent)
    }

    private fun openEditMovie(movie: Movie) {
        val intent = Intent(this, AddEditMovieActivity::class.java)
        intent.putExtra("MOVIE_ID", movie.id)
        intent.putExtra("EDIT_MODE", true)
        startActivity(intent)
    }

    private fun openMovieDetail(movie: Movie) {
        val intent = Intent(this, MovieDetailActivity::class.java)
        intent.putExtra("MOVIE_ID", movie.id)
        startActivity(intent)
    }

    private fun showDeleteDialog(movie: Movie) {
        val builder = androidx.appcompat.app.AlertDialog.Builder(this)
        builder.setTitle(R.string.delete_movie_title)
        builder.setMessage(getString(R.string.delete_movie_message, movie.title))
        builder.setPositiveButton(R.string.delete) { _, _ ->
            deleteMovie(movie)
        }
        builder.setNegativeButton(R.string.cancel, null)
        builder.show()
    }

    private fun deleteMovie(movie: Movie) {
        val result = MovieController.deleteMovie(movie.id)
        if (result.success) {
            Toast.makeText(this, R.string.movie_deleted_success, Toast.LENGTH_SHORT).show()
            loadMovies()
        } else {
            Toast.makeText(this, R.string.error_deleting_movie, Toast.LENGTH_SHORT).show()
        }
    }

    override fun onResume() {
        super.onResume()
        loadMovies()
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_search -> {
                val intent = Intent(this, SearchActivity::class.java)
                startActivity(intent)
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}