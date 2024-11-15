package com.switchcasetech.grouppurchases.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.switchcasetech.grouppurchases.R
import com.switchcasetech.grouppurchases.databinding.FragmentCategoryObjectBinding
import com.switchcasetech.grouppurchases.utils.*
import org.koin.android.ext.android.inject

class CategoryObjectFragment: Fragment() {
    private val categoryObjectViewModel : CategoryObjectViewModel by inject()
    private lateinit var binding : FragmentCategoryObjectBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentCategoryObjectBinding.inflate(inflater)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

    }
}