package com.firebaseapp.charlieandroidblog.classicapp.domain.usecases

class ValidationUseCase {

    fun validate(usr:String, psw:String): Boolean{
        return (usr.isNotBlank()  && psw.isNotBlank())
    }
}