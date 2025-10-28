package com.example.foroom.pom.pages

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.*
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.*
import com.example.foroom.pom.ids.Ids

class ProfilePage {
    fun openFromMenu() = apply { onView(withId(Ids.menuProfile)).perform(click()) }
    fun openChangePassword() = apply { onView(withId(Ids.btnChangePassword)).perform(click()) }

    fun changePassword(oldPw: String, newPw: String) = apply {
        onView(withId(Ids.etOldPassword)).perform(replaceText(oldPw), closeSoftKeyboard())
        onView(withId(Ids.etNewPassword)).perform(replaceText(newPw), closeSoftKeyboard())
        onView(withId(Ids.etNewPasswordRepeat)).perform(replaceText(newPw), closeSoftKeyboard())
        onView(withId(Ids.btnConfirmChangePw)).perform(click())
    }

    fun assertPasswordChangedByText(successText: String) = apply {
        onView(withText(successText)).check(matches(isDisplayed()))
    }

    fun openLanguage() = apply { onView(withId(Ids.btnLanguage)).perform(click()) }
    fun selectLanguageByText(label: String) = apply { onView(withText(label)).perform(click()) }
    fun assertProfileTitle(expected: String) = apply {
        onView(withId(Ids.tvProfileTitle)).check(matches(withText(expected)))
    }
}
