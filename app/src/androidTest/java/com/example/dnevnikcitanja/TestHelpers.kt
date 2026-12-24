package com.example.dnevnikcitanja

import android.view.View
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.action.ViewActions.closeSoftKeyboard
import androidx.test.espresso.action.ViewActions.replaceText
import androidx.test.espresso.action.ViewActions.scrollTo
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDescendantOfA
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withId
import com.google.android.gms.tasks.Task
import com.google.android.gms.tasks.Tasks
import com.google.firebase.auth.FirebaseAuth
import org.hamcrest.Matcher
import org.hamcrest.Matchers.allOf
import java.util.UUID
import java.util.concurrent.TimeUnit

const val PASSWORD = "test-lozinka"

fun newEmail() = "test-${UUID.randomUUID()}@example.com"

fun <T> await(task: Task<T>): T = Tasks.await(task, 20, TimeUnit.SECONDS)

// Otvara račun izravno, za testove kojima registracija nije tema
fun createUser(email: String = newEmail()): String {
    await(FirebaseAuth.getInstance().createUserWithEmailAndPassword(email, PASSWORD))
    return email
}

// Espresso ne zna čekati Firebase, pa ponavljamo provjeru dok ne prođe
fun eventually(check: () -> Unit) {
    val end = System.currentTimeMillis() + 20_000
    while (true) {
        try {
            return check()
        } catch (error: Throwable) {
            if (System.currentTimeMillis() > end) throw error
            Thread.sleep(200)
        }
    }
}

fun waitFor(view: Matcher<View>) = eventually { onView(view).check(matches(isDisplayed())) }

fun fill(id: Int, text: String) {
    onView(withId(id)).perform(scrollTo(), replaceText(text), closeSoftKeyboard())
}

fun press(id: Int) {
    onView(withId(id)).perform(scrollTo(), click())
}

fun openTab(id: Int) {
    onView(allOf(withId(id), isDescendantOfA(withId(R.id.bottom_nav)))).perform(click())
}
