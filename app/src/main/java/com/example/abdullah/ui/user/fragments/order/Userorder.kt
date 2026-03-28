package com.example.abdullah.ui.user.fragments.order

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.abdullah.databinding.FragmentUserorderBinding
import com.example.abdullah.modal_classes.booking
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.launch

class userorder : Fragment() {

    lateinit var binding: FragmentUserorderBinding
    lateinit var adapter: userorderadaptor
    lateinit var viewModel: userorderviewmodel
    val items = ArrayList<booking>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentUserorderBinding.inflate(inflater, container, false)
        return binding.root
    }

    @SuppressLint("NotifyDataSetChanged")
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = userorderadaptor(items)
        binding.recycler.adapter = adapter
        binding.recycler.layoutManager = LinearLayoutManager(requireContext())

        viewModel = userorderviewmodel()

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
                    val currentUid = FirebaseAuth.getInstance().currentUser?.uid
                    for (x in it) {
                        if (x.userId == currentUid) {
                            items.add(x)
                        }
                    }
                    adapter.notifyDataSetChanged()
                }
            }
        }
    }
}