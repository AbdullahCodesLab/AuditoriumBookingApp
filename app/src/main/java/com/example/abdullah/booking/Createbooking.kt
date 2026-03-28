package com.example.abdullah.booking

import android.app.ProgressDialog
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.bumptech.glide.Glide
import com.example.abdullah.R
import com.example.abdullah.databinding.ActivityCreatebookingBinding
import com.example.abdullah.modal_classes.audiotorium
import com.example.abdullah.modal_classes.booking
import com.google.gson.Gson
import kotlinx.coroutines.launch

class createbooking : AppCompatActivity() {

    lateinit var binding: ActivityCreatebookingBinding
    lateinit var viewModel: bookingviewmodel
    lateinit var progressDialog: ProgressDialog
    private var audiotoriumData: audiotorium? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCreatebookingBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = bookingviewmodel()

        val json = intent.getStringExtra("data")
        if (json.isNullOrEmpty()) {
            Toast.makeText(this, "Auditorium data not found", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        try {
            audiotoriumData = Gson().fromJson(json, audiotorium::class.java)
        } catch (e: Exception) {
            Toast.makeText(this, "Invalid auditorium data", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        val item = audiotoriumData ?: run {
            Toast.makeText(this, "Auditorium not available", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        binding.title.text = item.title
        binding.price.text = "Rs ${item.price}"

        if (item.image.isNotEmpty()) {
            Glide.with(this)
                .load(item.image)
                .placeholder(R.drawable.logo)
                .error(R.drawable.logo)
                .into(binding.productImage)
        } else {
            binding.productImage.setImageResource(R.drawable.logo)
        }

        progressDialog = ProgressDialog(this)
        progressDialog.setMessage("Saving your order...")
        progressDialog.setCancelable(false)

        lifecycleScope.launch {
            viewModel.isSaving.collect {
                if (it) progressDialog.show() else progressDialog.dismiss()
            }
        }

        lifecycleScope.launch {
            viewModel.failureMessage.collect {
                it?.let { msg ->
                    Toast.makeText(this@createbooking, msg, Toast.LENGTH_LONG).show()
                }
            }
        }

        lifecycleScope.launch {
            viewModel.isSaved.collect {
                if (it == true) {
                    Toast.makeText(
                        this@createbooking,
                        "Order saved successfully",
                        Toast.LENGTH_LONG
                    ).show()
                    finish()
                }
            }
        }

        binding.placeOrderButton.setOnClickListener {
            val specialReq = binding.quantity.text.toString().trim()
            val customerName = binding.usernameContact.text.toString().trim()
            val contactNumber = binding.userContact.text.toString().trim()
            val bookingDate = binding.usertime.text.toString().trim()

            if (customerName.isEmpty() || contactNumber.isEmpty() || bookingDate.isEmpty()) {
                Toast.makeText(this, "Please fill in all required fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val currentUser = viewModel.getCurrentUser()
            if (currentUser == null) {
                Toast.makeText(this, "User not logged in", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val order = booking().apply {
                this.item = item
                this.specialreq = specialReq
                this.userContact = contactNumber
                this.userName = customerName
                this.userEmail = currentUser.email ?: ""
                this.userId = currentUser.uid
                this.bookingdate = bookingDate
                this.status = "Order Placed"
            }

            viewModel.saveOrder(order)
        }
    }
}