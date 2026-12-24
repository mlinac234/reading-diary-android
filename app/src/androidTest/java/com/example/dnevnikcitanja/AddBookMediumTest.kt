package com.example.dnevnikcitanja

import android.view.View
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class AddBookMediumTest {

    @get:Rule
    val activityRule = ActivityScenarioRule(AddBookActivity::class.java)

    @Test
    fun formElementsAreDisplayed() {
        activityRule.scenario.onActivity { activity ->
            val title = activity.findViewById<View>(R.id.et_title)
            val author = activity.findViewById<View>(R.id.et_author)
            val rating = activity.findViewById<View>(R.id.rb_rating)
            val saveBtn = activity.findViewById<View>(R.id.btn_save)

            assertNotNull("Polje za naslov nije pronadeno", title)
            assertNotNull("Polje za autora nije pronadeno", author)
            assertNotNull("RatingBar nije pronaden", rating)
            assertNotNull("Gumb za spremi nije pronaden", saveBtn)

            assertEquals(View.VISIBLE, title.visibility)
            assertEquals(View.VISIBLE, author.visibility)
            assertEquals(View.VISIBLE, rating.visibility)
            assertEquals(View.VISIBLE, saveBtn.visibility)
        }
    }
}