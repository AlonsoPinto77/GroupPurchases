package com.switchcasetech.data.repositories.article

import com.google.gson.annotations.SerializedName
import com.switchcasetech.data.network.DomainMapper
import com.switchcasetech.domain.interactors.article.Article

data class ArticleEntity(
    @SerializedName("articleId")
    val articleId: Int,
    @SerializedName("categoryId")
    val categoryId: String,
    @SerializedName("shortDesc")
    val shortDesc: String,
    @SerializedName("longDesc")
    val longDesc: String,
    @SerializedName("groupPrice")
    val groupPrice: Double,
    @SerializedName("individualPrice")
    val individualPrice: Double,
    @SerializedName("mainImageUrl")
    val mainImageUrl: String?,
    @SerializedName("imagesUrl")
    val imagesUrl: List<String>?,
) : DomainMapper<Article> {
    override fun mapToDomainModel(): Article {
        return Article(articleId, categoryId, shortDesc, longDesc,
        groupPrice, individualPrice, mainImageUrl, imagesUrl)
    }
}