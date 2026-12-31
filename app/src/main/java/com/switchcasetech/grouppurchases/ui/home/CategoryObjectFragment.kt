package com.switchcasetech.grouppurchases.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.switchcasetech.domain.common.Resource
import com.switchcasetech.domain.interactors.article.Article
import com.switchcasetech.grouppurchases.R
import com.switchcasetech.grouppurchases.databinding.FragmentCategoryObjectBinding
import com.switchcasetech.grouppurchases.ui.adapters.ArticlesAdapter
import com.switchcasetech.grouppurchases.ui.purchases.ArticleDetailViewModel
import com.switchcasetech.grouppurchases.utils.*
import org.koin.android.ext.android.inject

class CategoryObjectFragment: Fragment() {
    private val categoriesObjectViewModel : CategoryObjectViewModel by inject()
    private lateinit var binding : FragmentCategoryObjectBinding
    private var categoryId = "Calzado"
    private var articlesArray = ArrayList<Article>()
    private lateinit var articleAdapter : ArticlesAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentCategoryObjectBinding.inflate(inflater)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val bundle = arguments
        if(bundle !=null)
            categoryId = bundle.getSerializable("categoryId") as String
        categoriesObjectViewModel.getArticles(categoryId)
        binding.recyclerArticlesObject.layoutManager = LinearLayoutManager(requireContext())
        observeArticleState()
    }

    fun observeArticleState(){
        val lottie = binding.loadingArticlesViewObj.loadingGroupAnim
        categoriesObjectViewModel.getArticlesViewState.observe(viewLifecycleOwner){state->
            when(state){
                is Resource.Loading ->{
                    binding.loadingArticlesViewObj.root.visibility = View.VISIBLE
                    binding.loadingArticlesViewObj.textView.text = "Cargando Articulos"
                    lottie.setAnimation(R.raw.lottie_loading_categories)
                    lottie.playAnimation()
                }
                is Resource.Success ->{
                    lottie.pauseAnimation()
                    binding.loadingArticlesViewObj.root.visibility = View.GONE
                    val startIndex = articlesArray.size // Índice inicial de los nuevos elementos
                    val itemCount = state.data!!.count()
                    articlesArray.addAll(state.data!!)
                    articleAdapter = ArticlesAdapter(articlesArray, requireContext(), findNavController())
                    articleAdapter.notifyItemRangeChanged(startIndex, itemCount)
                    binding.recyclerArticlesObject.adapter = articleAdapter
                }
                is Resource.Error -> {
                    lottie.pauseAnimation()
                    binding.loadingArticlesViewObj.root.visibility = View.GONE
                    Toast.makeText(requireContext(), "Error al cargar Usuarios", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}