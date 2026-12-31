package com.switchcasetech.domain.interactors.categories

interface GetCategories{
    suspend operator fun invoke() : List<Category>
}

class GetCategoriesImpl(private val categoryRepository: CategoryRepository) : GetCategories{
    override suspend fun invoke(): List<Category> {
        return categoryRepository.getCategories()
    }
}