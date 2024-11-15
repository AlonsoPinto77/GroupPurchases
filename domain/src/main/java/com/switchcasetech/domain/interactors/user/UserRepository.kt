package com.switchcasetech.domain.interactors.user

interface UserRepository {

    suspend fun getUser(userDataRequest: UserDataRequest) : User
}