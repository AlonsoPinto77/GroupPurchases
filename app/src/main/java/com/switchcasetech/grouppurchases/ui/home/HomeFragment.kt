package com.switchcasetech.grouppurchases.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.tabs.TabLayoutMediator
import com.switchcasetech.grouppurchases.R
import com.switchcasetech.grouppurchases.databinding.FragmentHomeBinding
import com.switchcasetech.grouppurchases.ui.adapters.CategoryTabsAdapter
import com.switchcasetech.grouppurchases.ui.introduction.IntroductionFragment
import com.switchcasetech.grouppurchases.ui.introduction.WizardOneFragment
import com.switchcasetech.grouppurchases.ui.introduction.WizardTwoFragment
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
        categoryTabsAdapter = CategoryTabsAdapter(childFragmentManager, lifecycle)
        viewPager = binding.pagerCategories
        viewPager.adapter = categoryTabsAdapter
        viewPager.offscreenPageLimit = 4
        categoryTabsAdapter.addFragment(HomeDefaultFragment(), getString(R.string.txt_tab_home))
        categoryTabsAdapter.addFragment(WizardOneFragment(), getString(R.string.txt_tab_food))
        categoryTabsAdapter.addFragment(WizardTwoFragment(), getString(R.string.txt_tab_house))
        categoryTabsAdapter.addFragment(IntroductionFragment(), getString(R.string.txt_tab_pets))
        /*binding.tabCategoriesLayout.addTab(binding.tabCategoriesLayout.newTab().setText(R.string.txt_tab_home))
        binding.tabCategoriesLayout.addTab(binding.tabCategoriesLayout.newTab().setText(R.string.txt_tab_food))
        binding.tabCategoriesLayout.addTab(binding.tabCategoriesLayout.newTab().setText(R.string.txt_tab_house))
        binding.tabCategoriesLayout.addTab(binding.tabCategoriesLayout.newTab().setText(R.string.txt_tab_pets))*/

        TabLayoutMediator(binding.tabCategoriesLayout, binding.pagerCategories){ tab, position ->
            tab.text = categoryTabsAdapter.getPageTitle(position)
            viewPager.setCurrentItem(tab.position, true)
        }.attach()

    }

}