package com.switchcasetech.domain.interactors.user

interface GetUser {
    suspend operator fun invoke(userDataRequest: UserDataRequest) : User
}

class GetUserImpl(private val userRepository: UserRepository): GetUser{
    override suspend fun invoke(userDataRequest: UserDataRequest): User {
        return userRepository.getUser(userDataRequest)
    }
}