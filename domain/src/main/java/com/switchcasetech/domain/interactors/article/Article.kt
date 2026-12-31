package com.switchcasetech.domain.interactors.article

data class Article(
    val articleId: Int,
    val categoryId: String,
    val shortDesc: String,
    val longDesc: String,
    val groupPrice: Double,
    val individualPrice: Double,
    val mainImageUrl: String?,
    val imagesUrl: List<String>?,
) {
}