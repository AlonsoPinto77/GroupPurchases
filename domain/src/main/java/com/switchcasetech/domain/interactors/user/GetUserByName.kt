package com.switchcasetech.domain.interactors.user

interface GetUserByName {
    suspend operator fun invoke(name : String) : List<User>
}

class GetUserByNameImpl(private val userRepository: UserRepository) : GetUserByName{
    override suspend fun invoke(name: String): List<User> {
        return userRepository.getUserByName(name)
    }

}