package com.example.pikobarclone

data class BeritaItem(
    val thumbnailResId: Int,
    val title: String,
    val date: String,
    val isNew: Boolean = false // Tambahkan properti ini
)