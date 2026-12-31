package com.switchcasetech.domain.interactors.user

interface UserRepository {

    suspend fun getUserById(id: Int) : User
    suspend fun getUserByEmail(email : String) : User
    suspend fun getUserByName(name : String) : List<User>
    suspend fun getUsersList() : List<User>
}