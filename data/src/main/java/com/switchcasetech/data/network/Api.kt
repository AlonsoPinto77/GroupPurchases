package com.switchcasetech.data.network

import com.switchcasetech.data.repositories.article.ArticleEntity
import com.switchcasetech.data.repositories.categories.CategoriesEntity
import com.switchcasetech.data.repositories.user.UserEntity
import com.switchcasetech.domain.interactors.article.Article
import com.switchcasetech.domain.interactors.categories.Category
import com.switchcasetech.domain.interactors.user.User
import com.switchcasetech.domain.interactors.user.UserDataRequest
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface Api {
    @GET("getuser/{id}")
    suspend fun getUser(@Path("id") userId : Int) : ApiResponse<User>

    @GET("getuserbyemail/{mail}")
    suspend fun getUserByEmail(@Path("mail") email : String) : ApiResponse<User>

    @GET("getuserbyname/{name}")
    suspend fun getUserByName(@Path("name") name : String) : ApiResponse<List<User>>

    @GET("getusers")
    suspend fun getUsers() : ApiResponse<List<User>>

    @GET("getarticlebyid/{articleid}")
    suspend fun getArticleById(@Path("articleid") articleId: Int) : ApiResponse<ArticleEntity>

    @GET("getarticlesbycategory/{categoryid}")
    suspend fun getArticlesByCategory(@Path("categoryid") categoryId: String) : ApiResponse<List<Article>>

    @GET("getarticlesbyname/{name}")
    suspend fun getArticlesByName(@Path("name") name : String) :ApiResponse<List<Article>>

    @GET("getarticlesdefault")
    suspend fun getArticlesByDefault() : ApiResponse<List<Article>>

    @GET("categories")
    suspend fun getCategories() : ApiResponse<List<CategoriesEntity>>

    @GET("categorybyid/{category}")
    suspend fun getCategory(@Path("category") categort : String): ApiResponse<Category>
}