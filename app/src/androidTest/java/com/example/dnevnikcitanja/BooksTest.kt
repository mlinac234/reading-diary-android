package com.example.dnevnikcitanja

import android.content.Intent
import androidx.test.core.app.ActivityScenario
import androidx.test.core.app.ApplicationProvider
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.matcher.ViewMatchers.withText
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.CollectionReference
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.Source
import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import java.util.concurrent.ExecutionException

@RunWith(AndroidJUnit4::class)
class BooksTest {

    private val auth = FirebaseAuth.getInstance()
    private val db = FirebaseFirestore.getInstance()
    private lateinit var books: CollectionReference
    private lateinit var id: String

    @Before
    fun createUserWithBook() {
        createUser()
        books = db.collection("users").document(auth.currentUser!!.uid).collection("books")
        id = await(books.add(
            Book("Stranac", "Albert Camus", 159, 4, "", 5, "Filozofija", 2024))).id
    }

    private fun savedBook() =
        await(books.document(id).get(Source.SERVER)).toObject(Book::class.java)!!

    private fun assertDenied(action: () -> Unit) {
        val error = assertThrows(ExecutionException::class.java) { action() }
        assertEquals(FirebaseFirestoreException.Code.PERMISSION_DENIED,
            (error.cause as FirebaseFirestoreException).code)
    }

    // Pravila baze štite podatke i od nekoga tko zaobiđe aplikaciju
    @Test
    fun rulesRefuseOtherUsers() {
        createUser()        // sada je prijavljen netko drugi
        assertDenied { await(books.get(Source.SERVER)) }
        assertDenied { await(books.document(id).delete()) }
        assertDenied { await(books.add(Book("Tuđa knjiga", "Autor"))) }
    }

    @Test
    fun rulesRefuseSignedOutUsersAndOldCollections() {
        assertDenied { await(db.collection("books").get(Source.SERVER)) }
        auth.signOut()
        assertDenied { await(books.get(Source.SERVER)) }
    }

    // Knjiga otvorena iz favorita prije se spremala kao nova knjiga
    @Test
    fun editingAFavoriteChangesTheSameBook() {
        await(books.document(id).update("favorite", true))
        ActivityScenario.launch(FavoritesActivity::class.java).use {
            waitFor(withText("Stranac"))
            onView(withText("Stranac")).perform(click())
            waitFor(withText("Pročitano: svibanj 2024"))
            press(R.id.btn_edit_book)
            fill(R.id.et_title, "Stranac, novo izdanje")
            press(R.id.btn_save)
            eventually { assertEquals("Stranac, novo izdanje", savedBook().title) }
        }
        assertTrue(savedBook().favorite)
        assertEquals(2024, savedBook().year)
        assertEquals(1, await(books.get(Source.SERVER)).size())
    }

    @Test
    fun deletingABookClosesItsScreen() {
        val intent = Intent(ApplicationProvider.getApplicationContext(),
            BookDetailActivity::class.java).putExtra("bookId", id)
        ActivityScenario.launch<BookDetailActivity>(intent).use {
            waitFor(withText("Pročitano: svibanj 2024"))
            press(R.id.btn_delete_book)
            waitFor(withText("Obriši"))
            onView(withText("Obriši")).perform(click())
            eventually { assertTrue(await(books.get(Source.SERVER)).isEmpty) }
        }
    }
}
