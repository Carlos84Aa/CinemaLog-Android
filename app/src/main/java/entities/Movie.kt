package com.example.cinemalog.entities

import android.graphics.Bitmap
import java.io.Serializable
import java.util.Date
import java.util.UUID

/**
 * Movie entity class representing a movie in the catalog
 * Contains all information about a movie including title, year, genre, rating, etc.
 */
data class Movie(
    var id: String = UUID.randomUUID().toString(),
    var title: String = "",
    var year: Int = 0,
    var genre: String = "",
    var director: String = "",
    var rating: Float = 0.0f,
    var synopsis: String = "",
    @Transient var poster: Bitmap? = null,
    var dateAdded: Date = Date()
) : Serializable {

    /**
     * Validates if the movie has all required fields
     * @return true if valid, false otherwise
     */
    fun isValid(): Boolean {
        return title.isNotBlank() &&
                year in 1800..2100 &&
                genre.isNotBlank()
    }

    /**
     * Sets rating ensuring it's between 0 and 5
     */
    fun setValidatedRating(value: Float) {
        rating = when {
            value < 0 -> 0f
            value > 5 -> 5f
            else -> value
        }
    }

    /**
     * Gets the rating as a string with star symbols
     * @return String representation of rating (e.g., "★★★★☆ 4.0")
     */
    fun getRatingStars(): String {
        val fullStars = rating.toInt()
        val hasHalfStar = (rating - fullStars) >= 0.5
        val stars = StringBuilder()

        // Add full stars
        repeat(fullStars) {
            stars.append("★")
        }

        // Add half star if needed
        if (hasHalfStar && fullStars < 5) {
            stars.append("⯨")
        }

        // Add empty stars
        val totalStars = if (hasHalfStar) fullStars + 1 else fullStars
        repeat(5 - totalStars) {
            stars.append("☆")
        }

        stars.append(" ").append(String.format("%.1f", rating))
        return stars.toString()
    }

    /**
     * Gets a short display text for the movie
     * @return String with title, year and genre
     */
    fun getDisplayText(): String {
        return "$title ($year) - $genre"
    }

    /**
     * Gets the year as a string
     * @return Year as string
     */
    fun getYearString(): String {
        return year.toString()
    }

    /**
     * Checks if the movie has a poster image
     * @return true if poster exists, false otherwise
     */
    fun hasPoster(): Boolean {
        return poster != null
    }

    /**
     * Creates a copy of the movie with a new ID
     * Useful for duplicating movies
     * @return New movie object with different ID
     */
    fun duplicate(): Movie {
        return this.copy(
            id = UUID.randomUUID().toString(),
            dateAdded = Date()
        )
    }
}