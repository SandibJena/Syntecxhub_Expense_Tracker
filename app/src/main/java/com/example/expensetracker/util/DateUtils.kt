package com.example.expensetracker.util

import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

object DateUtils {
    private val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).apply {
        isLenient = false
    }
    private val monthLabelFormat = SimpleDateFormat("MMM yyyy", Locale.getDefault())
    private val monthKeyFormat = SimpleDateFormat("yyyy-MM", Locale.getDefault())

    fun parseDate(text: String): Long? {
        val trimmed = text.trim()
        if (trimmed.isEmpty()) {
            return null
        }
        return runCatching {
            dateFormat.parse(trimmed)?.time?.let { startOfDay(it) }
        }.getOrNull()
    }

    fun formatDate(millis: Long): String = dateFormat.format(Date(millis))

    fun formatMonthLabel(millis: Long): String = monthLabelFormat.format(Date(millis))

    fun monthKey(millis: Long): String = monthKeyFormat.format(Date(millis))

    fun startOfDay(millis: Long): Long {
        val calendar = Calendar.getInstance()
        calendar.timeInMillis = millis
        calendar.set(Calendar.HOUR_OF_DAY, 0)
        calendar.set(Calendar.MINUTE, 0)
        calendar.set(Calendar.SECOND, 0)
        calendar.set(Calendar.MILLISECOND, 0)
        return calendar.timeInMillis
    }

    fun endOfDay(millis: Long): Long {
        val calendar = Calendar.getInstance()
        calendar.timeInMillis = millis
        calendar.set(Calendar.HOUR_OF_DAY, 23)
        calendar.set(Calendar.MINUTE, 59)
        calendar.set(Calendar.SECOND, 59)
        calendar.set(Calendar.MILLISECOND, 999)
        return calendar.timeInMillis
    }

    fun today(): Long = startOfDay(System.currentTimeMillis())
}
