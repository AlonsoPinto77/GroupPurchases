package com.switchcasetech.domain.interactors.user

interface GetUserByEmail {
    suspend operator fun invoke(email : String) : User
}

class GetUserByEmailImpl(private val userRepository: UserRepository) : GetUserByEmail{
    override suspend fun invoke(email: String): User {
        return userRepository.getUserByEmail(email)
    }

}