package com.example.pikobarclone

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class DokumenAdapter(private val itemList: List<DokumenItem>) :
    RecyclerView.Adapter<DokumenAdapter.ItemViewHolder>() {

    inner class ItemViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val thumbnail: ImageView = itemView.findViewById(R.id.iv_document_thumbnail)
        val title: TextView = itemView.findViewById(R.id.tv_document_title)
        val date: TextView = itemView.findViewById(R.id.tv_document_date)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ItemViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_document, parent, false)
        return ItemViewHolder(view)
    }

    override fun onBindViewHolder(holder: ItemViewHolder, position: Int) {
        val currentItem = itemList[position]
        holder.thumbnail.setImageResource(currentItem.thumbnailResId)
        holder.title.text = currentItem.title
        holder.date.text = currentItem.date
    }

    override fun getItemCount(): Int {
        return itemList.size
    }
}