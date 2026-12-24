package com.example.dnevnikcitanja

import android.view.View
import android.widget.EditText
import androidx.lifecycle.Lifecycle
import androidx.test.core.app.ActivityScenario
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class LogoutFlowTest {

    @get:Rule
    val activityRule = ActivityScenarioRule(LoginActivity::class.java)

    @Test
    fun fullLogoutFlow() {
        // FAZA 1: Provjeri login ekran i pokreni prijavu
        activityRule.scenario.onActivity { activity ->
            val emailField = activity.findViewById<View>(R.id.et_email)
            val passwordField = activity.findViewById<View>(R.id.et_password)
            val loginBtn = activity.findViewById<View>(R.id.btn_login)

            assertNotNull("Polje za email nije pronadeno", emailField)
            assertNotNull("Polje za lozinku nije pronadeno", passwordField)
            assertNotNull("Gumb za prijavu nije pronaden", loginBtn)
            assertEquals(View.VISIBLE, emailField.visibility)
            assertEquals(View.VISIBLE, passwordField.visibility)
            assertEquals(View.VISIBLE, loginBtn.visibility)

            (emailField as EditText).setText("test@email.com")
            (passwordField as EditText).setText("lozinka")
            loginBtn.performClick()
        }

        InstrumentationRegistry.getInstrumentation().waitForIdleSync()
        Thread.sleep(2000)

        // FAZA 2: Otvori SettingsActivity i provjeri gumb za odjavu
        val settingsScenario = ActivityScenario.launch(SettingsActivity::class.java)

        settingsScenario.onActivity { activity ->
            val logoutBtn = activity.findViewById<View>(R.id.btn_logout)
            assertNotNull("Gumb za odjavu nije pronaden", logoutBtn)
            assertEquals(View.VISIBLE, logoutBtn.visibility)

            // Klik na odjavu — pokrece Intent prema LoginActivity i zatvara sve aktivnosti
            logoutBtn.performClick()
        }
        InstrumentationRegistry.getInstrumentation().waitForIdleSync()
        Thread.sleep(1000)
        // FAZA 3: Provjeri da je SettingsActivity zatvorena (odjava izvrsena)
        assertEquals(Lifecycle.State.DESTROYED, settingsScenario.state)

        settingsScenario.close()
    }
}