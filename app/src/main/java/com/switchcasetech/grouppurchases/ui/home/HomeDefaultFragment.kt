package com.switchcasetech.grouppurchases.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.switchcasetech.domain.common.Resource
import com.switchcasetech.domain.interactors.article.Article
import com.switchcasetech.grouppurchases.R
import com.switchcasetech.grouppurchases.databinding.FragmentHomeDefaultBinding
import com.switchcasetech.grouppurchases.ui.adapters.ArticlesAdapter
import org.koin.android.ext.android.inject

class HomeDefaultFragment: Fragment() {
    private val homeDefaultViewModel : HomeDefaultViewModel by inject()
    private lateinit var binding: FragmentHomeDefaultBinding
    private var articlesArray = ArrayList<Article>()
    private lateinit var articleAdapter : ArticlesAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentHomeDefaultBinding.inflate(inflater)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.recyclerArticlesDefault.layoutManager = LinearLayoutManager(requireContext())
        observeArticlesState()
        homeDefaultViewModel.getArticlesDefault()
    }

    private fun observeArticlesState(){
        val lottie = binding.loadingArticlesView.loadingGroupAnim
        homeDefaultViewModel.getArticlesDefaultViewState.observe(viewLifecycleOwner){state->
            when(state){
                is Resource.Loading ->{
                    binding.loadingArticlesView.root.visibility = View.VISIBLE
                    binding.loadingArticlesView.textView.text = "Cargando Articulos"
                    lottie.setAnimation(R.raw.lottie_loading_categories)
                    lottie.playAnimation()
                }
                is Resource.Success ->{
                    lottie.pauseAnimation()
                    binding.loadingArticlesView.root.visibility = View.GONE
                    val startIndex = articlesArray.size // Índice inicial de los nuevos elementos
                    val itemCount = state.data!!.count()
                    articlesArray.addAll(state.data!!)
                    articleAdapter = ArticlesAdapter(articlesArray, requireContext(), findNavController())
                    articleAdapter.notifyItemRangeChanged(startIndex, itemCount)
                    binding.recyclerArticlesDefault.adapter = articleAdapter
                }
                is Resource.Error -> {
                    lottie.pauseAnimation()
                    binding.loadingArticlesView.root.visibility = View.GONE
                    Toast.makeText(requireContext(), "Error al cargar Usuarios", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}