package com.example.abdullah.ui.user.fragments.favourites

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.abdullah.databinding.FragmentUserfavouritesBinding
import com.example.abdullah.favourites.favouriteviewmodel
import com.example.abdullah.modal_classes.audiotorium
import com.example.abdullah.repositories.authrepository
import com.example.abdullah.ui.user.fragments.home.userhomeadaptor
import com.google.firebase.auth.FirebaseAuth
import kotlinx.coroutines.launch

class userfavourites : Fragment() {

    lateinit var binding: FragmentUserfavouritesBinding
    lateinit var adapter: userhomeadaptor
    lateinit var viewModel: favouriteviewmodel
    val items = ArrayList<audiotorium>()
    lateinit var authRepository: authrepository

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentUserfavouritesBinding.inflate(inflater, container, false)
        return binding.root
    }

    @SuppressLint("NotifyDataSetChanged")
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = userhomeadaptor(items)
        binding.favRecycle.adapter = adapter
        binding.favRecycle.layoutManager = LinearLayoutManager(requireContext())

        viewModel = favouriteviewmodel()
        authRepository = authrepository()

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
                    val currentUid = authRepository.getCurrentUser()?.uid
                    for (x in it) {
                        if (x.userId == currentUid && x.item != null) {
                            items.add(x.item!!)
                        }
                    }
                    adapter.notifyDataSetChanged()
                }
            }
        }
    }
}