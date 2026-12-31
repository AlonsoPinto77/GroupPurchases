package com.switchcasetech.data.repositories.article

import com.switchcasetech.data.network.Api
import com.switchcasetech.data.utils.ArticlesMock
import com.switchcasetech.domain.interactors.article.Article
import com.switchcasetech.domain.interactors.article.ArticleRepository
import com.switchcasetech.domain.interactors.article.ArticleRequest

class ArticleRepositoryImpl(private val api: Api): ArticleRepository {
    override suspend fun getArticleById(id: Int): Article {
        return try {
            api.getArticleById(id).data.mapToDomainModel()
        } catch (e : Exception) {
            val am = ArticlesMock()
            return am.returnArticleById(id)
        }
    }

    override suspend fun getArticlesListByCategory(categoryId: String): List<Article> {
        return try {
            api.getArticlesByCategory(categoryId).data
        } catch (e : Exception){
            val am = ArticlesMock()
            return am.returnArticlesByCategory(categoryId)
        }
    }

    override suspend fun getArticlesByName(articleName: String): List<Article> {
        return try{
            api.getArticlesByName(articleName).data
        } catch (e : Exception){
            val am = ArticlesMock()
            return am.returnArticlesByName(articleName)
        }
    }

    override suspend fun getArticlesDefault(): List<Article> {
        return try {
            api.getArticlesByDefault().data
        } catch (e : Exception) {
            val am = ArticlesMock()
            return am.returnArticlesMix()
        }
    }
}