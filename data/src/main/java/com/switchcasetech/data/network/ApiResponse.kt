package com.switchcasetech.data.network

import com.google.gson.annotations.SerializedName

data class ApiResponse<T>(
    @SerializedName("Data") var data: T
) {
    override fun toString(): String {
        return ""
    }
}