package com.switchcasetech.grouppurchases.ui.introduction

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.annotation.RawRes
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.switchcasetech.domain.common.Resource
import com.switchcasetech.domain.interactors.categories.Category
import com.switchcasetech.grouppurchases.R
import com.switchcasetech.grouppurchases.databinding.FragmentWizardOneBinding
import com.switchcasetech.grouppurchases.ui.adapters.CategoryAdapter
import org.koin.android.ext.android.inject

class WizardOneFragment: Fragment() {
    private val wizardOneViewModel: WizardOneViewModel by inject()
    private lateinit var binding : FragmentWizardOneBinding
    private var categoryArray = ArrayList<Category>()
    private lateinit var categoriesAdapter: CategoryAdapter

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
        binding.recyclerCategories.layoutManager = LinearLayoutManager(requireContext())
        wizardOneViewModel.getCategories()
        binding.btnWizContinue.setOnClickListener {
            (parentFragment as PagesContainerFragment).getViewPager().currentItem = 2
        }
        observeCategoriesState()
    }

    private fun observeCategoriesState(){
        val lottie = binding.loadingCategoriesView.loadingGroupAnim
        wizardOneViewModel.getCategoriesViewState.observe(viewLifecycleOwner){state->
            when(state){
                is Resource.Loading -> {
                    binding.loadingCategoriesView.root.visibility= View.VISIBLE
                    lottie.setAnimation(R.raw.lottie_loading_categories)
                    lottie.playAnimation()
                    binding.loadingCategoriesView.textView.text = "Cargando Categorias"
                }
                is Resource.Success -> {
                    lottie.pauseAnimation()
                    binding.loadingCategoriesView.root.visibility= View.GONE
                    categoryArray.addAll(state.data!!)
                    categoriesAdapter = CategoryAdapter(categoryArray, requireActivity())
                    binding.recyclerCategories.adapter = categoriesAdapter
                }

                is Resource.Error -> {
                    lottie.pauseAnimation()
                    binding.loadingCategoriesView.root.visibility= View.GONE
                    Toast.makeText(requireContext(), "Error al cargar Categorias", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}