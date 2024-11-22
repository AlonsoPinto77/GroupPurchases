package com.switchcasetech.grouppurchases.ui.register

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.google.firebase.auth.ktx.auth
import com.google.firebase.ktx.Firebase
import com.switchcasetech.grouppurchases.MainViewModel
import com.switchcasetech.grouppurchases.R
import com.switchcasetech.grouppurchases.databinding.FragmentSignupBinding
import com.switchcasetech.grouppurchases.utils.GoogleCredential
import org.koin.android.ext.android.inject

class SignUpFragment : Fragment() {
    private val signUpViewModel : SignUpViewModel by inject()
    private lateinit var binding: FragmentSignupBinding

    private lateinit var googleCredential: GoogleCredential

    private val sharedVM: MainViewModel by activityViewModels()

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

        sharedVM.changeStatusBottomBar(false)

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

        binding.btnSignUp.setOnClickListener {
            val email = binding.txtUserRegEmailInputEditText.text.toString()
            val password = binding.txtUserRegPasswordInputEditText.text.toString()
            val passwordRepeat = binding.txtUserRegPasswordRepInputEditText.text.toString()

            if(email.isEmpty() || password.isEmpty() || passwordRepeat.isEmpty()){
                Toast.makeText(
                    requireContext(),
                    "Ingrese un email y/o contraseña",
                    Toast.LENGTH_SHORT).show()
            }else if(password != passwordRepeat){
                Toast.makeText(
                    requireContext(),
                    "La contraseña debe ser similar",
                    Toast.LENGTH_SHORT).show()
            }else if(password.count() < 6){
                Toast.makeText(
                    requireContext(),
                    "La contraseña debe ser mayor a 6 caracteres",
                    Toast.LENGTH_SHORT).show()
            } else{
                binding.btnSignUp.isEnabled = false
                Firebase.auth.createUserWithEmailAndPassword(email, password)
                    .addOnCompleteListener(requireActivity()) { task ->
                        if (task.isSuccessful) {

                            binding.btnSignUp.isEnabled = true
                            Log.d("CreateUser", "createUserWithEmail: ${Firebase.auth.currentUser}")
                            Toast.makeText(
                                requireContext(),
                                "Usuario creado",
                                Toast.LENGTH_SHORT,
                            ).show()

                            findNavController().navigate(R.id.action_signUpFragment_to_loginFragment)

                        } else {
                            binding.btnSignUp.isEnabled = true
                            Toast.makeText(
                                requireContext(),
                                "Se encontro un problema al momento del registro",
                                Toast.LENGTH_SHORT,
                            ).show()
                        }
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