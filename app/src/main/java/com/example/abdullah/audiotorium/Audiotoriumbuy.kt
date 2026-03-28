package com.example.abdullah.audiotorium

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.abdullah.R
import com.example.abdullah.booking.createbooking
import com.example.abdullah.databinding.ActivityAudiotoriumbuyBinding
import com.example.abdullah.favourites.favouriteviewmodel
import com.example.abdullah.modal_classes.audiotorium
import com.example.abdullah.modal_classes.favourites
import com.google.gson.Gson

class audiotoriumbuy : AppCompatActivity() {

    lateinit var binding: ActivityAudiotoriumbuyBinding
    lateinit var favouriteViewModel: favouriteviewmodel
    private var audiotoriumData: audiotorium? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityAudiotoriumbuyBinding.inflate(layoutInflater)
        setContentView(binding.root)

        favouriteViewModel = favouriteviewmodel()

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
        binding.description.text = item.description
        binding.price.text = "Rs ${item.price}"
        binding.ratingBar.text = item.location

        if (item.image.isNotEmpty()) {
            Glide.with(this)
                .load(item.image)
                .placeholder(R.drawable.logo)
                .error(R.drawable.logo)
                .into(binding.productImage)
        } else {
            binding.productImage.setImageResource(R.drawable.logo)
        }

        binding.button10.setOnClickListener {
            try {
                val intent = Intent(this@audiotoriumbuy, createbooking::class.java)
                intent.putExtra("data", Gson().toJson(item))
                startActivity(intent)
            } catch (e: Exception) {
                Toast.makeText(this, "Unable to open booking screen", Toast.LENGTH_SHORT).show()
            }
        }

        binding.button11.setOnClickListener {
            val currentUser = favouriteViewModel.getCurrentUser()
            if (currentUser == null) {
                Toast.makeText(this, "Please login first", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val favourite = favourites()
            favourite.item = item
            favourite.userId = currentUser.uid

            favouriteViewModel.savefavourite(favourite)
            Toast.makeText(this, "Added to favourites", Toast.LENGTH_SHORT).show()
        }
    }
}