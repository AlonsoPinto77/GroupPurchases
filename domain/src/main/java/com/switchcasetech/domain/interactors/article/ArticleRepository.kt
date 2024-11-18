package com.switchcasetech.domain.interactors.article

interface ArticleRepository {

    suspend fun getArticleById(id : Int) : Article
    suspend fun getArticlesListByCategory(categoryId: String) : List<Article>
    suspend fun getArticlesByName(articleName : String): List<Article>
    suspend fun getArticlesDefault() : List<Article>
}