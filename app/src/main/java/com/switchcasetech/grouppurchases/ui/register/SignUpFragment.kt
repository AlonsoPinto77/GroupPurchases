package com.switchcasetech.grouppurchases.ui.register

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.switchcasetech.grouppurchases.R
import com.switchcasetech.grouppurchases.databinding.FragmentSignupBinding
import com.switchcasetech.grouppurchases.utils.GoogleCredential
import org.koin.android.ext.android.inject

class SignUpFragment : Fragment() {
    private val signUpViewModel : SignUpViewModel by inject()
    private lateinit var binding: FragmentSignupBinding

    private lateinit var googleCredential: GoogleCredential

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentSignupBinding.inflate(inflater)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        googleCredential = GoogleCredential(
            requireActivity(),
            getString(R.string.default_web_client_id)
        )

        binding.txtLoginDesc.setOnClickListener {
            findNavController().navigate(R.id.action_signUpFragment_to_loginFragment)
        }

        binding.constraintLayout3.setOnClickListener {
            googleCredential.googleLogin {
                val tokenId = idToken ?: ""

                if(tokenId.isNotEmpty()){
                    signUpViewModel.onSignUpWithGoogle(tokenId)
                }
            }
        }

        initObserver()
    }

    private fun initObserver() {
        signUpViewModel.isLoadingCredential.observe(viewLifecycleOwner){
            if(it){
                findNavController().navigate(R.id.action_signUpFragment_to_loginFragment)
            }
        }
    }
}