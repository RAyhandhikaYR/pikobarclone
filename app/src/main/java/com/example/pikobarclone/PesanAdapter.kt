package com.example.pikobarclone

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.ContextCompat // Tetap diperlukan untuk warna teks
import androidx.recyclerview.widget.RecyclerView

class PesanAdapter(private val pesanList: MutableList<Pesan>) :
    RecyclerView.Adapter<PesanAdapter.PesanViewHolder>() {

    inner class PesanViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val icon: ImageView = itemView.findViewById(R.id.iv_pesan_icon)
        val badgeUnreadMessage: View = itemView.findViewById(R.id.badge_unread_message)
        val title: TextView = itemView.findViewById(R.id.tv_pesan_title)
        val date: TextView = itemView.findViewById(R.id.tv_pesan_date)
        val contentPreview: TextView = itemView.findViewById(R.id.tv_pesan_content_preview)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PesanViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_pesan, parent, false)
        return PesanViewHolder(view)
    }

    override fun onBindViewHolder(holder: PesanViewHolder, position: Int) {
        val currentPesan = pesanList[position]
        holder.title.text = currentPesan.title
        holder.date.text = currentPesan.date
        holder.contentPreview.text = currentPesan.contentPreview

        // Atur visibilitas badge
        if (currentPesan.isRead) {
            holder.badgeUnreadMessage.visibility = View.GONE // Sembunyikan badge
            // Ikon tetap hijau, tidak berubah warna
            // Latar belakang ikon juga tetap hijau (dari rounded_green_icon_background)

            // Ubah warna teks menjadi abu-abu untuk pesan yang sudah dibaca
            holder.title.setTextColor(ContextCompat.getColor(holder.itemView.context, R.color.read_title_color))
            holder.date.setTextColor(ContextCompat.getColor(holder.itemView.context, R.color.read_date_color))
            holder.contentPreview.setTextColor(ContextCompat.getColor(holder.itemView.context, R.color.read_content_color))

        } else {
            holder.badgeUnreadMessage.visibility = View.VISIBLE // Tampilkan badge
            // Ikon tetap hijau, tidak berubah warna
            // Latar belakang ikon juga tetap hijau

            // Warna teks kembali gelap (default di item_pesan.xml) untuk pesan belum dibaca
            holder.title.setTextColor(ContextCompat.getColor(holder.itemView.context, R.color.message_text_dark))
            holder.date.setTextColor(ContextCompat.getColor(holder.itemView.context, R.color.message_date_dark))
            holder.contentPreview.setTextColor(ContextCompat.getColor(holder.itemView.context, R.color.message_text_dark))
        }

        holder.itemView.setOnClickListener {
            if (!currentPesan.isRead) {
                currentPesan.isRead = true
                notifyItemChanged(position) // Beri tahu adapter bahwa item ini berubah
            }
            // Anda bisa navigasi ke detail pesan di sini
        }
    }

    override fun getItemCount(): Int {
        return pesanList.size
    }

    fun markAllAsRead() {
        var changed = false
        for (i in pesanList.indices) {
            if (!pesanList[i].isRead) {
                pesanList[i].isRead = true
                changed = true
            }
        }
        if (changed) {
            notifyDataSetChanged() // Refresh seluruh daftar
        }
    }
}