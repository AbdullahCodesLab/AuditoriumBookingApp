package com.example.abdullah.ui.user.fragments.order

import android.annotation.SuppressLint
import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.abdullah.R
import com.example.abdullah.custorderdetails
import com.example.abdullah.databinding.ItembookingBinding
import com.example.abdullah.modal_classes.booking
import com.example.abdullah.viewholders.OrderViewHolder
import com.google.gson.Gson

class userorderadaptor(val items: List<booking>) : RecyclerView.Adapter<OrderViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OrderViewHolder {
        val binding = ItembookingBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return OrderViewHolder(binding)
    }

    override fun getItemCount(): Int = items.size

    @SuppressLint("SetTextI18n")
    override fun onBindViewHolder(holder: OrderViewHolder, position: Int) {
        val booking = items[position]

        holder.binding.productTitle.text = booking.item?.title ?: "N/A"
        holder.binding.productPrice.text = "Rs ${booking.item?.price ?: 0}"
        holder.binding.status.text = booking.status.ifEmpty { "N/A" }

        val imageUrl = booking.item?.image
        if (!imageUrl.isNullOrEmpty()) {
            Glide.with(holder.itemView.context)
                .load(imageUrl)
                .placeholder(R.drawable.logo)
                .error(R.drawable.logo)
                .into(holder.binding.productImage)
        } else {
            holder.binding.productImage.setImageResource(R.drawable.logo)
        }

        holder.itemView.setOnClickListener {
            holder.itemView.context.startActivity(
                Intent(holder.itemView.context, custorderdetails::class.java)
                    .putExtra("data", Gson().toJson(booking))
            )
        }
    }
}