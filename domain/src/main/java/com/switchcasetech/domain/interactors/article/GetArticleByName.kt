package com.switchcasetech.domain.interactors.article

interface GetArticleByName {
    suspend operator fun invoke(articleName : String) : List<Article>
}

class GetArticleByNameImpl(private val articleRepository: ArticleRepository): GetArticleByName{
    override suspend fun invoke(articleName: String) : List<Article>{
        return articleRepository.getArticlesByName(articleName)
    }

}