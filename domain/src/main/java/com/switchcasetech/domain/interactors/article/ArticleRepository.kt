package com.switchcasetech.domain.interactors.article

interface ArticleRepository {

    suspend fun getArticle(articleRequest: ArticleRequest) : Article
    suspend fun getArticlesList(categoryId: String) : List<Article>
}