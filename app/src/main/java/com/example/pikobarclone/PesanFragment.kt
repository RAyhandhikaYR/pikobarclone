package com.example.pikobarclone

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class PesanFragment : Fragment() {

    private lateinit var recyclerViewPesan: RecyclerView
    private lateinit var pesanAdapter: PesanAdapter
    private val pesanList = mutableListOf<Pesan>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_pesan, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        recyclerViewPesan = view.findViewById(R.id.rv_pesan)
        recyclerViewPesan.layoutManager = LinearLayoutManager(context)

        addDummyMessages() // Pastikan ini dipanggil untuk mengisi data

        pesanAdapter = PesanAdapter(pesanList)
        recyclerViewPesan.adapter = pesanAdapter

        val btnTandaiSemuaDibaca = view.findViewById<Button>(R.id.btn_tandai_semua_dibaca)
        btnTandaiSemuaDibaca.setOnClickListener {
            pesanAdapter.markAllAsRead()
        }
    }

    private fun addDummyMessages() {
        pesanList.add(Pesan(
            "Ini Ketentuan Takbiran dan Shalat Idul Fitri Kala Pandemi COVID-19",
            "Hari ini",
            "Berikut terlampir infografis panduan pelaksanaan Takbir dan Shalat Idul Fitri 1441 H. Diolah dengan sumber dari Fatwa MUI No. 28 Tahun 2020 tentang Panduan Kaifiat"
        ))
        pesanList.add(Pesan(
            "Pagelaran Wayang Golek dengan dalang Dadan Sunandar S. - Putra Giriharja",
            "Hari ini",
            "Bingung menghabiskan waktu #dirumahaja? Pemdaprov Jabar mengundang wargi Jabar untuk bisa menikmati hiburan kesenian Pagelaran Wayang Golek oleh Ki Dadan"
        ))
        pesanList.add(Pesan(
            "Update Aplikasi PIKOBAR",
            "Kemarin",
            "Telah tersedia versi terbaru aplikasi PIKOBAR. Segera unduh versi terbaru melalui Play Store."
        ))
        pesanList.add(Pesan(
            "Ikuti Survei Bantuan Sosial Provinsi Jawa Barat",
            "17 Nov 2020",
            "Telah tersedia versi terbaru aplikasi PIKOBAR. Segera unduh versi terbaru melalui Play Store."
        ))
        pesanList.add(Pesan(
            "Ketersediaan Bed RS",
            "10 Nov 2020",
            "Tersedia 5 bed isolasi di RSUD Bandung.Segera hubungi fasilitas kesehatan jika Anda mengalami gejala berat.\n" +
                    "\uD83D\uDCDE Hubungi via Hotline Pikobar."
            , true)) // Pesan ini dimulai sebagai sudah dibaca
        pesanList.add(Pesan(
            "Notifikasi Harian",
            "05 Nov 2020",
            "Per tanggal 5 November 2020, terdapat 120 kasus baru di Jawa Barat. Tetap patuhi protokol kesehatan dan jaga jarak."
            , true))

    }
}