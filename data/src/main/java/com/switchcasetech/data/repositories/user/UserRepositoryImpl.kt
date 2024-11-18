package com.switchcasetech.data.repositories.user

import com.switchcasetech.data.network.Api
import com.switchcasetech.data.utils.UserMock
import com.switchcasetech.domain.interactors.user.User
import com.switchcasetech.domain.interactors.user.UserRepository

class UserRepositoryImpl(private val api: Api): UserRepository {
    override suspend fun getUserById(id : Int): User {
        try{
            return api.getUser(id).data
        } catch (e: Exception){
            val usm = UserMock()
            return usm.returnUser(id)
        }
    }

    override suspend fun getUserByEmail(email: String): User {
        try{
            return api.getUserByEmail(email).data
        } catch (e : Exception){
            val usm = UserMock()
            return usm.returnUserByEmail(email)
        }
    }

    override suspend fun getUserByName(name: String): List<User> {
        try {
            return api.getUserByName(name).data
        } catch (e : Exception){
            val usm = UserMock()
            return usm.returnUserByName(name)
        }
    }

    override suspend fun getUsersList(): List<User> {
        try{
            return api.getUsers().data
        } catch (e : Exception){
            val usm = UserMock()
            return usm.returnUserList()
        }
    }

}