package com.switchcasetech.grouppurchases.ui.introduction

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.switchcasetech.grouppurchases.MainViewModel
import com.switchcasetech.grouppurchases.databinding.FragmentPagesContainerBinding
import com.switchcasetech.grouppurchases.extensions.SwipeDisabledViewPager
import com.switchcasetech.grouppurchases.ui.adapters.ViewPagerAdapter

class PagesContainerFragment: Fragment() {
    lateinit var binding: FragmentPagesContainerBinding

    private val sharedVM: MainViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        super.onCreateView(inflater, container, savedInstanceState)
        binding = FragmentPagesContainerBinding.inflate(inflater)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        sharedVM.changeStatusBottomBar(false)

        val pageAdapter = ViewPagerAdapter(childFragmentManager)
        pageAdapter.addFragment(IntroductionFragment())
        pageAdapter.addFragment(WizardOneFragment())
        pageAdapter.addFragment(WizardTwoFragment())

        binding.introViewPager.adapter= pageAdapter
    }

    fun getViewPager() : SwipeDisabledViewPager {
        return binding.introViewPager
    }
}