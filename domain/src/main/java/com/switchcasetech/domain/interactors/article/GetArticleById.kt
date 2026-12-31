package com.switchcasetech.domain.interactors.article

interface GetArticleById {
    suspend operator fun invoke(id : Int) : Article
}

class GetArticleByIdImpl(private val articleRepository: ArticleRepository) : GetArticleById{
    override suspend fun invoke(id : Int): Article {
        return articleRepository.getArticleById(id)
    }
}