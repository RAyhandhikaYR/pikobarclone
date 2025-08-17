package com.example.pikobarclone

data class VideoItem(
    val thumbnailResId: Int,
    val title: String,
    val date: String,
    val isNew: Boolean = false // Tambahkan properti ini
)