package com.example.pikobarclone

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class InformasiCovidContentFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_informasi_covid_content, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Setup Info Praktikal (Sudah dimodifikasi sebelumnya)
        val infoPraktikalList = listOf(
            InfoPraktikalItem(R.drawable.info_praktikal1, "Cuci Masker Kain Dengan Benar", "Hari Ini", isNew = true),
            InfoPraktikalItem(R.drawable.info_praktikal2, "Ventilasi Udara Baik Cegah Covid19", "Kemarin"),
            InfoPraktikalItem(R.drawable.info_praktikal3, "Jaga Waspada Anak-anak", "12 Okt")
        )
        val rvInfoPraktikal: RecyclerView = view.findViewById(R.id.rv_info_praktikal)
        rvInfoPraktikal.layoutManager = LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)
        rvInfoPraktikal.adapter = InfoPraktikalAdapter(infoPraktikalList)

        // Setup Berita
        val beritaList = listOf(
            BeritaItem(R.drawable.berita1, "Ridwan Kamil Tinjau Kebakaran Depok", "Hari Ini", isNew = true), // Tambahkan isNew = true
            BeritaItem(R.drawable.berita2, "Inovasi Jabar Tingkatkan Pelayanan", "Kemarin"),
            BeritaItem(R.drawable.berita3, "Budidaya Kentang", "12 Okt")

        )
        val rvBerita: RecyclerView = view.findViewById(R.id.rv_berita)
        rvBerita.layoutManager = LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)
        rvBerita.adapter = BeritaAdapter(beritaList)


        // Setup Video
        val videoList = listOf(
            VideoItem(R.drawable.video1, "Laporan Mingguan Penanganan COVID19", "Hari Ini", isNew = true), // Tambahkan isNew = true
            VideoItem(R.drawable.video2, "Sapa penerima bantuan sosial", "Kemarin"),
            VideoItem(R.drawable.video3, "Uu Ruzhanul Ulum Rapat Raya", "12 Okt")

        )
        val rvVideo: RecyclerView = view.findViewById(R.id.rv_video)
        rvVideo.layoutManager = LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)
        rvVideo.adapter = VideoAdapter(videoList)

        // Setup Dokumen (tidak perlu perubahan di sini kecuali Anda juga ingin badge "Baru")
        val dokumenList = listOf(
            DokumenItem(R.drawable.dokumen1, "Keputusan Gubernur Jawa Barat Nomor 443", "5 Okt 2020"),
            DokumenItem(R.drawable.dokumen2, "Instruksi Gubernur Jawa Barat Nomor 443/07", "5 Okt 2020"),
            DokumenItem(R.drawable.dokumen3, "Evaluasi Penerapan Level 14 s.d. 27", "28 Sep 2020"),

        )
        val rvDokumen: RecyclerView = view.findViewById(R.id.rv_dokumen)
        rvDokumen.layoutManager = LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false)
        rvDokumen.adapter = DokumenAdapter(dokumenList)


        view.findViewById<TextView>(R.id.tv_lihat_semua_info_praktikal).setOnClickListener {
            Toast.makeText(context, "Lihat Semua Info Praktikal clicked!", Toast.LENGTH_SHORT).show()
        }
        view.findViewById<TextView>(R.id.tv_lihat_semua_berita).setOnClickListener {
            Toast.makeText(context, "Lihat Semua Berita clicked!", Toast.LENGTH_SHORT).show()
        }
        view.findViewById<TextView>(R.id.tv_lihat_semua_video).setOnClickListener {
            Toast.makeText(context, "Lihat Semua Video clicked!", Toast.LENGTH_SHORT).show()
        }
        view.findViewById<TextView>(R.id.tv_lihat_semua_dokumen).setOnClickListener {
            Toast.makeText(context, "Lihat Semua Dokumen clicked!", Toast.LENGTH_SHORT).show()
        }
    }
}