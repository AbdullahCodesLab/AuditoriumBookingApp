package com.example.abdullah.ui.admin.fragments.home

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.abdullah.audiotorium.addaudiotorium
import com.example.abdullah.databinding.FragmentHomefragmentBinding
import com.example.abdullah.modal_classes.audiotorium
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.launch

class homefragment : Fragment() {

    lateinit var adapter: homefragmentadaptor
    val items = ArrayList<audiotorium>()
    lateinit var binding: FragmentHomefragmentBinding
    lateinit var viewModel: homefragmentviewmodel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentHomefragmentBinding.inflate(inflater, container, false)
        return binding.root
    }

    @SuppressLint("NotifyDataSetChanged")
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = homefragmentadaptor(items)
        binding.recyclerview.adapter = adapter
        binding.recyclerview.layoutManager = LinearLayoutManager(requireContext())

        viewModel = homefragmentviewmodel()


        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.data.collect { list ->
                list?.let {
                    items.clear()
                    items.addAll(it)
                    adapter.notifyDataSetChanged()
                }
            }
        }

        binding.floatingActionButton.setOnClickListener {
            startActivity(Intent(requireContext(), addaudiotorium::class.java))
        }
    }
}