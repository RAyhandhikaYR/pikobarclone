package com.example.pikobarclone

data class Pesan(
    val title: String,
    val date: String,
    val contentPreview: String,
    var isRead: Boolean = false // Tambahkan properti untuk menandai sudah dibaca atau belum
)