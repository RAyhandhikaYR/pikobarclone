package com.example.pikobarclone

import android.graphics.Color
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.floatingactionbutton.FloatingActionButton // Import FAB

// Nama : Rayhandhika Yusuf R
// Kelas : IF-13k
// NIM : 10122905


class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        setupBottomNavigation()
        setupFabMenu() // Panggil metode baru untuk FAB

        if (savedInstanceState == null) {
            loadFragment(BerandaFragment())
            findViewById<BottomNavigationView>(R.id.bottomNavigationView).selectedItemId = R.id.nav_beranda
        }
    }

    private fun setupBottomNavigation() {
        val bottomNavigationView = findViewById<BottomNavigationView>(R.id.bottomNavigationView)

        val pesanBadge = bottomNavigationView.getOrCreateBadge(R.id.nav_pesan)
        pesanBadge.isVisible = true
        pesanBadge.backgroundColor = Color.RED

        bottomNavigationView.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_beranda -> {
                    loadFragment(BerandaFragment())
                    true
                }
                R.id.nav_pesan -> {
                    loadFragment(PesanFragment())
                    pesanBadge.isVisible = false
                    true
                }
                // HAPUS R.id.nav_placeholder DARI SINI
                // Karena FAB akan menangani klik untuk Menu
                // R.id.nav_placeholder -> {
                //     val menuBottomSheet = MenuBottomSheetFragment()
                //     menuBottomSheet.show(supportFragmentManager, menuBottomSheet.tag)
                //     false
                // }
                R.id.nav_faq -> {
                    loadFragment(FaqFragment())
                    true
                }
                R.id.nav_akun -> {
                    loadFragment(AkunFragment())
                    true
                }
                else -> false
            }
        }
    }

    // Metode baru untuk mengatur listener pada FloatingActionButton
    private fun setupFabMenu() {
        val fabMenu = findViewById<FloatingActionButton>(R.id.fabMenu)
        fabMenu.setOnClickListener {
            val menuBottomSheet = MenuBottomSheetFragment()
            menuBottomSheet.show(supportFragmentManager, menuBottomSheet.tag)
        }
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }
}