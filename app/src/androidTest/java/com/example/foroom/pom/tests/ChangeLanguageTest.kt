package com.example.foroom.pom.tests

import android.content.ComponentName
import android.content.Context
import android.content.Intent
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
class ChangeLanguageTest {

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
    fun login_changeLanguage_GE_to_EN_and_back() {
        val email = "testuser@example.com"
        val pw = "NewPass123!"
        val geLabel = "ქართული"
        val enLabel = "English"
        val titleEN = "Profile"
        val titleGE = "პროფილი"

        auth.login(email, pw)
        profile.changeLanguageAndVerify(enLabel, titleEN)
        profile.changeLanguageAndVerify(geLabel, titleGE)
    }
}
