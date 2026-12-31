package com.switchcasetech.grouppurchases.ui.introduction

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.airbnb.lottie.LottieDrawable
import com.switchcasetech.grouppurchases.databinding.FragmentIntroductionBinding

class IntroductionFragment : Fragment() {
    private lateinit var binding : FragmentIntroductionBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentIntroductionBinding.inflate(inflater)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        startAnimation()
    }

    fun startAnimation(){
        val introAnimation = binding.introAnim
        introAnimation.setMinAndMaxFrame(0,120)
        introAnimation.playAnimation()
        introAnimation.repeatCount = LottieDrawable.INFINITE

        binding.btnImReady.setOnClickListener {
            (parentFragment as PagesContainerFragment).binding.introViewPager.currentItem = 1
        }
    }
}