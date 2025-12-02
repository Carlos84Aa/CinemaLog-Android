package com.example.cinemalog.controllers

import com.example.cinemalog.data.DataManager
import com.example.cinemalog.data.MemoryDataManager
import com.example.cinemalog.entities.Movie

/**
 * MovieController class
 * Handles all business logic and operations related to movies
 * Acts as an intermediary between the UI and the DataManager
 * Singleton pattern
 */
object MovieController {

    private val dataManager: DataManager = MemoryDataManager

    /**
     * Creates and adds a new movie to the catalog
     * @param movie Movie object to add
     * @return OperationResult with success status and message
     */
    fun createMovie(movie: Movie): OperationResult {
        if (!movie.isValid()) {
            return OperationResult(false, "Movie data is invalid. Please check required fields.")
        }

        val success = dataManager.addMovie(movie)

        return if (success) {
            OperationResult(true, "Movie added successfully")
        } else {
            OperationResult(false, "Failed to add movie. Movie might already exist.")
        }
    }

    /**
     * Updates an existing movie in the catalog
     * @param movie Movie object with updated information
     * @return OperationResult with success status and message
     */
    fun updateMovie(movie: Movie): OperationResult {
        if (!movie.isValid()) {
            return OperationResult(false, "Movie data is invalid. Please check required fields.")
        }

        if (!dataManager.movieExists(movie.id)) {
            return OperationResult(false, "Movie not found")
        }

        val success = dataManager.updateMovie(movie)

        return if (success) {
            OperationResult(true, "Movie updated successfully")
        } else {
            OperationResult(false, "Failed to update movie")
        }
    }

    /**
     * Deletes a movie from the catalog
     * @param movieId ID of the movie to delete
     * @return OperationResult with success status and message
     */
    fun deleteMovie(movieId: String): OperationResult {
        if (movieId.isBlank()) {
            return OperationResult(false, "Invalid movie ID")
        }

        if (!dataManager.movieExists(movieId)) {
            return OperationResult(false, "Movie not found")
        }

        val success = dataManager.deleteMovie(movieId)

        return if (success) {
            OperationResult(true, "Movie deleted successfully")
        } else {
            OperationResult(false, "Failed to delete movie")
        }
    }

    /**
     * Gets a movie by its ID
     * @param movieId ID of the movie to retrieve
     * @return Movie object if found, null otherwise
     */
    fun getMovie(movieId: String): Movie? {
        return dataManager.getMovieById(movieId)
    }

    /**
     * Gets all movies in the catalog
     * @return List of all movies
     */
    fun getAllMovies(): List<Movie> {
        return dataManager.getAllMovies()
    }

    /**
     * Searches movies by title
     * @param title Title or partial title to search
     * @return List of movies matching the search
     */
    fun searchMovies(title: String): List<Movie> {
        return dataManager.searchMoviesByTitle(title)
    }

    /**
     * Filters movies by genre
     * @param genre Genre to filter by
     * @return List of movies with the specified genre
     */
    fun getMoviesByGenre(genre: String): List<Movie> {
        return dataManager.getMoviesByGenre(genre)
    }

    /**
     * Filters movies by year
     * @param year Year to filter by
     * @return List of movies from the specified year
     */
    fun getMoviesByYear(year: Int): List<Movie> {
        return dataManager.getMoviesByYear(year)
    }

    /**
     * Filters movies by year range
     * @param startYear Start year
     * @param endYear End year
     * @return List of movies within the year range
     */
    fun getMoviesByYearRange(startYear: Int, endYear: Int): List<Movie> {
        return dataManager.getMoviesByYearRange(startYear, endYear)
    }

    /**
     * Gets movies with minimum rating
     * @param minRating Minimum rating (0-5)
     * @return List of movies with rating >= minRating
     */
    fun getTopRatedMovies(minRating: Float): List<Movie> {
        return dataManager.getMoviesByMinRating(minRating)
    }

    /**
     * Searches movies by director
     * @param director Director name to search
     * @return List of movies by the specified director
     */
    fun searchMoviesByDirector(director: String): List<Movie> {
        return dataManager.searchMoviesByDirector(director)
    }

    /**
     * Gets the total count of movies
     * @return Total number of movies in the catalog
     */
    fun getTotalMovies(): Int {
        return dataManager.getMovieCount()
    }

    /**
     * Checks if the catalog is empty
     * @return true if no movies exist, false otherwise
     */
    fun isEmpty(): Boolean {
        return dataManager.getMovieCount() == 0
    }

    /**
     * Validates movie data before creating/updating
     * @param title Movie title
     * @param year Movie year
     * @param genre Movie genre
     * @return ValidationResult with validation status and error message if any
     */
    fun validateMovieData(title: String, year: Int, genre: String): ValidationResult {
        if (title.isBlank()) {
            return ValidationResult(false, "Title is required")
        }

        if (year !in 1800..2100) {
            return ValidationResult(false, "Invalid year. Must be between 1800 and 2100")
        }

        if (genre.isBlank()) {
            return ValidationResult(false, "Genre is required")
        }

        return ValidationResult(true, "Valid")
    }

    /**
     * Data class to represent operation results
     */
    data class OperationResult(
        val success: Boolean,
        val message: String
    )

    /**
     * Data class to represent validation results
     */
    data class ValidationResult(
        val valid: Boolean,
        val errorMessage: String
    )
}