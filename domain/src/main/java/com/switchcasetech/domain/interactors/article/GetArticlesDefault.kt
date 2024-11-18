package com.switchcasetech.domain.interactors.article

interface GetArticlesDefault {
    suspend operator fun invoke(): List<Article>
}

class GetArticlesDefaultImpl(private val articleRepository: ArticleRepository) : GetArticlesDefault{
    override suspend fun invoke(): List<Article> {
        return articleRepository.getArticlesDefault()
    }

}
