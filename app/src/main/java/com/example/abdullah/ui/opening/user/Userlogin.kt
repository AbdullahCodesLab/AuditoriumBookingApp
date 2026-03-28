package com.example.abdullah.ui.opening.user

import android.app.ProgressDialog
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.abdullah.databinding.ActivityUserloginBinding
import com.example.abdullah.ui.opening.resetpassword
import com.example.abdullah.ui.user.mainactivity.usermainactivity
import com.example.abdullah.viewmodels.authviewmodel
import kotlinx.coroutines.launch

class userlogin : AppCompatActivity() {

    lateinit var binding: ActivityUserloginBinding
    lateinit var viewmodel: authviewmodel
    lateinit var progressDialog: ProgressDialog


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityUserloginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewmodel= authviewmodel()

        viewmodel.checkUser()

        progressDialog= ProgressDialog(this)
        progressDialog.setMessage("Please wait while we check your credentials...")
        progressDialog.setCancelable(false)


        lifecycleScope.launch {
            viewmodel.failureMessage.collect{
                if(it != null){
                    Toast.makeText(this@userlogin,it, Toast.LENGTH_SHORT).show()
                }
            }
        }

        lifecycleScope.launch {

            viewmodel.currentUser.collect{
                if(it != null){
                    progressDialog.dismiss()
                    startActivity(Intent(this@userlogin, usermainactivity::class.java))
                    finish()
                }

            }
        }

        binding.signupTxt.setOnClickListener {
            startActivity(Intent(this, usersignup::class.java))
            finish()
        }
        binding.forgetPassword.setOnClickListener {
            startActivity(Intent(this, resetpassword::class.java))
        }

        binding.loginbtn.setOnClickListener {
            val email = binding.email.editText?.text.toString()
            val password = binding.password.editText?.text.toString()

            if (!email.contains("@")) {
                Toast.makeText(this, "Invalid Email", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (password.length < 6) {
                Toast.makeText(this, "Password must be atleast 6 characters", Toast.LENGTH_SHORT)
                    .show()
                return@setOnClickListener
            }

            progressDialog.show()

            viewmodel.login(email, password)


        }

    }
}
