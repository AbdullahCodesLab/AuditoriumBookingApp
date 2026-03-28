package com.example.abdullah.ui.admin.fragments.order

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.abdullah.R
import com.example.abdullah.databinding.FragmentOrderfragmentBinding
import com.example.abdullah.modal_classes.booking
import kotlinx.coroutines.launch


class orderfragment : Fragment() {
lateinit var viewmodel:orderfragmentviewmodel
    lateinit var adaptor: orderfragmentadaptor
    lateinit var binding: FragmentOrderfragmentBinding
    val items=ArrayList<booking>()



    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding= FragmentOrderfragmentBinding.inflate(inflater,container,false)
        return binding.root
    }
    @SuppressLint("NotifyDataSetChanged")
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adaptor= orderfragmentadaptor(items)

        binding.recyclerview.adapter=adaptor
        binding.recyclerview.layoutManager= LinearLayoutManager(context)

        viewmodel= orderfragmentviewmodel()
        lifecycleScope.launch {
            viewmodel.failureMessage.collect {
                it?.let {
                    Toast.makeText(context, it, Toast.LENGTH_SHORT).show()
                }
            }
        }
        lifecycleScope.launch {
            viewmodel.data.collect {
                it?.let {
                    items.clear()
                    items.addAll(it)
                    adaptor.notifyDataSetChanged()
                }
            }
        }

        binding.button.setOnClickListener {
            lifecycleScope.launch {
                viewmodel.failureMessage.collect {
                    it?.let {
                        Toast.makeText(context, it, Toast.LENGTH_SHORT).show()
                    }
                }
            }
            lifecycleScope.launch {
                viewmodel.data.collect {
                    it?.let {
                        items.clear()
                        items.addAll(it)
                        adaptor.notifyDataSetChanged()
                    }
                }
            }
        }

        binding.button2.setOnClickListener {
            lifecycleScope.launch {
                viewmodel.failureMessage.collect {
                    it?.let {
                        Toast.makeText(context, it, Toast.LENGTH_SHORT).show()
                    }
                }
            }
            lifecycleScope.launch {
                viewmodel.data.collect {
                    it?.let {
                        items.clear()

                        for (i in it){
                            if (i.status=="Order Placed"){
                                items.add(i)
                            }
                        }
//                        items.addAll(it)
                        adaptor.notifyDataSetChanged()
                    }
                }
            }
        }

        binding.button6.setOnClickListener {
            lifecycleScope.launch {
                viewmodel.failureMessage.collect {
                    it?.let {
                        Toast.makeText(context, it, Toast.LENGTH_SHORT).show()
                    }
                }
            }
            lifecycleScope.launch {
                viewmodel.data.collect {
                    it?.let {
                        items.clear()

                        for (i in it){
                            if (i.status=="Confirm Booking"){
                                items.add(i)
                            }
                        }
//                        items.addAll(it)
                        adaptor.notifyDataSetChanged()
                    }
                }
            }
        }








    }


}