package com.firebaseapp.charlieandroidblog.classicapp.data

import retrofit2.http.Body
import retrofit2.http.POST

interface LoginApiService{
    @POST("login")
    suspend fun login(
        @Body request: LoginRequest
    ): LoginResult
}

data class LoginRequest(
    val usr:String,
    val pss:String
)
