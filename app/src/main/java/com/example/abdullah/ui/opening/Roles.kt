package com.example.abdullah.ui.opening

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.abdullah.databinding.ActivityRolesBinding
import com.example.abdullah.ui.opening.admin.adminlogin
import com.example.abdullah.ui.opening.user.userlogin
import com.google.firebase.auth.FirebaseAuth

class roles : AppCompatActivity() {

    lateinit var binding: ActivityRolesBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        FirebaseAuth.getInstance().signOut()

        binding = ActivityRolesBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.button.setOnClickListener {
            startActivity(Intent(this@roles, adminlogin::class.java))
            finish()
        }

        binding.button2.setOnClickListener {
            startActivity(Intent(this@roles, userlogin::class.java))
            finish()
        }
    }
}