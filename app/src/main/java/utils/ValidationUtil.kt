package com.example.cinemalog.utils

import android.widget.EditText
import java.util.Calendar

/**
 * ValidationUtil object
 * Provides utility methods for validating user input
 */
object ValidationUtil {

    /**
     * Validates if a string is not null or empty
     * @param text String to validate
     * @return true if valid (not null and not empty), false otherwise
     */
    fun isNotEmpty(text: String?): Boolean {
        return !text.isNullOrBlank()
    }

    /**
     * Validates if an EditText has text
     * @param editText EditText to validate
     * @return true if has text, false otherwise
     */
    fun hasText(editText: EditText?): Boolean {
        if (editText == null) {
            return false
        }
        return isNotEmpty(editText.text.toString())
    }

    /**
     * Validates if a year is valid for a movie
     * @param year Year to validate
     * @return true if year is between 1800 and current year + 5, false otherwise
     */
    fun isValidYear(year: Int): Boolean {
        val currentYear = Calendar.getInstance().get(Calendar.YEAR)
        return year in 1800..(currentYear + 5)
    }

    /**
     * Validates if a year string is valid
     * @param yearStr Year as string to validate
     * @return true if can be parsed and is valid, false otherwise
     */
    fun isValidYearString(yearStr: String?): Boolean {
        if (!isNotEmpty(yearStr)) {
            return false
        }

        return try {
            val year = yearStr!!.toInt()
            isValidYear(year)
        } catch (e: NumberFormatException) {
            false
        }
    }

    /**
     * Validates if a rating is within valid range (0-5)
     * @param rating Rating to validate
     * @return true if rating is between 0 and 5, false otherwise
     */
    fun isValidRating(rating: Float): Boolean {
        return rating in 0f..5f
    }

    /**
     * Gets text from EditText, returns empty string if null
     * @param editText EditText to get text from
     * @return Text content or empty string
     */
    fun getTextOrEmpty(editText: EditText?): String {
        if (editText == null) {
            return ""
        }
        return editText.text.toString().trim()
    }

    /**
     * Validates and parses year from EditText
     * @param editText EditText containing year
     * @return Parsed year or -1 if invalid
     */
    fun parseYear(editText: EditText?): Int {
        val yearStr = getTextOrEmpty(editText)
        return try {
            yearStr.toInt()
        } catch (e: NumberFormatException) {
            -1
        }
    }

    /**
     * Validates required fields for a movie
     * @param title Movie title
     * @param year Movie year
     * @param genre Movie genre
     * @return Error message if validation fails, null if all valid
     */
    fun validateMovieFields(title: String?, year: Int, genre: String?): String? {
        if (!isNotEmpty(title)) {
            return "Title is required"
        }

        if (title!!.length < 1) {
            return "Title must have at least 1 character"
        }

        if (title.length > 200) {
            return "Title is too long (max 200 characters)"
        }

        if (!isValidYear(year)) {
            val currentYear = Calendar.getInstance().get(Calendar.YEAR)
            return "Year must be between 1800 and ${currentYear + 5}"
        }

        if (!isNotEmpty(genre)) {
            return "Genre is required"
        }

        return null // All valid
    }

    /**
     * Checks if a string contains only letters and spaces
     * @param text String to check
     * @return true if contains only letters and spaces, false otherwise
     */
    fun isAlphabetic(text: String?): Boolean {
        if (!isNotEmpty(text)) {
            return false
        }
        return text!!.matches(Regex("[a-zA-Z\\s]+"))
    }

    /**
     * Checks if a string is a valid number
     * @param text String to check
     * @return true if is a valid number, false otherwise
     */
    fun isNumeric(text: String?): Boolean {
        if (!isNotEmpty(text)) {
            return false
        }
        return try {
            text!!.toInt()
            true
        } catch (e: NumberFormatException) {
            false
        }
    }

    /**
     * Trims and capitalizes first letter of each word
     * @param text String to format
     * @return Formatted string
     */
    fun formatName(text: String?): String {
        if (!isNotEmpty(text)) {
            return ""
        }

        return text!!.trim()
            .split(Regex("\\s+"))
            .joinToString(" ") { word ->
                word.replaceFirstChar {
                    if (it.isLowerCase()) it.titlecase() else it.toString()
                }
            }
    }

    /**
     * Validates a rating string
     * @param ratingStr Rating as string
     * @return true if valid, false otherwise
     */
    fun isValidRatingString(ratingStr: String?): Boolean {
        if (!isNotEmpty(ratingStr)) {
            return false
        }

        return try {
            val rating = ratingStr!!.toFloat()
            isValidRating(rating)
        } catch (e: NumberFormatException) {
            false
        }
    }

    /**
     * Parses a rating from string
     * @param ratingStr Rating as string
     * @return Parsed rating or 0.0f if invalid
     */
    fun parseRating(ratingStr: String?): Float {
        return try {
            ratingStr?.toFloat() ?: 0.0f
        } catch (e: NumberFormatException) {
            0.0f
        }
    }

    /**
     * Validates minimum length of a string
     * @param text String to validate
     * @param minLength Minimum required length
     * @return true if meets minimum length, false otherwise
     */
    fun hasMinLength(text: String?, minLength: Int): Boolean {
        return text != null && text.length >= minLength
    }

    /**
     * Validates maximum length of a string
     * @param text String to validate
     * @param maxLength Maximum allowed length
     * @return true if within maximum length, false otherwise
     */
    fun hasMaxLength(text: String?, maxLength: Int): Boolean {
        return text == null || text.length <= maxLength
    }

    /**
     * Shows error on EditText
     * @param editText EditText to show error on
     * @param errorMessage Error message to display
     */
    fun setError(editText: EditText?, errorMessage: String) {
        editText?.error = errorMessage
    }

    /**
     * Clears error from EditText
     * @param editText EditText to clear error from
     */
    fun clearError(editText: EditText?) {
        editText?.error = null
    }
}