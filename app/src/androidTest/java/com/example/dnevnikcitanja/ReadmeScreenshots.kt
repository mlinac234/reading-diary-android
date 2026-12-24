package com.example.dnevnikcitanja

import android.app.Activity
import android.content.Intent
import android.os.ParcelFileDescriptor
import androidx.test.core.app.ActivityScenario
import androidx.test.core.app.ApplicationProvider
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.UserProfileChangeRequest
import com.google.firebase.firestore.FirebaseFirestore
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class ReadmeScreenshots {
    private fun shot(name: String) {
        Thread.sleep(2500)
        val fd = InstrumentationRegistry.getInstrumentation().uiAutomation
            .executeShellCommand("screencap -p /data/local/tmp/$name.png")
        ParcelFileDescriptor.AutoCloseInputStream(fd).use { it.readBytes() }
    }

    private fun <A : Activity> screen(type: Class<A>, name: String, id: String? = null, ready: () -> Unit) {
        val intent = Intent(ApplicationProvider.getApplicationContext(), type).putExtra("bookId", id)
        ActivityScenario.launch<A>(intent).use { ready(); shot(name) }
    }

    @Test
    fun take() {
        val auth = FirebaseAuth.getInstance()
        auth.signOut()
        screen(LoginActivity::class.java, "login") { waitFor(withId(R.id.btn_login)) }

        createUser("ana@example.com")
        await(auth.currentUser!!.updateProfile(
            UserProfileChangeRequest.Builder().setDisplayName("Ana Anić").build()))
        val books = FirebaseFirestore.getInstance().collection("users")
            .document(auth.currentUser!!.uid).collection("books")
        val ids = BookRepository.books.mapIndexed { i, b ->
            await(books.add(b.copy(favorite = i in setOf(1, 7)))).id
        }
        screen(HomeActivity::class.java, "books") { waitFor(withText("1984")) }
        screen(BookDetailActivity::class.java, "book", ids[1]) { waitFor(withText("George Orwell")) }
        screen(StatsActivity::class.java, "statistics") { waitFor(withId(R.id.chart_container)) }
        screen(ChallengeActivity::class.java, "challenge") {
            waitFor(withId(R.id.et_goal))
            fill(R.id.et_goal, "6")
            press(R.id.btn_save_goal)
            waitFor(withText("4 / 6"))
            Thread.sleep(3000)
        }
    }
}
