package com.example.pikobarclone

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class InfoPraktikalAdapter(private val itemList: List<InfoPraktikalItem>) :
    RecyclerView.Adapter<InfoPraktikalAdapter.ItemViewHolder>() {

    inner class ItemViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val thumbnail: ImageView = itemView.findViewById(R.id.iv_info_praktikal_thumbnail)
        val title: TextView = itemView.findViewById(R.id.tv_info_praktikal_title)
        val newBadge: TextView = itemView.findViewById(R.id.tv_new_badge) // Temukan TextView badge baru
        val date: TextView = itemView.findViewById(R.id.tv_info_praktikal_date)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ItemViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_info_praktikal, parent, false)
        return ItemViewHolder(view)
    }

    override fun onBindViewHolder(holder: ItemViewHolder, position: Int) {
        val currentItem = itemList[position]
        holder.thumbnail.setImageResource(currentItem.thumbnailResId)
        holder.title.text = currentItem.title
        holder.date.text = currentItem.date

        // Atur visibilitas badge "Baru"
        if (currentItem.isNew) {
            holder.newBadge.visibility = View.VISIBLE
        } else {
            holder.newBadge.visibility = View.GONE
        }
    }

    override fun getItemCount(): Int {
        return itemList.size
    }
}