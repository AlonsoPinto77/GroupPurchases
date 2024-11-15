package com.switchcasetech.domain.interactors.categories

interface CategoryRepository {
    suspend fun getCategories() : List<Category>
}