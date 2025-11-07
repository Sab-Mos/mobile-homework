package com.example.foroom.pom.steps

import com.example.foroom.pom.page.ChatPage

class ChatSteps {
    private val chat = ChatPage()
    fun createChatWith(message: String) {
        chat.openCreateChat().enterMessage(message).send().navigateUp().assertChatVisibleInList(message)
    }
}
