package com.example.pikobarclone

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.airbnb.lottie.LottieAnimationView
import com.example.pikobarclone.MainActivity
import com.example.pikobarclone.R

@SuppressLint("CustomSplashScreen")
class SplashActivity : AppCompatActivity() {

    // Durasi untuk setiap fase splash screen
    private val FASE_SATU_DURASI: Long = 1500 // 1.5 detik (hanya menampilkan logo)
    private val FASE_DUA_DURASI: Long = 2500 // 2.5 detik (menampilkan logo dan animasi loading)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        // Mengambil referensi ke LottieAnimationView dari layout
        val loadingAnimation: LottieAnimationView = findViewById(R.id.lottie_loading)

        // Menjalankan fase pertama setelah delay
        Handler(Looper.getMainLooper()).postDelayed({
            // Setelah fase pertama selesai, tampilkan dan mulai animasi loading
            loadingAnimation.visibility = View.VISIBLE
            loadingAnimation.playAnimation()

            // Menjalankan fase kedua setelah delay
            Handler(Looper.getMainLooper()).postDelayed({
                // Setelah fase kedua selesai, pindah ke MainActivity
                val intent = Intent(this, MainActivity::class.java)
                startActivity(intent)

                // Tutup SplashActivity agar pengguna tidak bisa kembali ke layar ini
                finish()
            }, FASE_DUA_DURASI)

        }, FASE_SATU_DURASI)
    }
}
