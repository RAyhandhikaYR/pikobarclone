package com.example.pikobarclone

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.recyclerview.widget.RecyclerView

class FaqAdapter(private val faqList: MutableList<FaqItem>) :
    RecyclerView.Adapter<FaqAdapter.FaqViewHolder>() {

    inner class FaqViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val questionHeader: ConstraintLayout = itemView.findViewById(R.id.question_header)
        val questionTextView: TextView = itemView.findViewById(R.id.tv_faq_question)
        val arrowImageView: ImageView = itemView.findViewById(R.id.iv_faq_arrow)
        // val dividerView: View = itemView.findViewById(R.id.divider) // HAPUS INI
        val answerTextView: TextView = itemView.findViewById(R.id.tv_faq_answer)
        val bottomDivider: View = itemView.findViewById(R.id.divider_bottom) // Tambahkan ini

        init {
            questionHeader.setOnClickListener {
                val position = adapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    val clickedItem = faqList[position]
                    clickedItem.isExpanded = !clickedItem.isExpanded
                    notifyItemChanged(position)
                }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FaqViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_faq, parent, false)
        return FaqViewHolder(view)
    }

    override fun onBindViewHolder(holder: FaqViewHolder, position: Int) {
        val currentFaq = faqList[position]
        holder.questionTextView.text = currentFaq.question
        holder.answerTextView.text = currentFaq.answer

        // Kontrol visibilitas jawaban
        holder.answerTextView.visibility = if (currentFaq.isExpanded) View.VISIBLE else View.GONE
        // holder.dividerView.visibility = if (currentFaq.isExpanded) View.VISIBLE else View.GONE // HAPUS INI

        // Garis pemisah bawah selalu terlihat kecuali jika item terakhir dan tidak expanded (opsional)
        // Untuk sekarang, kita biarkan saja selalu visible seperti di gambar
        holder.bottomDivider.visibility = View.VISIBLE

        // Ubah ikon panah berdasarkan status ekspansi
        if (currentFaq.isExpanded) {
            holder.arrowImageView.setImageResource(R.drawable.ic_panahbawah)
        } else {
            holder.arrowImageView.setImageResource(R.drawable.ic_panahkanan)
        }
    }

    override fun getItemCount(): Int {
        return faqList.size
    }

    fun updateFaqList(newFaqList: List<FaqItem>) {
        faqList.clear()
        faqList.addAll(newFaqList)
        // Set semua item menjadi tidak expanded saat daftar diperbarui (opsional, tapi disarankan)
        faqList.forEach { it.isExpanded = false }
        notifyDataSetChanged()
    }
}