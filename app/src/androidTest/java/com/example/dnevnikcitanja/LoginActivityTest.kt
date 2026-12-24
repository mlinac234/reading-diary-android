package com.example.dnevnikcitanja
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.*
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.*
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
@RunWith(AndroidJUnit4::class)
class LoginActivityTest {
    @get:Rule
    val activityRule = ActivityScenarioRule(LoginActivity::class.java)
    @Test
    fun emailFieldIsDisplayed() {
        onView(withId(R.id.et_email)).check(matches(isDisplayed()))
    }
    @Test
    fun passwordFieldIsDisplayed() {
        onView(withId(R.id.et_password)).check(matches(isDisplayed()))
    }
    @Test
    fun loginButtonIsDisplayed() {
        onView(withId(R.id.btn_login)).check(matches(isDisplayed()))
    }
    @Test
    fun clickingLoginButton() {
        onView(withId(R.id.et_email)).perform(typeText("test@email.com"), closeSoftKeyboard())
        onView(withId(R.id.et_password)).perform(typeText("lozinka"), closeSoftKeyboard())
        onView(withId(R.id.btn_login)).perform(click())
    }
}