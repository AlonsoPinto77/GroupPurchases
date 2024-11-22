package com.switchcasetech.grouppurchases.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.viewpager2.widget.ViewPager2
import com.bumptech.glide.Glide
import com.google.android.material.tabs.TabLayoutMediator
import com.switchcasetech.domain.common.Resource
import com.switchcasetech.domain.interactors.categories.Category
import com.switchcasetech.grouppurchases.MainViewModel
import com.switchcasetech.grouppurchases.R
import com.switchcasetech.grouppurchases.databinding.FragmentHomeBinding
import com.switchcasetech.grouppurchases.ui.adapters.CategoryTabsAdapter
import com.switchcasetech.grouppurchases.ui.introduction.IntroductionFragment
import com.switchcasetech.grouppurchases.ui.introduction.WizardOneFragment
import com.switchcasetech.grouppurchases.ui.introduction.WizardOneViewModel
import com.switchcasetech.grouppurchases.ui.introduction.WizardTwoFragment
import org.koin.android.ext.android.inject

class HomeFragment: Fragment() {
    private val homeViewModel : HomeViewModel by inject()
    private val categoryViewModel : WizardOneViewModel by inject()
    private lateinit var binding : FragmentHomeBinding
    private lateinit var categoryTabsAdapter: CategoryTabsAdapter
    private lateinit var viewPager: ViewPager2
    private var categoryArray = ArrayList<Category>()

    private val sharedVM: MainViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentHomeBinding.inflate(inflater)
        categoryViewModel.getCategories()
        observeCategories()
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        sharedVM.changeStatusBottomBar(true)

        Glide.with(this)
            .load(R.drawable.join_to_save_logo)
            .circleCrop()
            .into(binding.headerHome.imgIconBack)
        binding.headerHome.imgIconBack.visibility = View.VISIBLE
    }

    fun observeCategories(){
        categoryViewModel.getCategoriesViewState.observe(viewLifecycleOwner){state ->
            when(state){
                is Resource.Loading ->{

                }
                is Resource.Success ->{
                    categoryArray.addAll(state.data!!)
                    if(categoryArray.isNotEmpty()){
                        categoryTabsAdapter = CategoryTabsAdapter(childFragmentManager, lifecycle)
                        viewPager = binding.pagerCategories
                        viewPager.adapter = categoryTabsAdapter
                        viewPager.offscreenPageLimit = 4
                        categoryTabsAdapter.addFragment(HomeDefaultFragment(), getString(R.string.txt_tab_home))
                        for(category in categoryArray){
                            if(!category.categoryId.equals("Mix de Ofertas")){
                                val bundle = Bundle()
                                bundle.putSerializable("categoryId", category.categoryId)
                                val objFragment = CategoryObjectFragment()
                                objFragment.arguments = bundle
                                categoryTabsAdapter.addFragment(objFragment, category.categoryId)
                            }
                        }
                        TabLayoutMediator(binding.tabCategoriesLayout, binding.pagerCategories){ tab, position ->
                            tab.text = categoryTabsAdapter.getPageTitle(position)
                            viewPager.setCurrentItem(tab.position, true)
                        }.attach()

                    }

                }
                is Resource.Error ->{
                    Toast.makeText(requireContext(), "Error al cargar Categorias", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

}