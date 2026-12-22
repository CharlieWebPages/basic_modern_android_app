package com.firebaseapp.charlieandroidblog.classicapp.domain

import com.firebaseapp.charlieandroidblog.classicapp.data.LoginResult

interface ILoginRepository {

    suspend fun login(usr: String, pass: String): LoginResult

}