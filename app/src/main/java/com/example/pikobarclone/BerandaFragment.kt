package com.example.pikobarclone

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentContainerView

class BerandaFragment : Fragment() {

    private lateinit var buttonJabar: TextView
    private lateinit var buttonInformasi: TextView
    private lateinit var berandaContentContainer: FragmentContainerView

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_beranda, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Temukan tombol dari included app_bar_beranda_tabs
        // Karena AppBarLayout ada di dalam LinearLayout, kita harus mencari LinearLayout dulu
        val appBarContainer = view.findViewById<ViewGroup>(R.id.included_app_bar_beranda)
        buttonJabar = appBarContainer.findViewById(R.id.buttonJabarHariIni)
        buttonInformasi = appBarContainer.findViewById(R.id.buttonInformasiCovid)

        berandaContentContainer = view.findViewById(R.id.beranda_content_container)

        // Inisialisasi listener tombol
        setupTopButtons()

        // Muat fragment konten default saat pertama kali BerandaFragment dibuat
        if (savedInstanceState == null) {
            loadChildFragment(JabarHariIniContentFragment())
            buttonJabar.isSelected = true
            buttonInformasi.isSelected = false
        }
    }

    private fun setupTopButtons() {
        buttonJabar.setOnClickListener {
            if (!buttonJabar.isSelected) {
                buttonJabar.isSelected = true
                buttonInformasi.isSelected = false
                buttonJabar.refreshDrawableState()
                buttonInformasi.refreshDrawableState()
                loadChildFragment(JabarHariIniContentFragment())
            }
        }

        buttonInformasi.setOnClickListener {
            if (!buttonInformasi.isSelected) {
                buttonJabar.isSelected = false
                buttonInformasi.isSelected = true
                buttonJabar.refreshDrawableState()
                buttonInformasi.refreshDrawableState()
                loadChildFragment(InformasiCovidContentFragment())
            }
        }
    }

    // Metode untuk memuat child fragment ke dalam FragmentContainerView di BerandaFragment
    private fun loadChildFragment(fragment: Fragment) {
        // Gunakan childFragmentManager untuk mengelola fragment di dalam fragment ini
        childFragmentManager.beginTransaction()
            .replace(R.id.beranda_content_container, fragment)
            .commit()
    }
}