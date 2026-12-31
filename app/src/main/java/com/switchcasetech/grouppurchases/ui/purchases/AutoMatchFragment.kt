package com.switchcasetech.grouppurchases.ui.purchases

import android.os.Bundle
import android.os.Handler
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.RadioButton
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.switchcasetech.domain.common.Resource
import com.switchcasetech.domain.interactors.user.User
import com.switchcasetech.grouppurchases.MainViewModel
import com.switchcasetech.grouppurchases.R
import com.switchcasetech.grouppurchases.databinding.FragmentAutomatchBinding
import com.switchcasetech.grouppurchases.ui.adapters.UserSearchAdapter
import org.koin.android.ext.android.inject

class AutoMatchFragment : Fragment() {
    private val autoMatchViewModel: AutoMatchViewModel by inject()
    private lateinit var binding: FragmentAutomatchBinding
    private var usersArray = ArrayList<User>()
    private var articleId = 1
    private var finalPrice = 0.0
    private lateinit var usersAdapter: UserSearchAdapter

    private val sharedVM: MainViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentAutomatchBinding.inflate(inflater)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        sharedVM.changeStatusBottomBar(false)

        binding.recyclerUsersAutoMatch.layoutManager = LinearLayoutManager(requireContext())
        binding.lottieSearchingUsers.playAnimation()
        showCustomDialogPayment()
        val bundle = arguments
        if(bundle != null){
            articleId = bundle.getSerializable("articleId") as Int
            finalPrice = bundle.getSerializable("finalPrice") as Double
        }
        //autoMatchViewModel.getUsersList()
        observeUsersState(bundle!!)
    }

    fun showCustomDialog(){
        binding.txtAutomatchState.text = getString(R.string.txt_automatch_state_confirm_user)
        val view = layoutInflater.inflate(R.layout.view_confirm_purchase, null)
        val builder = AlertDialog.Builder(this.requireContext(), R.style.CustomAlertDialog)
            .setView(view)
            .setCancelable(false)
            .create().apply {
                this.window!!.attributes.windowAnimations = R.style.CustomAlertDialog
                val confirmButton = view.findViewById<Button>(R.id.btnConfirmAutomatchPur)
                val rejectButton = view.findViewById<Button>(R.id.btnRejectAutomatchPur)
                confirmButton.setOnClickListener {
                    showCustomDialogPayment()
                    this.dismiss()
                }
                rejectButton.setOnClickListener {
                    findNavController().navigate(R.id.action_autoMatchFragment_to_homeFragment)
                    this.dismiss()
                }
            }
        builder.show()
    }

    fun showCustomDialogPayment(){
        binding.txtAutomatchState.text = getString(R.string.txt_automatch_state_confirm_user)
        val view = layoutInflater.inflate(R.layout.view_dialog_pay_method, null)
        val builder = AlertDialog.Builder(this.requireContext(), R.style.CustomAlertDialog)
            .setView(view)
            .setCancelable(false)
            .create().apply {
                this.window!!.attributes.windowAnimations = R.style.CustomAlertDialog
                val txtTitle = view.findViewById<TextView>(R.id.txtPaymentMt)
                txtTitle.text = getString(R.string.txt_payment_method_automatch)
                val confirmButton = view.findViewById<Button>(R.id.btnConfirmPaymentMt)
                val rejectButton = view.findViewById<Button>(R.id.btnCancelPaymentMt)
                val rbtnCardSlected = view.findViewById<RadioButton>(R.id.rbtnCreditCard)
                rbtnCardSlected.isChecked = true
                confirmButton.setOnClickListener {
                    autoMatchViewModel.getUsersList()
                    this.dismiss()
                }
                rejectButton.setOnClickListener {
                    findNavController().navigate(R.id.action_autoMatchFragment_to_homeFragment)
                    this.dismiss()
                }
            }
        builder.show()
    }

    fun observeUsersState(bundle: Bundle){
        autoMatchViewModel.getUsersViewState.observe(viewLifecycleOwner){state ->
            when(state){
                is Resource.Loading-> {

                }
                is Resource.Success->{
                    usersArray.addAll(state.data!!)
                    usersAdapter = UserSearchAdapter(usersArray, requireContext(), "G", true)
                    binding.txtAutomatchState.text = getString(R.string.txt_automatch_state_searching)
                    Handler().postDelayed({
                        binding.lottieSearchingUsers.setAnimation(R.raw.lottie_users_confirm)
                        binding.lottieSearchingUsers.playAnimation()
                        binding.txtAutomatchState.text = getString(R.string.txt_automatch_state_confirm_waiting)
                        binding.recyclerUsersAutoMatch.adapter = usersAdapter
                    }, 2000)
                    Handler().postDelayed({
                        binding.txtAutomatchState.text = getString(R.string.txt_automatch_state_ready)
                        binding.loadingGroupPur.textView.text = getString(R.string.txt_loading_group)
                        binding.loadingGroupPur.root.visibility = View.VISIBLE
                        binding.loadingGroupPur.loadingGroupAnim.setAnimation(R.raw.lottie_loading_categories)
                        binding.loadingGroupPur.loadingGroupAnim.playAnimation()
                    }, 6000)
                    Handler().postDelayed({
                        bundle.putSerializable("articleId", articleId)
                        bundle.putSerializable("finalPrice", finalPrice )
                        findNavController().navigate(R.id.action_autoMatchFragment_to_successPurchaseFragment, bundle)
                    }, 10000)
                }
                is Resource.Error ->{

                }
            }
        }
    }
}