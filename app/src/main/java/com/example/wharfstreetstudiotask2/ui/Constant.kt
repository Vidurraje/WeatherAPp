package com.example.wharfstreetstudiotask2.ui

import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

object Constant {
    const val BASE_URL = "https://api.open-meteo.com/"
}

fun formatDateTime(dateTimeStr: String): String {
    // Define the input and output formats
    val inputFormatter = DateTimeFormatter.ISO_DATE_TIME
    val outputFormatter = DateTimeFormatter.ofPattern("HH:mm")

    // Parse the input string to LocalDateTime
    val dateTime = LocalDateTime.parse(dateTimeStr, inputFormatter)

    // Format the LocalDateTime into the desired output format
    return dateTime.format(outputFormatter)
}
