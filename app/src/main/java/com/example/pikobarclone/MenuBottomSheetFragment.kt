package com.example.pikobarclone

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

class MenuBottomSheetFragment : BottomSheetDialogFragment() {

    private lateinit var rvPusatLayanan: RecyclerView
    private lateinit var rvMenuLainnya: RecyclerView
    private lateinit var llMenuLainnyaHeader: LinearLayout
    private lateinit var ivMenuLainnyaArrow: ImageView

    private var isMenuLainnyaExpanded = false // Status ekspansi

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_menu_bottom_sheet, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        rvPusatLayanan = view.findViewById(R.id.rv_pusat_layanan)
        rvMenuLainnya = view.findViewById(R.id.rv_menu_lainnya)
        llMenuLainnyaHeader = view.findViewById(R.id.ll_menu_lainnya_header)
        ivMenuLainnyaArrow = view.findViewById(R.id.iv_menu_lainnya_arrow)

        // Data untuk Pusat Layanan & Informasi
        val pusatLayananList = listOf(
            MenuItem("data_covid", R.drawable.ic_data_covid, "Data\nCOVID-19"),
            MenuItem("info_vaksinasi", R.drawable.ic_info_vaksin, "Informasi\nVaksinasi"),
            MenuItem("ketersisian_bed", R.drawable.ic_ketersisian_bed, "Ketersisian\nBed RS"),
            MenuItem("hotline", R.drawable.ic_hotline, "Hotline\nPikobar"),
            MenuItem("nomor_darurat", R.drawable.ic_nomor_darurat, "Nomor\nDarurat"),
            MenuItem("bantuan_sosial", R.drawable.ic_bansos, "Bantuan\nSosial"),
            MenuItem("isolasi_mandiri", R.drawable.ic_isolasi_mandiri, "Isolasi\nMandiri"),
            MenuItem("cari_oksigen", R.drawable.ic_cari_oksigen, "Cari\nOksigen")
        )

        // Data untuk Menu Lainnya
        val menuLainnyaList = listOf(
            MenuItem("daftar_tes_masif", R.drawable.ic_daftar_tes_masif, "Daftar\nTes Masif"),
            MenuItem("periksa_mandiri", R.drawable.ic_periksa_mandiri, "Periksa\nMandiri"),
            MenuItem("tanya_jawab", R.drawable.ic_tanya_jawab, "Tanya\nJawab"),
            MenuItem("permohonan_logistik", R.drawable.ic_permohonan_logistik, "Permohonan\nLogistik"),
            MenuItem("survei_pikobar", R.drawable.ic_survei_pikobar, "Survei\nPikobar"),
            MenuItem("donasi_covid", R.drawable.ic_donasi_covid, "Donasi\nCovid-19"),
            MenuItem("saber_hoax", R.drawable.ic_saber_hoax, "Saber\nHoax"),
            MenuItem("daftar_relawan", R.drawable.ic_daftar_relawan, "Daftar\nRelawan")
        )
        // Jumlah item di "Menu Lainnya" pada gambar adalah 7, saya tambahkan 1 lagi untuk melengkapi grid
        // Anda bisa sesuaikan jumlah item menuLainnyaList jika memang hanya 7
        // Jika 7, satu slot di grid akan kosong atau terisi sebagian


        // Setup RecyclerView Pusat Layanan
        rvPusatLayanan.layoutManager = GridLayoutManager(context, 4) // 4 kolom
        rvPusatLayanan.adapter = MenuGridAdapter(pusatLayananList)

        // Setup RecyclerView Menu Lainnya
        rvMenuLainnya.layoutManager = GridLayoutManager(context, 4) // 4 kolom
        rvMenuLainnya.adapter = MenuGridAdapter(menuLainnyaList)

        // Listener untuk expand/collapse Menu Lainnya
        llMenuLainnyaHeader.setOnClickListener {
            isMenuLainnyaExpanded = !isMenuLainnyaExpanded
            if (isMenuLainnyaExpanded) {
                rvMenuLainnya.visibility = View.VISIBLE
                ivMenuLainnyaArrow.setImageResource(R.drawable.ic_panahatas)
            } else {
                rvMenuLainnya.visibility = View.GONE
                ivMenuLainnyaArrow.setImageResource(R.drawable.ic_panahbawah)
            }
        }
    }
}