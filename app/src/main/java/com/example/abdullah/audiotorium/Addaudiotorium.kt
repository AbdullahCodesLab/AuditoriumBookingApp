package com.example.abdullah.audiotorium

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.util.Log
import android.widget.Toast
import androidx.activity.result.ActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.abdullah.databinding.ActivityAddaudiotoriumBinding
import com.example.abdullah.modal_classes.audiotorium
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.launch

class addaudiotorium : AppCompatActivity() {

    private var uri: Uri? = null
    lateinit var viewModel: Addaudioviewmodel
    lateinit var binding: ActivityAddaudiotoriumBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddaudiotoriumBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = Addaudioviewmodel()

        lifecycleScope.launch {
            viewModel.isSuccessfullySaved.collect { isSaved ->
                isSaved?.let {
                    if (it) {
                        Toast.makeText(
                            this@addaudiotorium,
                            "Auditorium Added Successfully!",
                            Toast.LENGTH_SHORT
                        ).show()
                        finish()
                    }
                }
            }
        }

        lifecycleScope.launch {
            viewModel.failureMessage.collect { message ->
                message?.let {
                    Toast.makeText(this@addaudiotorium, it, Toast.LENGTH_LONG).show()
                }
            }
        }

        binding.submitButton.setOnClickListener {
            val title = binding.titleInput.text.toString().trim()
            val description = binding.descriptionInput.text.toString().trim()
            val priceText = binding.priceInput.text.toString().trim()
            val ownername = FirebaseAuth.getInstance().currentUser?.displayName ?: ""
            val location = binding.descriptionInput2.text.toString().trim()

            if (title.isEmpty() || description.isEmpty() || priceText.isEmpty() || location.isEmpty()) {
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val price = priceText.toIntOrNull()
            if (price == null) {
                Toast.makeText(this, "Please enter a valid price", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val auditorium = audiotorium().apply {
                this.title = title
                this.description = description
                this.price = price
                this.ownername = ownername
                this.location = location
                this.image = ""
            }

            // Temporary: save without image upload
            viewModel.saveAudiotorium(auditorium)
        }

        binding.imageView2.setOnClickListener {
            Toast.makeText(
                this,
                "Image upload is temporarily disabled",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    private fun chooseImageFromGallery() {
        val intent = Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
        galleryLauncher.launch(intent)
    }

    private val galleryLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result: ActivityResult ->
        if (result.resultCode == Activity.RESULT_OK) {
            uri = result.data?.data
            if (uri != null) {
                binding.imageView2.setImageURI(uri)
            } else {
                Log.e("Gallery", "No image selected")
                Toast.makeText(this, "No image selected", Toast.LENGTH_SHORT).show()
            }
        }
    }
}