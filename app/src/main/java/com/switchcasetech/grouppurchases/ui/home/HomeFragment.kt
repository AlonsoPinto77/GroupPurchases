package com.switchcasetech.grouppurchases.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.viewpager2.widget.ViewPager2
import com.switchcasetech.grouppurchases.R
import com.switchcasetech.grouppurchases.databinding.FragmentHomeBinding
import com.switchcasetech.grouppurchases.ui.adapters.CategoryTabsAdapter
import com.switchcasetech.grouppurchases.utils.*
import org.koin.android.ext.android.inject

class HomeFragment: Fragment() {
    private val homeViewModel : HomeViewModel by inject()

    private lateinit var binding : FragmentHomeBinding
    private lateinit var categoryTabsAdapter: CategoryTabsAdapter
    private lateinit var viewPager: ViewPager2

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentHomeBinding.inflate(inflater)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        categoryTabsAdapter = CategoryTabsAdapter(this)
        viewPager = view.findViewById(R.id.pagerCategories)
        viewPager.adapter = categoryTabsAdapter
    }

}