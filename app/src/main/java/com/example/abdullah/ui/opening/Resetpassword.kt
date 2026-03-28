package com.example.abdullah.ui.opening

import android.app.ProgressDialog
import android.content.DialogInterface
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.abdullah.R
import com.example.abdullah.databinding.ActivityResetpasswordBinding
import com.example.abdullah.viewmodels.authviewmodel
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import kotlinx.coroutines.launch

class resetpassword : AppCompatActivity() {

    lateinit var binding: ActivityResetpasswordBinding
    lateinit var progressDialog: ProgressDialog
    lateinit var viewModel: authviewmodel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding=ActivityResetpasswordBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel=authviewmodel()

        progressDialog=ProgressDialog(this)
        progressDialog.setMessage("Please wait while...")
        progressDialog.setCancelable(false)

        lifecycleScope.launch {
            viewModel.failureMessage.collect{
                progressDialog.dismiss()
                if (it!=null){
                    Toast.makeText(this@resetpassword,it, Toast.LENGTH_SHORT).show()
                }
            }
        }
        lifecycleScope.launch {
            viewModel.resetResponse.collect{
                progressDialog.dismiss()
                if (it!=null){
                    val builder= MaterialAlertDialogBuilder(this@resetpassword)
                    builder.setMessage("We have sent you a password reset email, check your inbox and click the link to reset your password")
                    builder.setCancelable(false)
                    builder.setPositiveButton("Ok", DialogInterface.OnClickListener { dialogInterface, i ->
                        finish()
                    })
                    builder.show()
                }
            }
        }

        binding.signupTxt.setOnClickListener {
            finish()
        }

        binding.loginbtn.setOnClickListener {
            val email=binding.email.editText?.text.toString()

            if(!email.contains("@")){
                Toast.makeText(this,"Invalid Email", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            progressDialog.show()

            viewModel.resetPassword(email)

        }

    }
}
