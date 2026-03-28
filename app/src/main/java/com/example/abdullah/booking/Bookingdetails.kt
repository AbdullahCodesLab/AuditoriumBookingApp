package com.example.abdullah.booking

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.abdullah.R
import com.example.abdullah.databinding.ActivityBookingdetailsBinding
import com.example.abdullah.modal_classes.booking
import com.example.abdullah.repositories.authrepository
import com.google.firebase.auth.FirebaseUser
import com.google.gson.Gson
import kotlinx.coroutines.launch

class bookingdetails : AppCompatActivity() {

    lateinit var binding: ActivityBookingdetailsBinding
    lateinit var Booking: booking
    lateinit var viewModel: Bookingdetailviewmodel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityBookingdetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = Bookingdetailviewmodel()

        Booking = Gson().fromJson(intent.getStringExtra("data"), booking::class.java)
        //  order.item?.image?.toInt()?.let { binding.imageView3.setImageResource(it) }


        binding.orderId.text = Booking.id

        binding.orderDate.text = Booking.bookingdate
        binding.item.text = Booking.item?.title ?: "N/A"
        binding.postalAddress.text = Booking.item?.location
        binding.userName.text = Booking.userName
        binding.userEmail.text = Booking.userEmail
        binding.userContact.text = Booking.userContact
        binding.status.text = Booking.status



        if (Booking.status.equals("Cancel Booking") )
            binding.confirmOrder.visibility = View.GONE

        if (Booking.status.equals("Order Confirmed") )
            binding.deliverOrder.visibility = View.GONE
//
//        if (!order.status.equals("Delivered") || isAdmin)
//            binding.confirmOrderReceived.visibility = View.GONE

        if (Booking.status.equals("Confirm Booking")){
            binding.confirmOrder.visibility = View.VISIBLE
            binding.confirmOrder.isClickable=false
            binding.deliverOrder.visibility = View.VISIBLE
            binding.deliverOrder.isClickable=false


        }

        binding.confirmOrder.setOnClickListener {
            Booking.status = "Confirm Booking"
            viewModel.updatebooking(Booking)
        }
        binding.deliverOrder.setOnClickListener {
            Booking.status = "Cancel Booking"
            viewModel.updatebooking(Booking)
        }
//        binding.confirmOrderReceived.setOnClickListener {
//            order.status = "Order Received"
//            viewModel.updateOrder(order)
//        }

        lifecycleScope.launch {
            viewModel.isUpdated.collect {
                it?.let {

                    Toast.makeText(this@bookingdetails, "Updated", Toast.LENGTH_SHORT).show()
                    finish()
                }
            }
        }
        lifecycleScope.launch {
            viewModel.failureMessage.collect {
                it?.let {
                    Toast.makeText(this@bookingdetails, it, Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}