package com.switchcasetech.domain.interactors.user

interface GetUsersList {
    suspend operator fun invoke() : List<User>
}

class GetUsersListImpl(private val userRepository: UserRepository) : GetUsersList{
    override suspend fun invoke(): List<User> {
        return userRepository.getUsersList()
    }

}