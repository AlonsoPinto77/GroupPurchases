package com.switchcasetech.grouppurchases.ui.purchases

import android.content.ContentValues.TAG
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Adapter
import android.widget.Toast
import androidx.activity.addCallback
import androidx.fragment.app.Fragment
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
import com.google.android.material.carousel.CarouselLayoutManager
import com.google.android.material.carousel.CarouselSnapHelper
import com.switchcasetech.domain.common.Resource
import com.switchcasetech.grouppurchases.MainActivity
import com.switchcasetech.grouppurchases.R
import com.switchcasetech.grouppurchases.databinding.FragmentArticleDetailBinding
import com.switchcasetech.grouppurchases.databinding.FragmentIntroductionBinding
import com.switchcasetech.grouppurchases.ui.adapters.ImagesCarouselAdapter
import org.koin.android.ext.android.inject

class ArticleDetailFragment: Fragment() {
    private val articleDetailViewModel : ArticleDetailViewModel by inject()
    private lateinit var binding : FragmentArticleDetailBinding
    private var imagesUrl = ArrayList<String>()
    private lateinit var imagesAdapter : ImagesCarouselAdapter
    private lateinit var bottomSheetBehavior: BottomSheetBehavior<View>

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
        var articleId = 1
        if(bundle != null)
            articleId = bundle.getSerializable("articleId") as Int
        articleDetailViewModel.getArticleById(articleId)
        bottomSheetBehavior = BottomSheetBehavior.from(binding.purchaseView)
        bottomSheetBehavior.isHideable = true
        bottomSheetBehavior.addBottomSheetCallback(object : BottomSheetCallback() {
            override fun onStateChanged(bottomSheet: View, newState: Int) {
                if (newState == BottomSheetBehavior.STATE_HIDDEN) {
                    //cleanResultView()
                }
            }

            override fun onSlide(bottomSheet: View, slideOffset: Float) {

            }
        })

        /*requireActivity().onBackPressedDispatcher.addCallback(viewLifecycleOwner){
            if(bottomSheetBehavior.state == BottomSheetBehavior.STATE_EXPANDED)
                setBottomSheetBehaviorExpanded(false)
            else
                try{
                    activity?.onBackPressed()
                } catch (e : Exception){
                    Log.e("onBackPressedError", e.message.toString())
                }
        }*/

        binding.btnGroupPurchase.setOnClickListener {
            setBottomSheetBehaviorExpanded(true)
        }
        observeArticle()
    }

    private fun setBottomSheetBehaviorExpanded(state: Boolean){
        if (state)
            bottomSheetBehavior.state = BottomSheetBehavior.STATE_EXPANDED
        else
            bottomSheetBehavior.state = BottomSheetBehavior.STATE_HIDDEN
    }

    private fun setUpCarouselRecyclerView(imagesUrl : List<String>){
        val layoutManager = CarouselLayoutManager()
        binding.recyclerCarouselItemContainer.layoutManager = layoutManager
        CarouselSnapHelper().attachToRecyclerView(binding.recyclerCarouselItemContainer)
        binding.recyclerCarouselItemContainer.adapter = ImagesCarouselAdapter(imagesUrl, requireContext())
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
                }
                is Resource.Error ->{
                    binding.loadingArticleItemView.root.visibility = View.GONE
                    Toast.makeText(requireContext(), "Error al cargar Artículo", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}