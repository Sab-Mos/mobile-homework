package com.example.foroom.pom.pages

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.*
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.*
import com.example.foroom.pom.ids.Ids
import androidx.test.espresso.matcher.ViewMatchers.hasDescendant

class ChatThreadPage {
    fun assertChatTitle(name: String) = apply {
        onView(withId(Ids.tvChatTitle)).check(matches(withText(name)))
    }
    fun typeMessage(text: String) = apply {
        onView(withId(Ids.etChatMessage)).perform(replaceText(text), closeSoftKeyboard())
    }
    fun send() = apply { onView(withId(Ids.btnChatSend)).perform(click()) }
    fun assertMessageVisible(text: String) = apply {
        onView(withId(Ids.rvChatThread)).check(matches(hasDescendant(withText(text))))
    }
}
