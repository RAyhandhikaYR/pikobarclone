package com.example.pikobarclone

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView

class MenuGridAdapter(private val menuList: List<MenuItem>) :
    RecyclerView.Adapter<MenuGridAdapter.MenuViewHolder>() {

    inner class MenuViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val icon: ImageView = itemView.findViewById(R.id.iv_menu_icon)
        val title: TextView = itemView.findViewById(R.id.tv_menu_title)

        init {
            itemView.setOnClickListener {
                val position = adapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    val clickedItem = menuList[position]
                    Toast.makeText(itemView.context, "${clickedItem.title} clicked!", Toast.LENGTH_SHORT).show()
                    // Di sini Anda bisa menambahkan logika navigasi ke halaman lain
                }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MenuViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_menu_grid, parent, false)
        return MenuViewHolder(view)
    }

    override fun onBindViewHolder(holder: MenuViewHolder, position: Int) {
        val currentItem = menuList[position]
        holder.icon.setImageResource(currentItem.iconResId)
        holder.title.text = currentItem.title
    }

    override fun getItemCount(): Int {
        return menuList.size
    }
}