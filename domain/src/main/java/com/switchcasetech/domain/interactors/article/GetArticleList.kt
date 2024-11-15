package com.switchcasetech.domain.interactors.article

interface GetArticleList {
    suspend operator fun invoke(categoryId : String) : List<Article>
}

class GetArticleListImpl(private val articleRepository: ArticleRepository) : GetArticleList{
    override suspend fun invoke(categoryId: String): List<Article> {
        return articleRepository.getArticlesList(categoryId)
    }
}
