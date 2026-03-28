package com.example.abdullah.ui.user.fragments.home

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.abdullah.databinding.FragmentUserhomeBinding
import com.example.abdullah.modal_classes.audiotorium
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.launch

class userhome : Fragment() {

    lateinit var binding: FragmentUserhomeBinding
    lateinit var adapter: userhomeadaptor
    val items = ArrayList<audiotorium>()
    lateinit var viewModel: userhomeviewmodel

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentUserhomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    @SuppressLint("NotifyDataSetChanged")
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = userhomeadaptor(items)
        binding.erc.adapter = adapter
        binding.erc.layoutManager = LinearLayoutManager(requireContext())

        viewModel = userhomeviewmodel()

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.failureMessage.collect { message ->
                message?.let {
                    if (isAdded && context != null && FirebaseAuth.getInstance().currentUser != null) {
                        Toast.makeText(requireContext(), it, Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.data.collect { list ->
                list?.let {
                    items.clear()
                    items.addAll(it)
                    adapter.notifyDataSetChanged()
                }
            }
        }
    }
}