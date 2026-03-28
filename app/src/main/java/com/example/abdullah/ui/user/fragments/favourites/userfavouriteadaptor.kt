package com.example.abdullah.ui.user.fragments.favourites

import android.annotation.SuppressLint
import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.abdullah.booking.bookingdetails
import com.example.abdullah.databinding.ItembookingBinding
import com.example.abdullah.modal_classes.booking
import com.example.abdullah.viewholders.OrderViewHolder
import com.google.gson.Gson

class userfavouriteadaptor(val items: List<booking>) : RecyclerView.Adapter<OrderViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OrderViewHolder {

        val binding = ItembookingBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return OrderViewHolder(binding)


    }

    override fun getItemCount(): Int {
        return items.size
    }


    @SuppressLint("SetTextI18n")
    override fun onBindViewHolder(holder: OrderViewHolder, position: Int) {


        val booking = items.get(position)
        holder.binding.productTitle.text = booking.item?.title
        holder.binding.productPrice.text = "Rs${booking.item?.price}"


        holder.binding.status.text =booking.status

        holder.itemView.setOnClickListener {
            holder.itemView.context.startActivity(
                Intent(
                    holder.itemView.context,
                    bookingdetails::class.java
                ).putExtra("data", Gson().toJson(booking))
            )
        }




    }



}