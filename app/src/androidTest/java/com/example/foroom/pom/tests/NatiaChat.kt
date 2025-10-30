package com.example.foroom.pom.tests

import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.filters.LargeTest
import com.example.foroom.pom.steps.ChatSteps
import com.example.foroom.pom.steps.ChatStepsNew
import org.junit.Test
import org.junit.runner.RunWith

@LargeTest
@RunWith(AndroidJUnit4::class)
class NatiaChat : BaseUiTest() {

    private val chat = ChatStepsNew()

    @Test
    fun openNatia_sendDrink_and_assert() {
        val chatName = "Natia Samkharadze"
        val msg = "let's go for a drink"

        chat.openChat(chatName)
        chat.sendAndAssert(msg)
    }
}
