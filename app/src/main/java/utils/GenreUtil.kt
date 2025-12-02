package com.example.cinemalog.utils

/**
 * GenreUtil object
 * Provides utility methods and constants for movie genres
 */
object GenreUtil {

    // Genre constants
    const val ACTION = "Action"
    const val ADVENTURE = "Adventure"
    const val COMEDY = "Comedy"
    const val DRAMA = "Drama"
    const val HORROR = "Horror"
    const val SCIENCE_FICTION = "Science Fiction"
    const val ROMANCE = "Romance"
    const val THRILLER = "Thriller"
    const val ANIMATION = "Animation"
    const val DOCUMENTARY = "Documentary"
    const val FANTASY = "Fantasy"
    const val MYSTERY = "Mystery"

    /**
     * Gets all available genres as a list
     * @return List of all genre strings
     */
    fun getAllGenres(): List<String> {
        return listOf(
            ACTION,
            ADVENTURE,
            ANIMATION,
            COMEDY,
            DOCUMENTARY,
            DRAMA,
            FANTASY,
            HORROR,
            MYSTERY,
            ROMANCE,
            SCIENCE_FICTION,
            THRILLER
        )
    }

    /**
     * Gets all genres as an array (useful for Spinner adapters)
     * @return Array of all genre strings
     */
    fun getGenresArray(): Array<String> {
        return getAllGenres().toTypedArray()
    }

    /**
     * Validates if a genre is valid
     * @param genre Genre string to validate
     * @return true if the genre is in the predefined list, false otherwise
     */
    fun isValidGenre(genre: String): Boolean {
        if (genre.isBlank()) {
            return false
        }
        return getAllGenres().contains(genre)
    }

    /**
     * Gets a genre by index (useful for Spinner selection)
     * @param index Index of the genre
     * @return Genre string at the specified index, or null if invalid
     */
    fun getGenreByIndex(index: Int): String? {
        val genres = getAllGenres()
        return if (index in genres.indices) {
            genres[index]
        } else {
            null
        }
    }

    /**
     * Gets the index of a genre (useful for Spinner selection)
     * @param genre Genre string to find
     * @return Index of the genre, or -1 if not found
     */
    fun getGenreIndex(genre: String): Int {
        return getAllGenres().indexOf(genre)
    }

    /**
     * Gets a list of genres for a Spinner with a prompt
     * @param prompt Prompt text (e.g., "Select genre...")
     * @return List with prompt as first item followed by all genres
     */
    fun getGenresWithPrompt(prompt: String = "Select genre..."): List<String> {
        return listOf(prompt) + getAllGenres()
    }

    /**
     * Gets genres sorted alphabetically
     * @return Sorted list of genres
     */
    fun getGenresSorted(): List<String> {
        return getAllGenres().sorted()
    }
}