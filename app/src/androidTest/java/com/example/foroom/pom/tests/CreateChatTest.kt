package com.example.foroom.pom.tests

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import androidx.test.core.app.ActivityScenario
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.filters.LargeTest
import com.example.foroom.pom.steps.AuthSteps
import com.example.foroom.pom.steps.ChatSteps
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@LargeTest
@RunWith(AndroidJUnit4::class)
class CreateChatTest {

    private val auth = AuthSteps()
    private val chat = ChatSteps()

    @Before
    fun launchApp() {
        val ctx: Context = ApplicationProvider.getApplicationContext()
        val intent = Intent(Intent.ACTION_MAIN).apply {
            component = ComponentName(
                "com.example.foroom",
                "com.example.foroom.presentation.ui.activity.ForoomActivity"
            )
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        ActivityScenario.launch<android.app.Activity>(intent)
    }

    @Test
    fun login_createChat_withFullName_and_findInList() {
        val email = "testuser@example.com"
        val pw = "NewPass123!"
        val myFullName = "Nikoloz Mosidze"

        auth.login(email, pw)
        chat.createChatWith(myFullName)
    }
}
