package com.example.abdullah.audiotorium

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.abdullah.R
import com.example.abdullah.databinding.ActivityAudiotoriumdetailsBinding
import com.example.abdullah.modal_classes.audiotorium
import com.google.gson.Gson

class audiotoriumdetails : AppCompatActivity() {

    lateinit var binding: ActivityAudiotoriumdetailsBinding;
    lateinit var Audiotorium: audiotorium;

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding=ActivityAudiotoriumdetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        Audiotorium = Gson().fromJson(intent.getStringExtra("data"),audiotorium::class.java)

        binding.title.text = Audiotorium.title
        binding.description.text = Audiotorium.description
        binding.price.text = "Rs ${Audiotorium.price}"
        binding.ratingBar.text = Audiotorium.location
    }
}