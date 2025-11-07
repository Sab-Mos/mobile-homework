package com.example.foroom.pom.page;

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.*
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.*
import com.example.foroom.pom.ids.Ids
import org.hamcrest.Matchers.allOf

class ChatPage {
    fun openCreateChat() = apply { onView(withId(Ids.fabCreateChat)).perform(click()) }
    fun enterMessage(text: String) = apply { onView(withId(Ids.etMessage)).perform(replaceText(text), closeSoftKeyboard()) }
    fun send() = apply { onView(withId(Ids.btnSend)).perform(click()) }
    fun navigateUp() = apply { onView(withContentDescription("Navigate up")).perform(click()) }

    fun assertChatVisibleInList(text: String) = apply {
        onView(allOf(withId(Ids.rvChats), isDisplayed()))
            .check(matches(hasDescendant(withText(text))))
    }
}

