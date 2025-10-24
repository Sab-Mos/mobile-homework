package com.example.foroom.pom.steps


import com.example.foroom.pom.page.LoginPage

class AuthSteps(private val login: LoginPage = LoginPage()) {
    fun loginExpectInvalidName(username: String, password: String) = apply {
        login.typeUsername(username).typePassword(password).tapLogin().assertInvalidNameVisible()
    }
    fun loginExpectInvalidPassword(username: String, password: String) = apply {
        login.typeUsername(username).typePassword(password).tapLogin().assertInvalidPasswordVisible()
    }
}

