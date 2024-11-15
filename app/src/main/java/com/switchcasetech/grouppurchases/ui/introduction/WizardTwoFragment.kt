package com.switchcasetech.grouppurchases.ui.introduction

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.switchcasetech.grouppurchases.R
import com.switchcasetech.grouppurchases.databinding.FragmentWizardTwoBinding
import org.koin.android.ext.android.inject

class WizardTwoFragment : Fragment() {
    private val wizardTwoViewModel: WizardTwoViewModel by inject()
    private lateinit var binding: FragmentWizardTwoBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentWizardTwoBinding.inflate(inflater)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.btnLetsGo.setOnClickListener {
            findNavController().navigate(R.id.action_pagesContainerFragment_to_homeFragment)
        }
    }
}