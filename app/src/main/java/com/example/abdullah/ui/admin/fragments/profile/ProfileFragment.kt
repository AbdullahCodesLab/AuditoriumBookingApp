package com.example.abdullah.ui.admin.fragments.profile

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.example.abdullah.databinding.FragmentProfileBinding
import com.example.abdullah.modal_classes.audiotorium
import com.example.abdullah.modal_classes.booking
import com.example.abdullah.ui.opening.resetpassword
import com.example.abdullah.ui.opening.roles
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.launch

class profileFragment : Fragment() {

    lateinit var binding: FragmentProfileBinding
    lateinit var viewmodel: Profileviewmodel

    val bookings = ArrayList<booking>()
    val properties = ArrayList<audiotorium>()
    var revinew: Int = 0

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    @SuppressLint("SetTextI18n")
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewmodel = Profileviewmodel()

        binding.button3.setOnClickListener {
            startActivity(Intent(requireContext(), resetpassword::class.java))
        }

        binding.button4.setOnClickListener {
            FirebaseAuth.getInstance().signOut()

            val intent = Intent(requireContext(), roles::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)

            requireActivity().finishAffinity()
        }

        binding.aname.text = FirebaseAuth.getInstance().currentUser?.displayName ?: ""
        binding.agmail.text = FirebaseAuth.getInstance().currentUser?.email ?: ""


        viewLifecycleOwner.lifecycleScope.launch {
            viewmodel.bookingdata.collect { list ->
                list?.let {
                    bookings.clear()
                    bookings.addAll(it)

                    revinew = 0
                    for (i in it) {
                        if (i.status == "Confirm Booking") {
                            revinew += i.item?.price ?: 0
                        }
                    }

                    binding.aBooked.text = bookings.size.toString()
                    binding.aRevinew.text = revinew.toString()
                }
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewmodel.properties.collect { list ->
                list?.let {
                    properties.clear()
                    properties.addAll(it)
                    binding.tProperties.text = properties.size.toString()
                }
            }
        }
    }
}