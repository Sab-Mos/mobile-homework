package com.example.foroom.pom.tests

import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.filters.LargeTest
import com.example.foroom.pom.steps.ChatSteps
import com.example.foroom.pom.steps.ChatStepsNew
import org.junit.Test
import org.junit.runner.RunWith

@LargeTest
@RunWith(AndroidJUnit4::class)
class TwoUserTest : BaseUiTest() {

    private val chat = ChatStepsNew()

    @Test
    fun friends_chat_user1_greet_user2_validate_and_reply() {
        val groupName = "Friends"
        val greet = "Hello everyone!"
        val reply = "Hey! Good to see you!"

        chat.openChat(groupName)
        chat.sendAndAssert(greet)
        chat.sendAndAssert(reply)
    }
}
