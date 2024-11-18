package com.switchcasetech.domain.interactors.user

interface GetUserById {
    suspend operator fun invoke(id : Int) : User
}

class GetUserByIdImpl(private val userRepository: UserRepository): GetUserById{
    override suspend fun invoke(id : Int): User {
        return userRepository.getUserById(id)
    }
}