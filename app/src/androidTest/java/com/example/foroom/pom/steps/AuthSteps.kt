package com.example.foroom.pom.steps

import com.example.foroom.pom.pages.LoginPage

class AuthSteps {
    private val login = LoginPage()
    fun login(email: String, password: String) {
        login.typeEmail(email).typePassword(password).tapLogin().assertLoggedIn()
    }
}
