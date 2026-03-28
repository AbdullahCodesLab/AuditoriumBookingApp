package com.example.abdullah.ui.opening.user

import android.app.ProgressDialog
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.abdullah.databinding.ActivityUsersignupBinding
import com.example.abdullah.ui.user.mainactivity.usermainactivity
import com.example.abdullah.viewmodels.authviewmodel
import kotlinx.coroutines.launch

class usersignup : AppCompatActivity() {
    lateinit var binding: ActivityUsersignupBinding
    lateinit var viewmodel: authviewmodel
    lateinit var progressDialog: ProgressDialog


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityUsersignupBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewmodel=authviewmodel()
        viewmodel.checkUser()

        progressDialog=ProgressDialog(this)
        progressDialog.setMessage("Please wait while we create your account...")
        progressDialog.setCancelable(false)

        lifecycleScope.launch {
            viewmodel.failureMessage.collect{
                progressDialog.dismiss()
                if (it!=null){
                    Toast.makeText(this@usersignup,it, Toast.LENGTH_SHORT).show()
                }
            }
        }

        lifecycleScope.launch {
            viewmodel.currentUser.collect{
                if (it!=null){
                    progressDialog.dismiss()
                    // TODO: about this
                    startActivity(Intent(this@usersignup, usermainactivity::class.java))
                    finish()
                }
            }
        }

        binding.signupTxt.setOnClickListener {
            startActivity(Intent(this@usersignup, userlogin::class.java))
            finish()
        }

        binding.loginbtn.setOnClickListener {
            val email=binding.email.editText?.text.toString()
            val password=binding.password.editText?.text.toString()
            val confirPassword=binding.confirmPassword.editText?.text.toString()
            val name=binding.name.editText?.text.toString()

            if(name.toString().trim().isEmpty()){
                Toast.makeText(this,"Enter name", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if(!email.contains("@")){
                Toast.makeText(this,"Invalid Email", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if(password.length<6){
                Toast.makeText(this,"Password must be atleast 6 characters", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if(!password.equals(confirPassword)){
                Toast.makeText(this,"Confirm password does not match with password", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            progressDialog.show()

            viewmodel.signUp(email,password,name)

        }
    }
}
