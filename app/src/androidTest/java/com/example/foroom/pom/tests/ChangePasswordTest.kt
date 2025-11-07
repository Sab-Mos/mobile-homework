package com.example.foroom.pom.tests

import android.content.ComponentName
import android.content.Intent
import android.content.Context
import androidx.test.core.app.ActivityScenario
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.filters.LargeTest
import com.example.foroom.pom.steps.AuthSteps
import com.example.foroom.pom.steps.ProfileSteps
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@LargeTest
@RunWith(AndroidJUnit4::class)
class ChangePasswordTest {

    private val auth = AuthSteps()
    private val profile = ProfileSteps()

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
    fun login_changePassword_and_verify() {
        val email = "testuser@example.com"
        val oldPw = "OldPass123!"
        val newPw = "NewPass123!"
        val successText = "Password changed"

        auth.login(email, oldPw)
        profile.changePassword(oldPw, newPw, successText)
    }
}

