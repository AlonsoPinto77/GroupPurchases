package com.switchcasetech.domain.interactors.user

data class User (
    val userId: Int,
    val name: String,
    val mail: String,
    val genre: String?,
    val imageUrl: String?,
    val rate: Int = 0
) {
}