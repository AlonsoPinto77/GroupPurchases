package com.switchcasetech.domain.interactors.categories

interface GetCategory{
    suspend operator fun invoke(category : String) : Category
}

class GetCategoryImpl(private val categoryRepository: CategoryRepository) : GetCategory{
    override suspend fun invoke(category: String): Category {
        return categoryRepository.getCategoryById(category)
    }

}