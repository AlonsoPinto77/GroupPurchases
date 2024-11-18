package com.switchcasetech.grouppurchases.ui.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.switchcasetech.domain.interactors.categories.Category
import com.switchcasetech.grouppurchases.databinding.RowWizardCategoriesBinding
import com.switchcasetech.grouppurchases.utils.SharedUtils

class CategoryAdapter(private val items: ArrayList<Category>, private val context: Context):
    RecyclerView.Adapter<CategoryAdapter.CategoryRowViewHolder>(){
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryRowViewHolder {
        val binding = RowWizardCategoriesBinding.inflate(LayoutInflater.from(parent.context),
            parent, false)
        return CategoryRowViewHolder(binding)
    }

    override fun getItemCount(): Int {
        return if(items.size%2==0)
            (items.size/2)
        else
            ((items.size+1)/2)
    }

    override fun onBindViewHolder(holder: CategoryRowViewHolder, position: Int) {
        with(holder){
            var posPair = position+position
            var posNone = (position+(position+1))
            binding.cardViewItemLeft.setOnClickListener{
                binding.rbtnItemLeft.isChecked = !binding.rbtnItemLeft.isChecked
            }
            binding.cardViewItemRight.setOnClickListener{
                binding.rbtnItemRight.isChecked = !binding.rbtnItemRight.isChecked
            }
            binding.txtCategoryLeft.text =items[posPair].categoryId
            if(items[posPair].categoryImageUrl.isNullOrEmpty() && !items[posPair].imageRaw.isNullOrEmpty()){
                binding.imgCategoryIconLeft.setImageBitmap(SharedUtils(null, context).decodeBase64toImage(items[posPair].imageRaw!!))
            } else{
                Glide.with(holder.itemView.context)
                    .load(items[posPair].categoryImageUrl)
                    .into(binding.imgCategoryIconLeft)
            }
            binding.txtCategoryRight.text = items[posNone].categoryId
            if(items[posNone].categoryImageUrl.isNullOrEmpty() && !items[posNone].imageRaw.isNullOrEmpty()){
                binding.imgCategoryIconRight.setImageBitmap(SharedUtils(null, context).decodeBase64toImage(items[posNone].imageRaw!!
                ))
            } else{
                Glide.with(holder.itemView.context)
                    .load(items[posNone].categoryImageUrl)
                    .into(binding.imgCategoryIconRight)
            }
        }
    }

    inner class CategoryRowViewHolder(val binding: RowWizardCategoriesBinding) :
        RecyclerView.ViewHolder(binding.root)
}
