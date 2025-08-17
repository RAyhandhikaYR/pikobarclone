package com.example.pikobarclone

data class InfoPraktikalItem(
    val thumbnailResId: Int,
    val title: String,
    val date: String,
    val isNew: Boolean = false // Tambahkan properti ini, defaultnya false
)