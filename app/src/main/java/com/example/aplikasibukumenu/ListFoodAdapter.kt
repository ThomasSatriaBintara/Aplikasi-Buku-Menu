package com.example.aplikasibukumenu

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ListFoodAdapter(
    private val listFood: ArrayList<Food>,
    private val listener: OnItemClickListener
) : RecyclerView.Adapter<ListFoodAdapter.ListViewHolder>() {

    interface OnItemClickListener {
        fun onItemClick(food: Food)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ListViewHolder {
        val view: View = LayoutInflater.from(parent.context).inflate(R.layout.item_row_makanan, parent, false)
        return ListViewHolder(view)
    }

    override fun onBindViewHolder(holder: ListViewHolder, position: Int) {
        val food = listFood[position]
        holder.imgPhoto.setImageResource(food.photo)
        holder.tvName.text = food.name
        holder.tvDescription.text = food.description

        holder.itemView.setOnClickListener {
            listener.onItemClick(food)
        }
    }

    override fun getItemCount(): Int = listFood.size

    class ListViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgPhoto: ImageView = itemView.findViewById(R.id.img_item_photo)
        val tvName: TextView = itemView.findViewById(R.id.tv_item_name)
        val tvDescription: TextView = itemView.findViewById(R.id.tv_item_description)
    }
}