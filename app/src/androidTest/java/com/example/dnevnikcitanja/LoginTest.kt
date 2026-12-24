package com.example.dnevnikcitanja

import androidx.test.core.app.ActivityScenario
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.assertion.ViewAssertions.doesNotExist
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.google.firebase.auth.FirebaseAuth
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class LoginTest {

    private val auth = FirebaseAuth.getInstance()
    private lateinit var scenario: ActivityScenario<*>

    @Before
    fun signOut() = auth.signOut()

    @After
    fun close() = scenario.close()

    private fun login(email: String, password: String = PASSWORD) {
        fill(R.id.et_email, email)
        fill(R.id.et_password, password)
        press(R.id.btn_login)
    }

    private fun register(name: String, email: String, password: String = PASSWORD) {
        press(R.id.btn_register)
        fill(R.id.et_name, name)
        fill(R.id.et_reg_email, email)
        fill(R.id.et_reg_password, password)
        press(R.id.btn_confirm_register)
    }

    @Test
    fun emptyFieldsAreRefused() {
        scenario = ActivityScenario.launch(LoginActivity::class.java)
        press(R.id.btn_login)
        waitFor(withText("Unesi email i lozinku."))
    }

    @Test
    fun wrongPasswordIsRefused() {
        val email = createUser()
        auth.signOut()
        scenario = ActivityScenario.launch(LoginActivity::class.java)
        login(email, "pogresna-lozinka")
        waitFor(withText("Pogrešan email ili lozinka."))
    }

    @Test
    fun unknownUserGetsTheSameMessage() {
        scenario = ActivityScenario.launch(LoginActivity::class.java)
        login(newEmail())
        waitFor(withText("Pogrešan email ili lozinka."))
    }

    @Test
    fun shortPasswordIsRefused() {
        scenario = ActivityScenario.launch(LoginActivity::class.java)
        register("Ana", newEmail(), "123")
        waitFor(withText("Lozinka mora imati barem 6 znakova."))
    }

    @Test
    fun existingEmailIsRefused() {
        val email = createUser()
        auth.signOut()
        scenario = ActivityScenario.launch(LoginActivity::class.java)
        register("Ana", email)
        waitFor(withText("Račun s ovim emailom već postoji."))
    }

    @Test
    fun signedInUserSkipsLogin() {
        createUser()
        scenario = ActivityScenario.launch(LoginActivity::class.java)
        waitFor(withId(R.id.rv_books))
    }

    @Test
    fun screenWithoutLoginOpensLogin() {
        scenario = ActivityScenario.launch(HomeActivity::class.java)
        waitFor(withId(R.id.btn_login))
    }

    // Cijeli tijek: dva korisnika na istom uređaju, svaki vidi samo svoje knjige
    @Test
    fun usersSeeOnlyTheirOwnBooks() {
        val ana = newEmail()
        scenario = ActivityScenario.launch(LoginActivity::class.java)
        register("Ana Anić", ana)
        waitFor(withId(R.id.rv_books))

        openTab(R.id.nav_add)
        fill(R.id.et_title, "Anina knjiga")
        fill(R.id.et_author, "Autor")
        press(R.id.btn_save)
        waitFor(withText("Anina knjiga"))

        openTab(R.id.nav_settings)
        waitFor(withText("Ana Anić"))
        waitFor(withText(ana))
        press(R.id.btn_logout)
        waitFor(withId(R.id.btn_login))

        register("Iva Ivić", newEmail())
        waitFor(withId(R.id.rv_books))
        openTab(R.id.nav_add)
        fill(R.id.et_title, "Ivina knjiga")
        fill(R.id.et_author, "Autor")
        press(R.id.btn_save)
        waitFor(withText("Ivina knjiga"))
        onView(withText("Anina knjiga")).check(doesNotExist())

        openTab(R.id.nav_settings)
        waitFor(withId(R.id.btn_logout))
        press(R.id.btn_logout)
        waitFor(withId(R.id.btn_login))
        login(ana)
        waitFor(withText("Anina knjiga"))
        onView(withText("Ivina knjiga")).check(doesNotExist())
    }
}
