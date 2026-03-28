package com.example.abdullah

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.abdullah.databinding.ActivityCustorderdetailsBinding
import com.example.abdullah.modal_classes.booking
import com.google.gson.Gson

class custorderdetails : AppCompatActivity() {

    lateinit var binding: ActivityCustorderdetailsBinding
    lateinit var bookingData: booking

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityCustorderdetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val json = intent.getStringExtra("data")
        if (json.isNullOrEmpty()) {
            Toast.makeText(this, "Order data not found", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        bookingData = Gson().fromJson(json, booking::class.java)

        binding.orderId.text = bookingData.id.ifEmpty { "N/A" }
        binding.orderDate.text = bookingData.bookingdate.ifEmpty { "N/A" }
        binding.item.text = bookingData.item?.title ?: "N/A"
        binding.quantity.text = bookingData.specialreq.ifEmpty { "N/A" }
        binding.address.text = bookingData.item?.location ?: "N/A"
        binding.userName.text = bookingData.userName.ifEmpty { "N/A" }
        binding.userEmail.text = bookingData.userEmail.ifEmpty { "N/A" }
        binding.userContact.text = bookingData.userContact.ifEmpty { "N/A" }
        binding.status.text = bookingData.status.ifEmpty { "N/A" }

        val imageUrl = bookingData.item?.image
        if (!imageUrl.isNullOrEmpty()) {
            Glide.with(this)
                .load(imageUrl)
                .placeholder(R.drawable.logo)
                .error(R.drawable.logo)
                .into(binding.imageView3)
        } else {
            binding.imageView3.setImageResource(R.drawable.logo)
        }
    }
}