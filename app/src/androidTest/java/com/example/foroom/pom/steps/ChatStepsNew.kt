package com.example.foroom.pom.steps

import com.example.foroom.pom.pages.ChatListPage
import com.example.foroom.pom.pages.ChatThreadPage

class ChatStepsNew {
    private val list = ChatListPage()
    private val thread = ChatThreadPage()

    fun openChat(name: String) {
        list.openChatByName(name)
        thread.assertChatTitle(name)
    }

    fun sendAndAssert(text: String) {
        thread.typeMessage(text).send().assertMessageVisible(text)
    }
}
