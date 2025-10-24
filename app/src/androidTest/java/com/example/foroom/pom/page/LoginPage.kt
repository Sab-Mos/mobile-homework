package com.example.foroom.pom.page

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.*
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.*
import org.hamcrest.CoreMatchers.anyOf
import org.hamcrest.CoreMatchers.containsString

class LoginPage {

    fun typeUsername(username: String) = apply {
        onView(anyOf(
            withHint("Username"),
            withContentDescription("username"),
            withText(containsString("Username"))
        )).perform(replaceText(username), closeSoftKeyboard())
    }

    fun typePassword(password: String) = apply {
        onView(anyOf(
            withHint("Password"),
            withContentDescription("password"),
            withText(containsString("Password"))
        )).perform(replaceText(password), closeSoftKeyboard())
    }

    fun tapLogin() = apply {
        onView(anyOf(
            withText("Login"),
            withContentDescription("login")
        )).perform(click())
    }

    fun tapRegisterLink() = apply {
        onView(anyOf(
            withText("Register"),
            withContentDescription("register")
        )).perform(click())
    }

    fun assertInvalidNameVisible() = apply {
        onView(anyOf(
            withText(containsString("Invalid username")),
            withText(containsString("Invalid name")),
            withText(containsString("username is required")),
            withText(containsString("name is required"))
        )).check(matches(isDisplayed()))
    }

    fun assertInvalidPasswordVisible() = apply {
        onView(anyOf(
            withText(containsString("Invalid password")),
            withText(containsString("password is required"))
        )).check(matches(isDisplayed()))
    }
}

