package com.example.foroom.pom.tests

import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.filters.LargeTest
import com.example.foroom.pom.steps.ChatSteps
import com.example.foroom.pom.steps.ChatStepsNew
import org.junit.Test
import org.junit.runner.RunWith

@LargeTest
@RunWith(AndroidJUnit4::class)
class AskModulePreferenceTest : BaseUiTest() {

    private val chat = ChatStepsNew()

    @Test
    fun open_existing_chat_ask_module_and_assert() {
        val chatName = "Natia Samkharadze" // same chat used previously
        val msg = "Which module do you like the most in the Automation Academy?"

        chat.openChat(chatName)
        chat.sendAndAssert(msg)
    }
}
