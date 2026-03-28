package com.example.abdullah.ui.user.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.example.abdullah.databinding.FragmentUserprofileBinding
import com.example.abdullah.ui.admin.fragments.order.orderfragmentviewmodel
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.launch

class userprofile : Fragment() {

    lateinit var binding: FragmentUserprofileBinding
    lateinit var viewmodel: orderfragmentviewmodel
    var revniew: Int = 0
    var orders: Int = 0

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentUserprofileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewmodel = orderfragmentviewmodel()

        binding.uName.text = FirebaseAuth.getInstance().currentUser?.displayName ?: ""
        binding.UGmail.text = FirebaseAuth.getInstance().currentUser?.email ?: ""

        viewLifecycleOwner.lifecycleScope.launch {
            viewmodel.data.collect { list ->
                list?.let {
                    orders = 0
                    revniew = 0

                    val currentUid = FirebaseAuth.getInstance().currentUser?.uid
                    for (i in it) {
                        if (i.userId == currentUid) {
                            orders++
                            if (i.status == "Confirm Booking") {
                                revniew += i.item?.price ?: 0
                            }
                        }
                    }

                    binding.UMoney.text = revniew.toString()
                    binding.Uorders.text = orders.toString()
                }
            }
        }
    }
}