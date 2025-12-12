package com.example.cinemalog.api

import com.example.cinemalog.entities.Movie
import retrofit2.Response
import retrofit2.http.*

interface ApiService {

    @GET("movies")
    suspend fun getAllMovies(): List<Movie>

    @GET("movies/{id}")
    suspend fun getMovieById(@Path("id") id: String): Movie

    @POST("movies")
    suspend fun createMovie(@Body movie: Movie): Movie

    @PUT("movies/{id}")
    suspend fun updateMovie(@Path("id") id: String, @Body movie: Movie): Movie

    @DELETE("movies/{id}")
    suspend fun deleteMovie(@Path("id") id: String): Response<Unit>
}