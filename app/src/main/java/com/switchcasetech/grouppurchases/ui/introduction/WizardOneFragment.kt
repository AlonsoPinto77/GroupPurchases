package com.switchcasetech.grouppurchases.ui.introduction

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.switchcasetech.grouppurchases.databinding.FragmentWizardOneBinding
import org.koin.android.ext.android.inject

class WizardOneFragment: Fragment() {
    private val wizardOneViewModel: WizardOneViewModel by inject()
    private lateinit var binding : FragmentWizardOneBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentWizardOneBinding.inflate(inflater)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.btnWizContinue.setOnClickListener {
            (parentFragment as PagesContainerFragment).getViewPager().currentItem = 2
        }
    }
}