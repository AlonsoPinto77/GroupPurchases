package com.switchcasetech.grouppurchases.ui.adapters

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.navigation.NavController
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions
import com.switchcasetech.domain.interactors.article.Article
import com.switchcasetech.grouppurchases.R
import com.switchcasetech.grouppurchases.databinding.RowArticleHomePageBinding

class ArticlesAdapter(private val items: ArrayList<Article>, private val context: Context, private val navController: NavController):
RecyclerView.Adapter<ArticlesAdapter.ArticleRowViewHolder>(){
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ArticleRowViewHolder {
        val binding = RowArticleHomePageBinding.inflate(LayoutInflater.from(parent.context),
            parent, false)
        return ArticleRowViewHolder(binding)
    }

    override fun getItemCount(): Int {
        return if(items.size%2==0)
            (items.size/2)
        else
            ((items.size+1)/2)
    }

    override fun onBindViewHolder(holder: ArticleRowViewHolder, position: Int) {
        with(holder){
            var posPair = position+position
            var posNone = (position+(position+1))
            if(!items[posPair].mainImageUrl.isNullOrEmpty()){
                Glide.with(context)
                    .load(items[posPair].mainImageUrl)
                    .into(binding.imgArticleLeft)
            }
            binding.txtArticleDescLeft.text = items[posPair].shortDesc
            binding.txtArticleDescLeft.isSelected = true
            binding.txtArticlePriceGrLeft.text = "Precio Grupal:\t\tS/. ${items[posPair].groupPrice}"
            binding.txtArticlePricePrLeft.text = "Precio Individual:\t\tS/. ${items[posPair].individualPrice}"
            binding.constraintLayoutLeft.setOnClickListener {
                val bundle = Bundle()
                bundle.putSerializable("articleId", items[posPair].articleId)
                navController.navigate(R.id.action_homeFragment_to_articleDetailFragment, bundle)
            }

            if(!items[posNone].mainImageUrl.isNullOrEmpty()){
                Glide.with(context)
                    .load(items[posNone].mainImageUrl)
                    .into(binding.imgArticleRight)
            }
            binding.txtArticleDescRight.text = items[posNone].shortDesc
            binding.txtArticleDescRight.isSelected = true
            binding.txtArticlePriceGrRight.text = "Precio Grupal:\t\tS/. ${items[posNone].groupPrice}"
            binding.txtArticlePricePrRight.text = "Precio Individual:\t\tS/. ${items[posNone].individualPrice}"
            binding.constraintLayoutRight.setOnClickListener {
                val bundle = Bundle()
                bundle.putSerializable("articleId", items[posNone].articleId)
                navController.navigate(R.id.action_homeFragment_to_articleDetailFragment, bundle)
            }


        }

    }

    inner class ArticleRowViewHolder(val binding : RowArticleHomePageBinding) :
        RecyclerView.ViewHolder(binding.root)
}