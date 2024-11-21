package com.switchcasetech.data.utils

import com.switchcasetech.domain.interactors.user.User

data class UserMock(
    val user1: User = User(
        userId = 1,
        name = "Jose Huaycochea",
        mail = "joseh@gmail.com",
        genre = "M",
        imageUrl = null,
        rate = 5
    ),
    val user2: User = User(
        userId = 2,
        name = "Sebastian Castro",
        mail = "seb.castro@gmail.com",
        genre = "M",
        imageUrl = null,
        rate = 5
    ),
    val user3: User = User(
        userId = 2,
        name = "Alonso Pinto",
        mail = "apc@gmail.com",
        genre = "M",
        imageUrl = null,
        rate = 5
    ),
    val user4: User = User(
        userId = 4,
        name = "Coren Ancco",
        mail = "coreanc@gmail.com",
        genre = "F",
        imageUrl = null,
        rate = 4
    ),
    val user5: User = User(
        userId = 5,
        name = "Alonso Calderón",
        mail = "alonsocald@gmail.com",
        genre = "M",
        imageUrl = null,
        rate = 3
    ),
    val user6: User = User(
        userId = 6,
        name = "Joseph Joestar",
        mail = "jojo@gmail.com",
        genre = "M",
        imageUrl = null,
        rate = 2
    ),
){
    fun returnUser(id : Int) : User{
        return when(id){
            1 -> user1
            2 -> user2
            3 -> user3
            4 -> user4
            5 -> user5
            6 -> user6
            else -> throw IllegalArgumentException("Item no encontrado")
        }
    }

    fun returnUserList() : List<User> {
        return arrayOf(user1, user2, user3, user4, user5, user6).toList()
    }

    fun returnUserByName(name : String) : List<User>{
        var users = mutableListOf<User>()
        var usersList = arrayOf(user1, user2, user3, user4, user5, user6).toList()
        for(user in usersList){
            if(user.name.toLowerCase().contains(name))
                users.add(user)
        }
        return users
    }

    fun returnUserByEmail(email : String): User{
        var userTmp = user2
        var usersList = arrayOf(user1, user2, user3, user4, user5, user6).toList()
        for(user in usersList){
            if(user.mail.equals(email))
                userTmp = user
            else
                throw IllegalArgumentException("User no encontrado")
        }
        return userTmp
    }
}