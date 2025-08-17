package com.example.pikobarclone

data class MenuItem(
    val id: String, // ID unik untuk setiap menu (misal: "data_covid", "info_vaksinasi")
    val iconResId: Int, // Resource ID dari ikon
    val title: String // Teks di bawah ikon
)