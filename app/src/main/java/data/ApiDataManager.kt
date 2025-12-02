package com.example.cinemalog.data

import com.example.cinemalog.api.RetrofitClient
import com.example.cinemalog.entities.Movie
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

object ApiDataManager : DataManager {

    private val apiService = RetrofitClient.apiService

    override fun addMovie(movie: Movie): Boolean {
        return try {
            kotlinx.coroutines.runBlocking {
                withContext(Dispatchers.IO) {
                    apiService.createMovie(movie)
                }
            }
            true
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }

    override fun updateMovie(movie: Movie): Boolean {
        return try {
            kotlinx.coroutines.runBlocking {
                withContext(Dispatchers.IO) {
                    apiService.updateMovie(movie.id, movie)
                }
            }
            true
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }

    override fun deleteMovie(movieId: String): Boolean {
        return try {
            kotlinx.coroutines.runBlocking {
                withContext(Dispatchers.IO) {
                    apiService.deleteMovie(movieId)
                }
            }
            true
        } catch (e: Exception) {
            e.printStackTrace()
            false
        }
    }

    override fun getMovieById(movieId: String): Movie? {
        return try {
            kotlinx.coroutines.runBlocking {
                withContext(Dispatchers.IO) {
                    apiService.getMovieById(movieId)
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }

    override fun getAllMovies(): List<Movie> {
        return try {
            kotlinx.coroutines.runBlocking {
                withContext(Dispatchers.IO) {
                    apiService.getAllMovies()
                }
            }
        } catch (e: Exception) {
            e.printStackTrace()
            emptyList()
        }
    }

    override fun searchMoviesByTitle(title: String): List<Movie> {
        return getAllMovies().filter {
            it.title.contains(title, ignoreCase = true)
        }
    }

    override fun getMoviesByGenre(genre: String): List<Movie> {
        return getAllMovies().filter {
            it.genre.equals(genre, ignoreCase = true)
        }
    }

    override fun getMoviesByYear(year: Int): List<Movie> {
        return getAllMovies().filter {
            it.year == year
        }
    }

    override fun getMoviesByYearRange(startYear: Int, endYear: Int): List<Movie> {
        return getAllMovies().filter {
            it.year in startYear..endYear
        }
    }

    override fun getMoviesByMinRating(minRating: Float): List<Movie> {
        return getAllMovies().filter {
            it.rating >= minRating
        }
    }

    override fun searchMoviesByDirector(director: String): List<Movie> {
        return getAllMovies().filter {
            it.director.contains(director, ignoreCase = true)
        }
    }

    override fun movieExists(movieId: String): Boolean {
        return getMovieById(movieId) != null
    }

    override fun getMovieCount(): Int {
        return getAllMovies().size
    }
}