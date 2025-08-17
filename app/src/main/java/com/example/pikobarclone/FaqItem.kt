package com.example.pikobarclone

data class FaqItem(
    val category: String, // "Info Covid-19", "Vaksinasi Covid-19", "PSBB"
    val question: String,
    val answer: String,
    var isExpanded: Boolean = false // Status untuk mengontrol ekspansi item
)