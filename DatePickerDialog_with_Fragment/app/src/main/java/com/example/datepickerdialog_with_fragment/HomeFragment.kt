package com.example.datepickerdialog_with_fragment

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import 'in'.sushil.datepickerdialog_with_fragment.FragmentHomeBinding



class HomeFragment: Fragment(R.layout.fragment_home) {
    private var bind: FragmentHomeBinding?=null
    private val binding get()=bind!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding=FragmentHomeBinding.bind(view)

    }
}