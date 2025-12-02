package com.example.cinemalog.data

import com.example.cinemalog.entities.Movie

/**
 * DataManager interface
 * Defines all CRUD operations for managing movies in the catalog
 */
interface DataManager {

    /**
     * Adds a new movie to the catalog
     * @param movie Movie object to add
     * @return true if added successfully, false otherwise
     */
    fun addMovie(movie: Movie): Boolean

    /**
     * Updates an existing movie in the catalog
     * @param movie Movie object with updated information
     * @return true if updated successfully, false otherwise
     */
    fun updateMovie(movie: Movie): Boolean

    /**
     * Deletes a movie from the catalog by ID
     * @param movieId ID of the movie to delete
     * @return true if deleted successfully, false otherwise
     */
    fun deleteMovie(movieId: String): Boolean

    /**
     * Gets a movie by its ID
     * @param movieId ID of the movie to retrieve
     * @return Movie object if found, null otherwise
     */
    fun getMovieById(movieId: String): Movie?

    /**
     * Gets all movies in the catalog
     * @return List of all movies
     */
    fun getAllMovies(): List<Movie>

    /**
     * Searches movies by title (case-insensitive partial match)
     * @param title Title or partial title to search
     * @return List of movies matching the search criteria
     */
    fun searchMoviesByTitle(title: String): List<Movie>

    /**
     * Filters movies by genre
     * @param genre Genre to filter by
     * @return List of movies with the specified genre
     */
    fun getMoviesByGenre(genre: String): List<Movie>

    /**
     * Filters movies by year
     * @param year Year to filter by
     * @return List of movies from the specified year
     */
    fun getMoviesByYear(year: Int): List<Movie>

    /**
     * Filters movies by year range
     * @param startYear Start year (inclusive)
     * @param endYear End year (inclusive)
     * @return List of movies within the year range
     */
    fun getMoviesByYearRange(startYear: Int, endYear: Int): List<Movie>

    /**
     * Gets movies with rating equal or higher than specified
     * @param minRating Minimum rating (0-5)
     * @return List of movies with rating >= minRating
     */
    fun getMoviesByMinRating(minRating: Float): List<Movie>

    /**
     * Searches movies by director name (case-insensitive partial match)
     * @param director Director name or partial name to search
     * @return List of movies directed by the specified director
     */
    fun searchMoviesByDirector(director: String): List<Movie>

    /**
     * Gets the total count of movies in the catalog
     * @return Total number of movies
     */
    fun getMovieCount(): Int

    /**
     * Clears all movies from the catalog
     * @return true if cleared successfully, false otherwise
     */
    fun clearAllMovies(): Boolean

    /**
     * Checks if a movie exists by ID
     * @param movieId ID of the movie to check
     * @return true if movie exists, false otherwise
     */
    fun movieExists(movieId: String): Boolean
}