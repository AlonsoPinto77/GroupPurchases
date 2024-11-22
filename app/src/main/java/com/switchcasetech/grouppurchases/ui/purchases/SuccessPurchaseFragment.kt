package com.switchcasetech.grouppurchases.ui.purchases

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.bumptech.glide.Glide
import com.switchcasetech.domain.common.Resource
import com.switchcasetech.grouppurchases.MainViewModel
import com.switchcasetech.grouppurchases.R
import com.switchcasetech.grouppurchases.databinding.FragmentSuccessPurchaseBinding
import com.switchcasetech.grouppurchases.utils.SharedUtils
import org.koin.android.ext.android.inject

class SuccessPurchaseFragment : Fragment() {
    private val articleDetailViewModel : ArticleDetailViewModel by inject()
    private lateinit var binding : FragmentSuccessPurchaseBinding
    private var finalPrice = 0.0
    private val sharedUtils : SharedUtils by inject()

    private val sharedVM: MainViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentSuccessPurchaseBinding.inflate(inflater)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val bundle = arguments
        var articleId = 1
        sharedUtils.setUserCount(requireContext(), 0)

        sharedVM.changeStatusBottomBar(false)

        if(bundle != null){
            articleId = bundle.getSerializable("articleId") as Int
            finalPrice = bundle.getSerializable("finalPrice") as Double
        }
        binding.btnGoHome.setOnClickListener{
            findNavController().navigate(R.id.action_successPurchaseFragment_to_homeFragment)
        }
        articleDetailViewModel.getArticleById(articleId)
        observeArticle()
    }

    fun observeArticle() {
        articleDetailViewModel.getArticleViewState.observe(viewLifecycleOwner) { state ->
            when (state) {
                is Resource.Loading -> {

                }

                is Resource.Success -> {
                    val article = state.data
                    Glide.with(requireContext())
                        .load(article!!.mainImageUrl)
                        .into(binding.imgPurchaseArticle)
                    binding.txtArticlePurName.text = article.shortDesc
                    binding.txtArticlePurName.isSelected = true
                    binding.txtArticlePurPrice.text = "S/. ${finalPrice}"
                    binding.txtArticlePurState.isSelected = true
                    binding.txtArticlePurState.text = getString(R.string.txt_purchase_article_state)
                }

                is Resource.Error -> {
                    Toast.makeText(requireContext(), "Error al cargar Artículo", Toast.LENGTH_SHORT)
                        .show()
                }
            }
        }
    }
}