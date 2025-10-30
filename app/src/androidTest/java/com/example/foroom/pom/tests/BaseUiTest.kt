package com.example.foroom.pom.tests

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import androidx.test.core.app.ActivityScenario
import androidx.test.core.app.ApplicationProvider
import org.junit.Before

abstract class BaseUiTest {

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
}
