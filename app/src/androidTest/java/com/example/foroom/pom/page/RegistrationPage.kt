package com.example.foroom.pom.page
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.*
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.*
import org.hamcrest.CoreMatchers.anyOf
import org.hamcrest.CoreMatchers.containsString

class RegistrationPage {

    fun typeName(name: String) = apply {
        onView(anyOf(
            withHint("Name"),
            withContentDescription("name"),
            withText(containsString("Name"))
        )).perform(replaceText(name), closeSoftKeyboard())
    }

    fun typeEmail(email: String) = apply {
        onView(anyOf(
            withHint("Email"),
            withContentDescription("email"),
            withText(containsString("Email"))
        )).perform(replaceText(email), closeSoftKeyboard())
    }

    fun typePassword(pass: String) = apply {
        onView(anyOf(
            withHint("Password"),
            withContentDescription("password"),
            withText(containsString("Password"))
        )).perform(replaceText(pass), closeSoftKeyboard())
    }

    fun submit() = apply {
        onView(anyOf(
            withText("Register"),
            withContentDescription("register"),
            withText("Sign up"),
            withContentDescription("sign up")
        )).perform(click())
    }

    fun assertRegistered() = apply {
        onView(anyOf(
            withText(containsString("Registered")),
            withText(containsString("Success")),
            withText(containsString("Welcome"))
        )).check(matches(isDisplayed()))
    }
}

