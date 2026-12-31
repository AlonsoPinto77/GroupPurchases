package com.switchcasetech.grouppurchases.ui.introduction

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.EditorInfo
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.switchcasetech.domain.common.Resource
import com.switchcasetech.domain.interactors.user.User
import com.switchcasetech.grouppurchases.R
import com.switchcasetech.grouppurchases.databinding.FragmentWizardTwoBinding
import com.switchcasetech.grouppurchases.ui.adapters.CategoryAdapter
import com.switchcasetech.grouppurchases.ui.adapters.UserSearchAdapter
import org.koin.android.ext.android.inject

class WizardTwoFragment : Fragment() {
    private val wizardTwoViewModel: WizardTwoViewModel by inject()
    private lateinit var binding: FragmentWizardTwoBinding
    private lateinit var userSearchAdapter : UserSearchAdapter
    private var counter = 0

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
        binding.recyclerUserSearchResults.layoutManager = LinearLayoutManager(requireContext())
        binding.btnLetsGo.setOnClickListener {
            findNavController().navigate(R.id.action_pagesContainerFragment_to_homeFragment)
        }

        binding.txtUserSearch.setStartIconOnClickListener{
            var searchName = if(binding.txtUserSearchInputEditText.text.toString().isNotBlank())
            binding.txtUserSearchInputEditText.text.toString().toLowerCase()
                else ""
            if(searchName !="" && searchName.isNotBlank())
                wizardTwoViewModel.getUsersbyName(searchName)
        }

        binding.txtUserSearchInputEditText.setOnEditorActionListener { v, actionId, event ->
            if(!isAdded) false

            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                var searchName = if(binding.txtUserSearchInputEditText.text.toString().isNotBlank())
                    binding.txtUserSearchInputEditText.text.toString().toLowerCase()
                else ""
                if(searchName !="" && searchName.isNotBlank())
                    wizardTwoViewModel.getUsersbyName(searchName)

                true
            } else {
                false
            }
        }
        binding.viewSearchState.root.visibility = View.VISIBLE

        observeUsersState()
        initComponent()
    }

    private fun initComponent() {
        userSearchAdapter = UserSearchAdapter(
            wizardTwoViewModel.userArray,
            requireContext()
        )

        binding.recyclerUserSearchResults.adapter = userSearchAdapter

    }

    private fun observeUsersState(){
        val lottie = binding.loadingUsersView.loadingGroupAnim
        wizardTwoViewModel.getUsersViewState.observe(viewLifecycleOwner){state ->
            when(state){
                is Resource.Loading -> {
                    binding.loadingUsersView.root.visibility= View.VISIBLE
                    binding.loadingUsersView.textView.text = "Buscando Usuarios"
                    lottie.setAnimation(R.raw.lottie_loading_categories)
                    lottie.playAnimation()
                }
                is Resource.Success -> {
                    lottie.pauseAnimation()
                    binding.loadingUsersView.root.visibility= View.GONE
                    if(state.data!!.isNotEmpty()){
                        binding.viewSearchState.root.visibility = View.GONE
                    } else{
                        binding.viewSearchState.lottieSearchState.setAnimation(R.raw.lottie_empty_search)
                        binding.viewSearchState.root.visibility = View.VISIBLE
                        binding.viewSearchState.txtSearchUserState.text = getString(R.string.txt_user_search_state_empty)
                    }
                    wizardTwoViewModel.userArray.clear()
                    wizardTwoViewModel.userArray.addAll(state.data!!)
                    userSearchAdapter.notifyDataSetChanged()

                }

                is Resource.Error -> {
                    lottie.pauseAnimation()
                    binding.loadingUsersView.root.visibility= View.GONE
                    Toast.makeText(requireContext(), "Error al cargar Usuarios", Toast.LENGTH_SHORT).show()
                }
            }
        }

    }
}