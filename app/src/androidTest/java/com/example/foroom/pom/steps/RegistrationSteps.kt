package com.example.foroom.pom.steps


import com.example.foroom.pom.page.LoginPage
import com.example.foroom.pom.page.RegistrationPage

class RegistrationSteps(
    private val login: LoginPage = LoginPage(),
    private val reg: RegistrationPage = RegistrationPage()
) {
    fun register(name: String, email: String, pass: String) = apply {
        login.tapRegisterLink()
        reg.typeName(name).typeEmail(email).typePassword(pass).submit().assertRegistered()
    }
}