package com.switchcasetech.grouppurchases.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.switchcasetech.grouppurchases.databinding.FragmentHomeDefaultBinding

class HomeDefaultFragment: Fragment() {

    private lateinit var binding: FragmentHomeDefaultBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentHomeDefaultBinding.inflate(inflater)
        return binding.root
    }
}