package com.example.cinemalog.data

import com.example.cinemalog.entities.Movie

/**
 * MemoryDataManager class
 * Implementation of DataManager interface using in-memory storage (ArrayList)
 * Singleton pattern to ensure only one instance exists
 */
object MemoryDataManager : DataManager {

    private val movies = mutableListOf<Movie>()

    override fun addMovie(movie: Movie): Boolean {
        if (!movie.isValid()) {
            return false
        }

        // Check if movie with same ID already exists
        if (movieExists(movie.id)) {
            return false
        }

        return movies.add(movie)
    }

    override fun updateMovie(movie: Movie): Boolean {
        if (!movie.isValid()) {
            return false
        }

        val index = movies.indexOfFirst { it.id == movie.id }

        return if (index != -1) {
            movies[index] = movie
            true
        } else {
            false
        }
    }

    override fun deleteMovie(movieId: String): Boolean {
        if (movieId.isBlank()) {
            return false
        }

        return movies.removeIf { it.id == movieId }
    }

    override fun getMovieById(movieId: String): Movie? {
        if (movieId.isBlank()) {
            return null
        }

        return movies.find { it.id == movieId }
    }

    override fun getAllMovies(): List<Movie> {
        return movies.toList()
    }

    override fun searchMoviesByTitle(title: String): List<Movie> {
        if (title.isBlank()) {
            return emptyList()
        }

        val searchTerm = title.lowercase().trim()

        return movies.filter {
            it.title.lowercase().contains(searchTerm)
        }
    }

    override fun getMoviesByGenre(genre: String): List<Movie> {
        if (genre.isBlank()) {
            return emptyList()
        }

        val searchGenre = genre.lowercase().trim()

        return movies.filter {
            it.genre.lowercase() == searchGenre
        }
    }

    override fun getMoviesByYear(year: Int): List<Movie> {
        return movies.filter { it.year == year }
    }

    override fun getMoviesByYearRange(startYear: Int, endYear: Int): List<Movie> {
        return movies.filter { it.year in startYear..endYear }
    }

    override fun getMoviesByMinRating(minRating: Float): List<Movie> {
        return movies.filter { it.rating >= minRating }
    }

    override fun searchMoviesByDirector(director: String): List<Movie> {
        if (director.isBlank()) {
            return emptyList()
        }

        val searchTerm = director.lowercase().trim()

        return movies.filter {
            it.director.lowercase().contains(searchTerm)
        }
    }

    override fun getMovieCount(): Int {
        return movies.size
    }

    override fun clearAllMovies(): Boolean {
        movies.clear()
        return movies.isEmpty()
    }

    override fun movieExists(movieId: String): Boolean {
        if (movieId.isBlank()) {
            return false
        }

        return movies.any { it.id == movieId }
    }

    /**
     * Advanced search combining multiple criteria
     * @param title Title to search (can be null or empty)
     * @param genre Genre to filter (can be null or empty)
     * @param minYear Minimum year (can be 0 to ignore)
     * @param maxYear Maximum year (can be 0 to ignore)
     * @param minRating Minimum rating (can be 0 to ignore)
     * @return List of movies matching all specified criteria
     */
    fun advancedSearch(
        title: String? = null,
        genre: String? = null,
        minYear: Int = 0,
        maxYear: Int = 0,
        minRating: Float = 0f
    ): List<Movie> {
        var results = movies.toList()

        // Filter by title if specified
        if (!title.isNullOrBlank()) {
            val searchTerm = title.lowercase().trim()
            results = results.filter { it.title.lowercase().contains(searchTerm) }
        }

        // Filter by genre if specified
        if (!genre.isNullOrBlank()) {
            val searchGenre = genre.lowercase().trim()
            results = results.filter { it.genre.lowercase() == searchGenre }
        }

        // Filter by year range if specified
        if (minYear > 0) {
            results = results.filter { it.year >= minYear }
        }

        if (maxYear > 0) {
            results = results.filter { it.year <= maxYear }
        }

        // Filter by rating if specified
        if (minRating > 0) {
            results = results.filter { it.rating >= minRating }
        }

        return results
    }

    /**
     * Sorts movies by title (A-Z)
     * @return Sorted list of movies
     */
    fun getMoviesSortedByTitle(): List<Movie> {
        return movies.sortedBy { it.title }
    }

    /**
     * Sorts movies by year (newest first)
     * @return Sorted list of movies
     */
    fun getMoviesSortedByYear(): List<Movie> {
        return movies.sortedByDescending { it.year }
    }

    /**
     * Sorts movies by rating (highest first)
     * @return Sorted list of movies
     */
    fun getMoviesSortedByRating(): List<Movie> {
        return movies.sortedByDescending { it.rating }
    }

    /**
     * Sorts movies by date added (most recent first)
     * @return Sorted list of movies
     */
    fun getMoviesSortedByDateAdded(): List<Movie> {
        return movies.sortedByDescending { it.dateAdded }
    }
}