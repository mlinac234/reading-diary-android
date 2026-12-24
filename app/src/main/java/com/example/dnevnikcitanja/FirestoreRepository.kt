package com.example.dnevnikcitanja

import com.google.firebase.firestore.FirebaseFirestore

// Klasa koja upravlja svim operacijama s Firestore bazom podataka
class FirestoreRepository {

    private val db = FirebaseFirestore.getInstance()

    // Kolekcija pročitanih knjiga u Firestoreu
    private val booksCollection = db.collection("books")

    // Kolekcija knjiga s liste želja u Firestoreu
    private val wishlistCollection = db.collection("wishlist")

    // Dodavanje knjige u kolekciju pročitanih
    fun addBook(book: Book) {
        booksCollection.add(book)
    }

    // Brisanje knjige iz kolekcije pročitanih prema ID-u dokumenta
    fun deleteBook(id: String) {
        booksCollection.document(id).delete()
    }

    // Dohvaćanje svih pročitanih knjiga u stvarnom vremenu
    fun getBooks(onResult: (List<Pair<String, Book>>) -> Unit) {
        booksCollection.addSnapshotListener { snapshot, _ ->
            val books = snapshot?.documents?.mapNotNull { doc ->
                val book = doc.toObject(Book::class.java)
                if (book != null) Pair(doc.id, book) else null
            } ?: emptyList()
            onResult(books)
        }
    }



    // Kolekcija omiljenih knjiga u Firestoreu
    private val favoritesCollection = db.collection("favorites")

    // Dodavanje knjige u favorite
    fun addToFavorites(book: Book) {
        favoritesCollection.add(book)
    }

    // Brisanje knjige iz favorita prema ID-u dokumenta
    fun deleteFromFavorites(id: String) {
        favoritesCollection.document(id).delete()
    }

    // Dohvaćanje svih omiljenih knjiga u stvarnom vremenu
    fun getFavorites(onResult: (List<Pair<String, Book>>) -> Unit) {
        favoritesCollection.addSnapshotListener { snapshot, _ ->
            val books = snapshot?.documents?.mapNotNull { doc ->
                val book = doc.toObject(Book::class.java)
                if (book != null) Pair(doc.id, book) else null
            } ?: emptyList()
            onResult(books)
        }
    }

    // Ažuriranje postojeće knjige u Firestoreu prema ID-u dokumenta
    fun updateBook(id: String, book: Book) {
        booksCollection.document(id).set(book)
    }
}