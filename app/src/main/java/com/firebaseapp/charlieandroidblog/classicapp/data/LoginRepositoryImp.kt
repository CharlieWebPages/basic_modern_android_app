package com.firebaseapp.charlieandroidblog.classicapp.data

import com.firebaseapp.charlieandroidblog.classicapp.domain.ILoginRepository
import javax.inject.Inject

class LoginRepositoryImp @Inject constructor(private val api: LoginApiService) : ILoginRepository {
    override suspend fun login(
        usr: String,
        pass: String
    ): LoginResult {
         return api.login(LoginRequest(usr,pass))
    }

}

