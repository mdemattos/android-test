package com.testapp.myapplicationerer

import androidx.lifecycle.ViewModel

class LoginViewModel : ViewModel() {

    fun login(username: String, password: String): Boolean {
        return validateCredentials(username,password)
    }

    fun validateCredentials(username: String, password: String): Boolean {
        return username.isNotEmpty() && password.isNotEmpty() // simple validation
    }

}