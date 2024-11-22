package com.switchcasetech.grouppurchases.ui.login

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.google.android.gms.auth.api.identity.BeginSignInRequest
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInAccount
import com.google.android.gms.auth.api.signin.GoogleSignInClient
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.android.gms.common.api.ApiException
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.auth.ktx.auth
import com.google.firebase.ktx.Firebase
import com.switchcasetech.grouppurchases.MainViewModel
import com.switchcasetech.grouppurchases.R
import com.switchcasetech.grouppurchases.databinding.FragmentLoginBinding
import com.switchcasetech.grouppurchases.utils.GoogleCredential
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.koin.android.ext.android.inject
import org.koin.androidx.viewmodel.ext.android.viewModel

class LoginFragment : Fragment() {
    private val loginViewModel : LoginViewModel by inject()
    private lateinit var binding: FragmentLoginBinding

    private lateinit var googleCredential: GoogleCredential

    private val sharedVM: MainViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentLoginBinding.inflate(inflater)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        sharedVM.changeStatusBottomBar(false)

        googleCredential = GoogleCredential(
            requireActivity(),
            getString(R.string.default_web_client_id)
        )



        binding.btnLogin.setOnClickListener {
            val email = binding.txtUserEmailInputEditText.text.toString()
            val password = binding.txtUserPasswordInputEditText.text.toString()
            if( email.isNotEmpty() && password.isNotEmpty()){
                binding.btnLogin.isEnabled = false

                Firebase.auth.signInWithEmailAndPassword(email, password)
                    .addOnCompleteListener(requireActivity()) { task ->
                        if (task.isSuccessful) {
                            Log.e("btnLogin","AddComplete")
                            binding.btnLogin.isEnabled = true

                            Toast.makeText(
                                requireContext(),
                                "¡Bienvenido!",
                                Toast.LENGTH_SHORT).show()

                            findNavController()
                                .navigate(R.id.action_loginFragment_to_pagesContainerFragment)

                        }else{
                            Log.e("btnLogin","addOnFailureListener")
                            binding.btnLogin.isEnabled = true
                            Toast.makeText(
                                requireContext(),
                                "Email y/o contraseña no valida",
                                Toast.LENGTH_SHORT).show()
                        }
                }

            }else{
                Toast.makeText(
                    requireContext(),
                    "Ingrese un email y/o contraseña",
                    Toast.LENGTH_SHORT).show()
            }

        }
        binding.txtRegisterDesc.setOnClickListener {
            findNavController().navigate(R.id.action_loginFragment_to_signUpFragment)
        }


        binding.constraintLayout2.setOnClickListener {
            googleCredential.googleLogin {

                    // Handle successful sign-in here
                    val tokenId = idToken ?: ""
                    // Process tokenId or perform further actions
                    if(tokenId.isNotEmpty()){
                        loginViewModel.onSignInWithGoogle(tokenId)
                    }

            }
        }

        initObservers()

    }

    private fun initObservers() {
        loginViewModel.isLoadingCredential.observe(viewLifecycleOwner){
            if(it){
                findNavController().navigate((R.id.action_loginFragment_to_pagesContainerFragment))
            }
        }
    }


}