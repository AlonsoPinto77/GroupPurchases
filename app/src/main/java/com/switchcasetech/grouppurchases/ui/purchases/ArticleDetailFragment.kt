package com.switchcasetech.grouppurchases.ui.purchases

import android.content.ContentValues.TAG
import android.os.Bundle
import android.os.Handler
import android.text.Html
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Adapter
import android.widget.Button
import android.widget.RadioButton
import android.widget.TextView
import android.widget.Toast
import androidx.activity.addCallback
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
import com.google.android.material.carousel.CarouselLayoutManager
import com.google.android.material.carousel.CarouselSnapHelper
import com.switchcasetech.domain.common.Resource
import com.switchcasetech.domain.interactors.user.User
import com.switchcasetech.grouppurchases.MainActivity
import com.switchcasetech.grouppurchases.MainViewModel
import com.switchcasetech.grouppurchases.R
import com.switchcasetech.grouppurchases.databinding.FragmentArticleDetailBinding
import com.switchcasetech.grouppurchases.databinding.FragmentIntroductionBinding
import com.switchcasetech.grouppurchases.ui.adapters.ImagesCarouselAdapter
import com.switchcasetech.grouppurchases.ui.adapters.UserSearchAdapter
import com.switchcasetech.grouppurchases.utils.SharedUtils
import org.koin.android.ext.android.inject

class ArticleDetailFragment: Fragment() {
    private val articleDetailViewModel : ArticleDetailViewModel by inject()
    private val userSearchViewModel : AutoMatchViewModel by  inject()
    private val sharedUtils : SharedUtils by inject()
    private lateinit var binding : FragmentArticleDetailBinding
    private var imagesUrl = ArrayList<String>()
    private var articleId = 1
    private var finalGrPrice = 0.0
    private var finalIdvPrice = 0.0
    private lateinit var imagesAdapter : ImagesCarouselAdapter
    private lateinit var bottomSheetBehavior: BottomSheetBehavior<View>
    private var usersArray = ArrayList<User>()
    private lateinit var usersAdapter: UserSearchAdapter
    private var countHandler : Handler? = null

    private val sharedVM: MainViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentArticleDetailBinding.inflate(inflater)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val bundle = arguments
        countHandler = Handler()
        if(bundle != null)
            articleId = bundle.getSerializable("articleId") as Int

        sharedVM.changeStatusBottomBar(false)

        articleDetailViewModel.getArticleById(articleId)
        binding.groupPurLayout.recyclerUserSearchInv.layoutManager = LinearLayoutManager(requireContext())
        bottomSheetBehavior = BottomSheetBehavior.from(binding.purchaseView)
        bottomSheetBehavior.isHideable = true
        bottomSheetBehavior.addBottomSheetCallback(object : BottomSheetCallback() {
            override fun onStateChanged(bottomSheet: View, newState: Int) {
                if (newState == BottomSheetBehavior.STATE_EXPANDED) {
                    showCustomDialogPaymentGroup()
                }
            }

            override fun onSlide(bottomSheet: View, slideOffset: Float) {

            }
        })
        binding.groupPurLayout.btnAutoMatch.setOnClickListener{
            bundle!!.putSerializable("articleId", articleId)
            bundle.putSerializable("finalPrice", finalGrPrice )
            findNavController().navigate(R.id.action_articleDetailFragment_to_autoMatchFragment, bundle)
        }

        binding.btnGroupPurchase.setOnClickListener {
            setBottomSheetBehaviorExpanded(true)
        }

        binding.btnIndividualPurchase.setOnClickListener {
            bundle!!.putSerializable("articleId", articleId)
            bundle.putSerializable("finalPrice", finalIdvPrice)
            showCustomDialogPaymentIndv(bundle)
        }

        binding.headerArticle.imgIconBack.setImageResource(R.drawable.ic_left_arrow)
        binding.headerArticle.imgIconBack.visibility = View.VISIBLE
        binding.headerArticle.imgIconBack.setOnClickListener{
            findNavController().navigate(R.id.action_articleDetailFragment_to_homeFragment)
        }

        observeArticle()
        observeUsersState(bundle!!)
    }

    private fun setBottomSheetBehaviorExpanded(state: Boolean){
        if (state){
            userSearchViewModel.getUsersList()
            bottomSheetBehavior.state = BottomSheetBehavior.STATE_EXPANDED
        }
        else
            bottomSheetBehavior.state = BottomSheetBehavior.STATE_HIDDEN
    }


    fun showCustomDialog(bundle : Bundle){
        val view = layoutInflater.inflate(R.layout.view_confirm_purchase, null)
        val builder = AlertDialog.Builder(this.requireContext(), R.style.CustomAlertDialog)
            .setView(view)
            .setCancelable(false)
            .create().apply {
                this.window!!.attributes.windowAnimations = R.style.CustomAlertDialog
                val txtAlert = view.findViewById<TextView>(R.id.txtAlertConfirmPurchase)
                txtAlert.text = getText(R.string.txt_confirm_purchase_indv)
                val confirmButton = view.findViewById<Button>(R.id.btnConfirmAutomatchPur)
                val rejectButton = view.findViewById<Button>(R.id.btnRejectAutomatchPur)
                confirmButton.setOnClickListener {
                    Handler().postDelayed({
                        findNavController().navigate(R.id.action_articleDetailFragment_to_successPurchaseFragment, bundle)
                    },3000)

                    this.dismiss()
                }
                rejectButton.setOnClickListener {
                    this.dismiss()
                }
            }
        builder.show()
    }

    fun showCustomDialogPaymentIndv(bundle : Bundle){
        val view = layoutInflater.inflate(R.layout.view_dialog_pay_method, null)
        val builder = AlertDialog.Builder(this.requireContext(), R.style.CustomAlertDialog)
            .setView(view)
            .setCancelable(false)
            .create().apply {
                this.window!!.attributes.windowAnimations = R.style.CustomAlertDialog
                val txtTitle = view.findViewById<TextView>(R.id.txtPaymentMt)
                txtTitle.text = getString(R.string.txt_confirm_purchase_indv)
                val confirmButton = view.findViewById<Button>(R.id.btnConfirmPaymentMt)
                val rejectButton = view.findViewById<Button>(R.id.btnCancelPaymentMt)
                val rbtnCardSlected = view.findViewById<RadioButton>(R.id.rbtnCreditCard)
                rbtnCardSlected.isChecked = true
                confirmButton.setOnClickListener {
                    binding.loadingArticleItemView.textView.text = getString(R.string.txt_loading_group)
                    binding.loadingArticleItemView.root.visibility = View.VISIBLE
                    binding.fabCart.visibility = View.GONE
                    binding.loadingArticleItemView.loadingGroupAnim.setAnimation(R.raw.lottie_loading_categories)
                    binding.loadingArticleItemView.loadingGroupAnim.playAnimation()
                    Handler().postDelayed({
                        findNavController().navigate(R.id.action_articleDetailFragment_to_successPurchaseFragment, bundle)
                    },3000)
                    this.dismiss()
                }
                rejectButton.setOnClickListener {
                    this.dismiss()
                }
            }
        builder.show()
    }

    fun showCustomDialogPaymentGroup(){
        val view = layoutInflater.inflate(R.layout.view_dialog_pay_method, null)
        val builder = AlertDialog.Builder(this.requireContext(), R.style.CustomAlertDialog)
            .setView(view)
            .setCancelable(false)
            .create().apply {
                this.window!!.attributes.windowAnimations = R.style.CustomAlertDialog
                val confirmButton = view.findViewById<Button>(R.id.btnConfirmPaymentMt)
                val rejectButton = view.findViewById<Button>(R.id.btnCancelPaymentMt)
                val rbtnCardSlected = view.findViewById<RadioButton>(R.id.rbtnCreditCard)
                rbtnCardSlected.isChecked = true
                confirmButton.setOnClickListener {
                    this.dismiss()
                }
                rejectButton.setOnClickListener {
                    findNavController().navigate(R.id.action_articleDetailFragment_to_homeFragment)
                    this.dismiss()
                }
            }
        builder.show()
    }



    private fun setUpCarouselRecyclerView(imagesUrl : List<String>){
        val layoutManager = CarouselLayoutManager()
        binding.recyclerCarouselItemContainer.layoutManager = layoutManager
        CarouselSnapHelper().attachToRecyclerView(binding.recyclerCarouselItemContainer)
        binding.recyclerCarouselItemContainer.adapter = ImagesCarouselAdapter(imagesUrl, requireContext())
    }

    fun observeUsersState(bundle: Bundle){
        userSearchViewModel.getUsersViewState.observe(viewLifecycleOwner){ state->
            when(state){
                is Resource.Loading -> {

                }
                is Resource.Success -> {
                    var switchHandlerFlag = false
                    usersArray.addAll(state.data!!)
                    usersAdapter = UserSearchAdapter(usersArray, requireContext(), "G", sharedUtils = sharedUtils)
                    binding.groupPurLayout.recyclerUserSearchInv.adapter = usersAdapter
                    var updateUserCount = object :  Runnable{
                        override fun run() {
                            if(!isAdded)
                                return
                            var userCount = sharedUtils.getUserCount(requireContext())
                            if(userCount >= 5 && !switchHandlerFlag){
                                switchHandlerFlag = true
                                sharedUtils.setUserCount(requireContext(), 0)
                                binding.loadingArticleItemView.textView.text = getString(R.string.txt_loading_group)
                                binding.groupPurLayout.groupLoadingView.loadingGroupAnim.setAnimation(R.raw.lottie_loading_categories)
                                binding.groupPurLayout.groupLoadingView.root.visibility = View.VISIBLE
                                Handler().postDelayed({
                                    bundle.putSerializable("articleId", articleId)
                                    bundle.putSerializable("finalPrice", finalIdvPrice)
                                    findNavController().navigate(R.id.action_articleDetailFragment_to_successPurchaseFragment, bundle)
                                },4000)
                            }
                            countHandler!!.postDelayed(this, 2000)
                        }
                    }
                    countHandler!!.post(updateUserCount)

                }
                is Resource.Error -> {
                    Toast.makeText(requireContext(), "Error al cargar Usuarios", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    fun observeArticle(){
        val lottie = binding.loadingArticleItemView.loadingGroupAnim
        articleDetailViewModel.getArticleViewState.observe(viewLifecycleOwner){state ->
            when(state){
                is Resource.Loading-> {
                    binding.loadingArticleItemView.root.visibility = View.VISIBLE
                    binding.fabCart.visibility = View.GONE
                    lottie.setAnimation(R.raw.lottie_loading_categories)
                    lottie.playAnimation()
                    binding.loadingArticleItemView.textView.text = "Cargando Artículo"
                }
                is Resource.Success->{
                    lottie.pauseAnimation()
                    val article = state.data
                    binding.fabCart.visibility = View.VISIBLE
                    binding.loadingArticleItemView.root.visibility = View.GONE
                    setUpCarouselRecyclerView(article!!.imagesUrl!!)
                    binding.txtArticleName.text = article.shortDesc
                    binding.txtArticlePriceGroup.text = "S/. ${article.groupPrice}"
                    binding.txtArticlePriceGroupDesc.text = getString(R.string.txt_article_zapatilla_price_group_desc_condition)
                    binding.txtArticlePriceInd.text = "\t\tÓ\nS/. ${article.individualPrice} x compra individual"
                    binding.txtArticleDescription.text = article.longDesc
                    articleId=article.articleId
                    finalGrPrice=article.groupPrice
                    finalIdvPrice = article.individualPrice
                }
                is Resource.Error ->{
                    binding.loadingArticleItemView.root.visibility = View.GONE
                    Toast.makeText(requireContext(), "Error al cargar Artículo", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

}