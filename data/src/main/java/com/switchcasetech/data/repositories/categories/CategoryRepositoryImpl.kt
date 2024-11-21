package com.switchcasetech.data.repositories.categories

import com.switchcasetech.data.network.Api
import com.switchcasetech.data.utils.CategoryMock
import com.switchcasetech.domain.interactors.categories.Category
import com.switchcasetech.domain.interactors.categories.CategoryRepository

class CategoryRepositoryImpl(private val api: Api): CategoryRepository {
    override suspend fun getCategories(): List<Category> {
        try{
            val categoryList = mutableListOf<Category>()
            var catgories = api.getCategories().data
            for(category in catgories){
                categoryList+=category.mapToDomainModel()
            }
            return categoryList
        } catch (e: Exception){
            val cm = CategoryMock()
            return cm.getCategories()
        }
    }

    override suspend fun getCategoryById(category: String): Category {
        return try{
            val categoryItem = api.getCategory(category).data
            return categoryItem
        } catch (e : Exception){
            val cm = CategoryMock()
            return cm.getGategoryById(category)
        }
    }
}