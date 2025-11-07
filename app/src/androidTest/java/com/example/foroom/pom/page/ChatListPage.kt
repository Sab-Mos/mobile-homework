package com.example.foroom.pom.pages

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.contrib.RecyclerViewActions
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.matcher.ViewMatchers.*
import com.example.foroom.pom.ids.Ids
import org.hamcrest.Matchers.hasDescendant
import androidx.recyclerview.widget.RecyclerView

class ChatListPage {
    fun openChatByName(name: String) = apply {
        onView(withId(Ids.rvChatList)).perform(
            RecyclerViewActions.scrollTo<RecyclerView.ViewHolder>(hasDescendant(withText(name)))
        )
        onView(withText(name)).perform(click())
    }
}
