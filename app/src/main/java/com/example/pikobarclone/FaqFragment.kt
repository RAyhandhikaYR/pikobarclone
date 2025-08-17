// Tidak ada perubahan signifikan di FaqFragment.kt jika hanya untuk visual saja.
// Logika selectButton() yang sudah ada seharusnya cukup untuk mengubah warna tombol.
// FilterFaqByCategory() masih dipanggil, tetapi karena Anda ingin "isinya samakan saja",
// Anda bisa mengomentari atau menghapus baris filterFaqByCategory() jika benar-benar tidak ingin ada perubahan data.

// Contoh FaqFragment.kt yang hanya mengubah visual tombol:
package com.example.pikobarclone

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class FaqFragment : Fragment() {

    private lateinit var rvFaq: RecyclerView
    private lateinit var faqAdapter: FaqAdapter
    private val masterFaqList = mutableListOf<FaqItem>()
    private lateinit var btnInfoCovid: TextView
    private lateinit var btnVaksinasiCovid: TextView
    private lateinit var btnPsbb: TextView

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_faq, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        rvFaq = view.findViewById(R.id.rv_faq)
        btnInfoCovid = view.findViewById(R.id.btn_info_covid)
        btnVaksinasiCovid = view.findViewById(R.id.btn_vaksinasi_covid)
        btnPsbb = view.findViewById(R.id.btn_psbb)

        addDummyFaqData()

        rvFaq.layoutManager = LinearLayoutManager(context)
        faqAdapter = FaqAdapter(masterFaqList)
        rvFaq.adapter = faqAdapter

        setupFilterButtons()

        // Set default selected button and show all data
        btnInfoCovid.isSelected = true
        // faqAdapter.updateFaqList(masterFaqList) // Tampilkan semua data jika tombol hanya hiasan
        // Atau, jika Anda hanya ingin data yang sesuai dengan "Info Covid-19" tetap muncul, biarkan filterFaqByCategory() di bawah:
        filterFaqByCategory("Info Covid-19")
    }

    private fun addDummyFaqData() {
        // ... (data dummy Anda tetap sama) ...
        masterFaqList.add(FaqItem(
            "Info Covid-19",
            "Apa itu Novel Coronavirus (2019-nCoV)?",
            "Novel coronavirus (2019-nCoV) adalah jenis baru coronavirus yang belum pernah diidentifikasi sebelumnya pada manusia. Coronavirus merupakan keluarga besar virus yang menyebabkan penyakit pada manusia dan hewan. Pada manusia menyebabkan penyakit mulai flu biasa hingga penyakit yang serius seperti Middle East Respiratory Syndrome (MERS) dan Sindrom Pernapasan Akut Berat/ Severe Acute Respiratory Syndrome (SARS).\n\nPada 11 Februari 2020, World Health Organization (WHO) mengumumkan nama penyakit yang disebabkan 2019-nCoV, yaitu Coronavirus Disease (COVID-19)."
        ))
        masterFaqList.add(FaqItem(
            "Info Covid-19",
            "Bagaimana cara mencegah penularan COVID-19?",
            "Mencuci tangan dengan sabun, menggunakan masker, menjaga jarak fisik, dan menghindari kerumunan."
        ))
        masterFaqList.add(FaqItem(
            "Info Covid-19",
            "Apa saja gejala COVID-19?",
            "Gejala umum termasuk demam, batuk kering, dan kelelahan. Gejala lain yang kurang umum termasuk sakit tenggorokan, diare, konjungtivitis, sakit kepala, hilangnya rasa atau bau, ruam pada kulit, atau perubahan warna pada jari tangan atau kaki."
        ))
        masterFaqList.add(FaqItem(
            "Info Covid-19",
            "Seberapa bahaya COVID-19 ini?",
            "Mayoritas orang (sekitar 80%) sembuh dari penyakit tanpa perlu perawatan di rumah sakit. Sekitar 1 dari setiap 5 orang yang menderita COVID-19 sakit parah dan kesulitan bernapas."
        ))

        masterFaqList.add(FaqItem(
            "Vaksinasi Covid-19",
            "Apa itu vaksin COVID-19?",
            "Vaksin COVID-19 adalah vaksin yang dikembangkan untuk memberikan kekebalan terhadap virus SARS-CoV-2, penyebab COVID-19."
        ))
        masterFaqList.add(FaqItem(
            "Vaksinasi Covid-19",
            "Siapa saja yang bisa divaksin?",
            "Prioritas vaksinasi ditentukan oleh pemerintah berdasarkan kelompok risiko dan ketersediaan vaksin."
        ))
        masterFaqList.add(FaqItem(
            "PSBB",
            "Apa kepanjangan PSBB?",
            "PSBB adalah Pembatasan Sosial Berskala Besar."
        ))
        masterFaqList.add(FaqItem(
            "PSBB",
            "Kapan PSBB diberlakukan?",
            "PSBB diberlakukan di daerah tertentu ketika terjadi peningkatan kasus COVID-19 yang signifikan."
        ))
    }

    private fun setupFilterButtons() {
        btnInfoCovid.setOnClickListener {
            selectButton(btnInfoCovid)
            // filterFaqByCategory("Info Covid-19") // Hapus atau komentari jika data tidak perlu berubah
        }
        btnVaksinasiCovid.setOnClickListener {
            selectButton(btnVaksinasiCovid)
            // filterFaqByCategory("Vaksinasi Covid-19") // Hapus atau komentari jika data tidak perlu berubah
        }
        btnPsbb.setOnClickListener {
            selectButton(btnPsbb)
            // filterFaqByCategory("PSBB") // Hapus atau komentari jika data tidak perlu berubah
        }
    }

    private fun selectButton(selectedButton: TextView) {
        // Atur semua tombol menjadi tidak terpilih
        btnInfoCovid.isSelected = false
        btnVaksinasiCovid.isSelected = false
        btnPsbb.isSelected = false

        // Atur tombol yang diklik menjadi terpilih
        selectedButton.isSelected = true

        // Refresh state drawable untuk memastikan selector bekerja
        btnInfoCovid.refreshDrawableState()
        btnVaksinasiCovid.refreshDrawableState()
        btnPsbb.refreshDrawableState()
    }

    // Metode ini tetap bisa ada, meskipun tidak dipanggil jika tombol hanya hiasan
    private fun filterFaqByCategory(category: String) {
        val filteredList = masterFaqList.filter { it.category == category }.toMutableList()
        faqAdapter.updateFaqList(filteredList)
    }
}