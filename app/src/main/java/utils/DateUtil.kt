package com.example.cinemalog.utils

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.math.abs

/**
 * DateUtil object
 * Provides utility methods for date formatting and manipulation
 */
object DateUtil {

    private const val PATTERN_FULL = "MMMM dd, yyyy"
    private const val PATTERN_SHORT = "MM/dd/yyyy"
    private const val PATTERN_TIME = "hh:mm a"
    private const val PATTERN_DATETIME = "MM/dd/yyyy hh:mm a"

    /**
     * Formats a date to full string format (e.g., "December 01, 2024")
     */
    fun formatDateFull(date: Date?): String {
        if (date == null) return ""
        val sdf = SimpleDateFormat(PATTERN_FULL, Locale.getDefault())
        return sdf.format(date)
    }

    /**
     * Formats a date to short string format (e.g., "12/01/2024")
     */
    fun formatDateShort(date: Date?): String {
        if (date == null) return ""
        val sdf = SimpleDateFormat(PATTERN_SHORT, Locale.getDefault())
        return sdf.format(date)
    }

    /**
     * Formats a date to time string (e.g., "03:45 PM")
     */
    fun formatTime(date: Date?): String {
        if (date == null) return ""
        val sdf = SimpleDateFormat(PATTERN_TIME, Locale.getDefault())
        return sdf.format(date)
    }

    /**
     * Formats a date to datetime string (e.g., "12/01/2024 03:45 PM")
     */
    fun formatDateTime(date: Date?): String {
        if (date == null) return ""
        val sdf = SimpleDateFormat(PATTERN_DATETIME, Locale.getDefault())
        return sdf.format(date)
    }

    /**
     * Gets current date and time
     */
    fun getCurrentDate(): Date = Date()

    /**
     * Formats current date to full string
     */
    fun getCurrentDateFormatted(): String = formatDateFull(getCurrentDate())

    /**
     * Calculates the difference in days between two dates
     */
    fun getDaysDifference(date1: Date?, date2: Date?): Long {
        if (date1 == null || date2 == null) return 0
        val diffInMillis = abs(date1.time - date2.time)
        return diffInMillis / (1000 * 60 * 60 * 24)
    }

    /**
     * Checks if a date is today
     */
    fun isToday(date: Date?): Boolean {
        if (date == null) return false
        return formatDateShort(Date()) == formatDateShort(date)
    }

    /**
     * Gets a relative time string (e.g., "Just now", "2 days ago")
     */
    fun getRelativeTime(date: Date?): String {
        if (date == null) return ""

        val diffInMillis = Date().time - date.time
        val seconds = diffInMillis / 1000
        val minutes = seconds / 60
        val hours = minutes / 60
        val days = hours / 24

        return when {
            seconds < 60 -> "Just now"
            minutes < 60 -> "$minutes minute${if (minutes > 1) "s" else ""} ago"
            hours < 24 -> "$hours hour${if (hours > 1) "s" else ""} ago"
            days < 7 -> "$days day${if (days > 1) "s" else ""} ago"
            else -> formatDateShort(date)
        }
    }
}