package com.example.cinemalog

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.cinemalog.controllers.MovieController
import com.example.cinemalog.entities.Movie
import com.example.cinemalog.utils.GenreUtil

class SearchActivity : AppCompatActivity() {

    private lateinit var edtSearch: EditText
    private lateinit var spinnerGenreFilter: Spinner
    private lateinit var btnClearFilters: Button
    private lateinit var txtResultsCount: TextView
    private lateinit var txtEmptyResults: TextView
    private lateinit var recyclerViewResults: RecyclerView

    private lateinit var movieAdapter: MovieAdapter
    private var movieList = mutableListOf<Movie>()
    private var allMovies = listOf<Movie>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_search)

        setSupportActionBar(findViewById(R.id.toolbar))
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = getString(R.string.search)

        initViews()
        setupGenreSpinner()
        setupRecyclerView()
        setupListeners()

        loadAllMovies()
    }

    private fun initViews() {
        edtSearch = findViewById(R.id.edtSearch)
        spinnerGenreFilter = findViewById(R.id.spinnerGenreFilter)
        btnClearFilters = findViewById(R.id.btnClearFilters)
        txtResultsCount = findViewById(R.id.txtResultsCount)
        txtEmptyResults = findViewById(R.id.txtEmptyResults)
        recyclerViewResults = findViewById(R.id.recyclerViewResults)
    }

    private fun setupGenreSpinner() {
        val genres = mutableListOf(getString(R.string.all_genres))
        genres.addAll(GenreUtil.getAllGenres())

        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, genres)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerGenreFilter.adapter = adapter
    }

    private fun setupRecyclerView() {
        recyclerViewResults.layoutManager = LinearLayoutManager(this)
        movieAdapter = MovieAdapter(
            movieList,
            onItemClick = { movie -> openMovieDetail(movie) },
            onEditClick = { movie -> openEditMovie(movie) },
            onDeleteClick = { movie -> showDeleteDialog(movie) }
        )
        recyclerViewResults.adapter = movieAdapter
    }

    private fun setupListeners() {
        edtSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                filterMovies()
            }
        })

        spinnerGenreFilter.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                filterMovies()
            }
            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        btnClearFilters.setOnClickListener {
            clearFilters()
        }
    }

    private fun loadAllMovies() {
        allMovies = MovieController.getAllMovies()
        filterMovies()
    }

    private fun filterMovies() {
        val searchText = edtSearch.text.toString().trim()
        val selectedGenre = spinnerGenreFilter.selectedItem.toString()

        var filteredList = allMovies

        if (searchText.isNotEmpty()) {
            filteredList = filteredList.filter { movie ->
                movie.title.contains(searchText, ignoreCase = true) ||
                        movie.director.contains(searchText, ignoreCase = true)
            }
        }

        if (selectedGenre != getString(R.string.all_genres)) {
            filteredList = filteredList.filter { movie ->
                movie.genre == selectedGenre
            }
        }

        updateResults(filteredList)
    }

    private fun updateResults(results: List<Movie>) {
        movieList.clear()
        movieList.addAll(results)
        movieAdapter.notifyDataSetChanged()

        val count = results.size
        txtResultsCount.text = getString(R.string.results_found, count)

        if (results.isEmpty()) {
            recyclerViewResults.visibility = View.GONE
            txtEmptyResults.visibility = View.VISIBLE
            txtEmptyResults.text = if (edtSearch.text.isEmpty() &&
                spinnerGenreFilter.selectedItemPosition == 0) {
                getString(R.string.empty_catalog)
            } else {
                getString(R.string.no_results)
            }
        } else {
            recyclerViewResults.visibility = View.VISIBLE
            txtEmptyResults.visibility = View.GONE
        }
    }

    private fun clearFilters() {
        edtSearch.setText("")
        spinnerGenreFilter.setSelection(0)
        filterMovies()
    }

    private fun openMovieDetail(movie: Movie) {
        val intent = Intent(this, MovieDetailActivity::class.java)
        intent.putExtra("MOVIE_ID", movie.id)
        startActivity(intent)
    }

    private fun openEditMovie(movie: Movie) {
        val intent = Intent(this, AddEditMovieActivity::class.java)
        intent.putExtra("MOVIE_ID", movie.id)
        intent.putExtra("EDIT_MODE", true)
        startActivity(intent)
    }

    private fun showDeleteDialog(movie: Movie) {
        androidx.appcompat.app.AlertDialog.Builder(this)
            .setTitle(R.string.delete_movie_title)
            .setMessage(getString(R.string.delete_movie_message, movie.title))
            .setPositiveButton(R.string.delete) { _, _ ->
                deleteMovie(movie)
            }
            .setNegativeButton(R.string.cancel, null)
            .show()
    }

    private fun deleteMovie(movie: Movie) {
        val result = MovieController.deleteMovie(movie.id)
        if (result.success) {
            Toast.makeText(this, R.string.movie_deleted_success, Toast.LENGTH_SHORT).show()
            loadAllMovies()
        } else {
            Toast.makeText(this, R.string.error_deleting_movie, Toast.LENGTH_SHORT).show()
        }
    }

    override fun onResume() {
        super.onResume()
        loadAllMovies()
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}