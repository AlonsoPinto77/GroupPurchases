package com.switchcasetech.domain.interactors.article

interface GetArticle {
    suspend operator fun invoke(articleRequest: ArticleRequest) : Article
}

class GetArticleImpl(private val articleRepository: ArticleRepository) : GetArticle{
    override suspend fun invoke(articleRequest: ArticleRequest): Article {
        return articleRepository.getArticle(articleRequest)
    }
}