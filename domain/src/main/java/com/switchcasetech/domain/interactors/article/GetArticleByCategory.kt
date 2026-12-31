package com.switchcasetech.domain.interactors.article

interface GetArticleByCategory {
    suspend operator fun invoke(categoryId : String) : List<Article>
}

class GetArticleByCategoryImpl(private val articleRepository: ArticleRepository) : GetArticleByCategory{
    override suspend fun invoke(categoryId: String): List<Article> {
        return articleRepository.getArticlesListByCategory(categoryId)
    }
}
