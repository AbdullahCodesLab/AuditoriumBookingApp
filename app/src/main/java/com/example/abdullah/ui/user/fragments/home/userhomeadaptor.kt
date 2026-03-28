package com.example.abdullah.ui.user.fragments.home

import android.annotation.SuppressLint
import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.abdullah.R
import com.example.abdullah.audiotorium.audiotoriumbuy
import com.example.abdullah.databinding.ItemaudiotoriumBinding
import com.example.abdullah.modal_classes.audiotorium
import com.example.abdullah.viewholders.audiotoriumviewholder
import com.google.gson.Gson

class userhomeadaptor(val items: List<audiotorium>) : RecyclerView.Adapter<audiotoriumviewholder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): audiotoriumviewholder {
        val binding = ItemaudiotoriumBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return audiotoriumviewholder(binding)
    }

    override fun getItemCount(): Int {
        return items.size
    }

    @SuppressLint("SetTextI18n", "SuspiciousIndentation")
    override fun onBindViewHolder(holder: audiotoriumviewholder, position: Int) {

        val audiotorium = items.get(position)

        holder.binding.title.text = audiotorium.title
        holder.binding.desc.text = audiotorium.description
        holder.binding.price.text = audiotorium.price.toString()

        Glide.with(holder.itemView.context)
            .load(audiotorium.image)
            .error(R.drawable.logo)
            .placeholder(R.drawable.logo)
            .into(holder.binding.productImage)

        holder.itemView.setOnClickListener {
            holder.itemView.context.startActivity(
                Intent(
                    holder.itemView.context,
                    audiotoriumbuy::class.java
                ).putExtra("data", Gson().toJson(audiotorium))
            )
        }


    }
}