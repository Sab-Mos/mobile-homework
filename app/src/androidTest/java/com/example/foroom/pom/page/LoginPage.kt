package com.example.foroom.pom.pages

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.*
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.*
import com.example.foroom.pom.ids.Ids

class LoginPage {
    fun typeEmail(email: String) = apply {
        onView(withId(Ids.etEmail)).perform(replaceText(email), closeSoftKeyboard())
    }
    fun typePassword(pw: String) = apply {
        onView(withId(Ids.etPassword)).perform(replaceText(pw), closeSoftKeyboard())
    }
    fun tapLogin() = apply {
        onView(withId(Ids.btnLogin)).perform(click())
    }
    fun assertLoggedIn() = apply {
        onView(withId(Ids.menuProfile)).check(matches(isDisplayed()))
    }
}
