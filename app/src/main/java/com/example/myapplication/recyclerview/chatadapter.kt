package com.example.myapplication.recyclerview

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.TextView
import androidx.compose.ui.test.isSelected
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.item_cart

class CartAdapter(private val items: List<item_cart>) :
    RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    class CartViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imgProduct: ImageView = view.findViewById(R.id.imgProduct)
        val tvName: TextView = view.findViewById(R.id.tvProductName)
        val tvPrice: TextView = view.findViewById(R.id.tvProductPrice)
        val cbSelect: CheckBox = view.findViewById(R.id.cbSelect)
        val ratingBar: RatingBar = view.findViewById(R.id.ratingBar)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_cart, parent, false)
        return CartViewHolder(view)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        val item = items[position]

        holder.tvName.text = item.name
        holder.tvPrice.text = "$${item.price}"
        holder.imgProduct.setImageResource(item.imageResId)
        holder.cbSelect.isChecked = item.isSelected
        holder.ratingBar.rating = item.rating


        holder.cbSelect.setOnCheckedChangeListener { _, isChecked ->
            item.isSelected = isChecked

        }
    }

    override fun getItemCount() = items.size
}