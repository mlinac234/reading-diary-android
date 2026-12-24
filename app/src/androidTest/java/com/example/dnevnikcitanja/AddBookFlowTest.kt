package com.example.dnevnikcitanja

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.*
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.*
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.hamcrest.Matchers.allOf
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class AddBookFlowTest {

    @get:Rule
    val activityRule = ActivityScenarioRule(LoginActivity::class.java)

    @Test
    fun fullAddBookFlow() {
        // Login
        onView(withId(R.id.et_email))
            .perform(typeText("test@email.com"), closeSoftKeyboard())
        onView(withId(R.id.et_password))
            .perform(typeText("lozinka"), closeSoftKeyboard())
        onView(withId(R.id.btn_login))
            .perform(click())

        // Provjeri da smo na HomeActivity
        onView(withId(R.id.rv_books))
            .check(matches(isDisplayed()))

        // Klikni na "Dodaj" samo u bottom navigaciji
        onView(allOf(withId(R.id.nav_add), isDescendantOfA(withId(R.id.bottom_nav))))
            .perform(click())

        // Provjeri da smo na AddBookActivity
        onView(withId(R.id.et_title))
            .check(matches(isDisplayed()))

        // Ispuni formu
        onView(withId(R.id.et_title))
            .perform(click(), typeText("Test knjiga"), closeSoftKeyboard())
        onView(withId(R.id.et_author))
            .perform(click(), typeText("Test autor"), closeSoftKeyboard())
        onView(withId(R.id.et_pages))
            .perform(click(), typeText("100"), closeSoftKeyboard())

        // Spremi knjigu
        onView(withId(R.id.btn_save))
            .perform(scrollTo(), click())
    }
}