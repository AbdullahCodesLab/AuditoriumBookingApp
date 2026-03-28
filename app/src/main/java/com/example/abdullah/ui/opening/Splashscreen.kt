package com.example.abdullah.ui.opening

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.abdullah.R
import com.example.abdullah.databinding.ActivitySplashscreenBinding
import com.example.abdullah.viewmodels.authviewmodel

class splashscreen : AppCompatActivity() {

    lateinit var binding: ActivitySplashscreenBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding= ActivitySplashscreenBinding.inflate(layoutInflater)



        setContentView(binding.root)

        Handler(mainLooper).postDelayed({
            startActivity(Intent(this@splashscreen, roles::class.java))
            finish()

        }, 2000)
    }
}