package com.switchcasetech.grouppurchases.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.viewpager2.widget.ViewPager2
import com.switchcasetech.grouppurchases.R
import com.switchcasetech.grouppurchases.ui.adapters.CategoryTabsAdapter
import com.switchcasetech.grouppurchases.utils.*

class HomeFragment: Fragment() {

    private lateinit var categoryTabsAdapter: CategoryTabsAdapter
    private lateinit var viewPager: ViewPager2

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_home, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        categoryTabsAdapter = CategoryTabsAdapter(this)
        viewPager = view.findViewById(R.id.pagerCategories)
        viewPager.adapter = categoryTabsAdapter
    }

}