package com.switchcasetech.data.repositories.categories

import com.google.gson.annotations.SerializedName
import com.switchcasetech.data.network.DomainMapper
import com.switchcasetech.domain.interactors.categories.Category

data class CategoriesEntity(
    @SerializedName("categoryId")
    val categoryId : String,
    @SerializedName("categoryImageUrl")
    val categoryImageUrl: String?,
    @SerializedName("imageRaw")
    val imageRaw : String?
) : DomainMapper<Category> {
    override fun mapToDomainModel(): Category {
        return Category(categoryId, categoryImageUrl, imageRaw)
    }
}