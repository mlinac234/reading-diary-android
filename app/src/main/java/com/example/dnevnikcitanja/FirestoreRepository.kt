package com.example.dnevnikcitanja

import androidx.lifecycle.DefaultLifecycleObserver
import androidx.lifecycle.LifecycleOwner
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ListenerRegistration

// Klasa koja upravlja svim operacijama s Firestore bazom podataka.
// Svaki korisnik ima svoje knjige: users/{uid}/books/{id}.
// Da nitko ne može do tuđih knjiga, osiguravaju pravila u firestore.rules.
class FirestoreRepository {

    // Bez prijave putanja vodi do dokumenta kojem pravila ne daju pristup.
    // BaseActivity u tom slučaju ionako odmah otvara prijavu.
    private val uid = FirebaseAuth.getInstance().currentUser?.uid ?: "signed-out"

    private val books = FirebaseFirestore.getInstance()
        .collection("users").document(uid).collection("books")

    fun addBook(book: Book) {
        books.add(book)
    }

    fun updateBook(book: Book) {
        books.document(book.id).set(book)
    }

    fun setFavorite(id: String, favorite: Boolean) {
        books.document(id).update("favorite", favorite)
    }

    fun deleteBook(id: String) {
        books.document(id).delete()
    }

    // Sve knjige u stvarnom vremenu, dok je ekran (owner) otvoren
    fun getBooks(owner: LifecycleOwner, onResult: (List<Book>) -> Unit) {
        books.addSnapshotListener { snapshot, _ ->
            if (snapshot != null) onResult(snapshot.toObjects(Book::class.java))
        }.removeWith(owner)
    }

    // Jedna knjiga u stvarnom vremenu, null ako je obrisana
    fun getBook(owner: LifecycleOwner, id: String, onResult: (Book?) -> Unit) {
        books.document(id).addSnapshotListener { snapshot, _ ->
            if (snapshot != null) onResult(snapshot.toObject(Book::class.java))
        }.removeWith(owner)
    }

    // Kad se ekran uništi, prestajemo slušati promjene
    private fun ListenerRegistration.removeWith(owner: LifecycleOwner) {
        owner.lifecycle.addObserver(object : DefaultLifecycleObserver {
            override fun onDestroy(owner: LifecycleOwner) = remove()
        })
    }
}
