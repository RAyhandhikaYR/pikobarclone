package com.example.pikobarclone

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.text.Html
import android.text.method.LinkMovementMethod
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment

class AkunFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_akun, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Buat tautan Terms & Privacy dapat diklik
        val tvTermsPrivacy: TextView = view.findViewById(R.id.tv_terms_privacy)
        tvTermsPrivacy.text = Html.fromHtml(getString(R.string.account_terms_privacy_text), Html.FROM_HTML_MODE_COMPACT)
        tvTermsPrivacy.movementMethod = LinkMovementMethod.getInstance()

        // Contoh onClickListener untuk tombol/opsi (Anda bisa tambahkan logika spesifik nanti)
        view.findViewById<View>(R.id.btn_tampilkan_qr).setOnClickListener {
            Toast.makeText(context, "Tampilkan QR Code clicked!", Toast.LENGTH_SHORT).show()
        }
        view.findViewById<View>(R.id.option_cek_pendaftaran).setOnClickListener {
            Toast.makeText(context, "Cek Pendaftaran Tes Masif clicked!", Toast.LENGTH_SHORT).show()
        }
        view.findViewById<View>(R.id.option_upload_evidence).setOnClickListener {
            Toast.makeText(context, "Upload Evidence clicked!", Toast.LENGTH_SHORT).show()
        }
        view.findViewById<View>(R.id.option_edit_profil).setOnClickListener {
            Toast.makeText(context, "Edit Profil clicked!", Toast.LENGTH_SHORT).show()
        }
        // App Version biasanya statis, tidak perlu onClickListener

        view.findViewById<View>(R.id.btn_logout).setOnClickListener {
            Toast.makeText(context, "Logout clicked!", Toast.LENGTH_SHORT).show()
            // Di sini Anda akan menambahkan logika logout yang sesungguhnya
            // Misalnya: hapus sesi, navigasi ke layar login
        }
    }
}