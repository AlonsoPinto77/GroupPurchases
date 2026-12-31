package com.switchcasetech.grouppurchases.ui.adapters

import android.os.Bundle
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import androidx.lifecycle.Lifecycle
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.switchcasetech.grouppurchases.ui.home.CategoryObjectFragment
import com.switchcasetech.grouppurchases.ui.home.HomeFragment
import com.switchcasetech.grouppurchases.ui.introduction.IntroductionFragment
import com.switchcasetech.grouppurchases.ui.introduction.WizardOneFragment
import com.switchcasetech.grouppurchases.ui.introduction.WizardTwoFragment
import com.switchcasetech.grouppurchases.utils.*
import kotlin.jvm.Throws

class CategoryTabsAdapter(fragmentManager: FragmentManager, lifecycle: Lifecycle) :
    FragmentStateAdapter(fragmentManager, lifecycle) {
    private var fragmentList = ArrayList<Fragment>()
    private var fragmentTitles = ArrayList<String>()
    // Returns the number of fragments
    override fun getItemCount(): Int {
        return fragmentList.size
    }
    // Creates the fragment for the given position
    override fun createFragment(position: Int): Fragment {
        return fragmentList[position]
    }
    // Adds a fragment and its title to the list
    fun addFragment(fragment: Fragment, title: String) {
        fragmentList.add(fragment)
        fragmentTitles.add(title)
    }
    // Retrieves the title of the fragment at the given position
    fun getPageTitle(position: Int): String {
        return fragmentTitles[position]
    }
}