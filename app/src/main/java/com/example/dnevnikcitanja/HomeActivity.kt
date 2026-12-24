package com.example.dnevnikcitanja

import android.content.Intent
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

// Glavna početna aktivnost aplikacije
// Prikazuje listu svih pročitanih knjiga dohvaćenih iz Firestorea
class HomeActivity : BaseActivity() {

    private lateinit var recyclerView: RecyclerView

    // Repozitorij za komunikaciju s Firestore bazom
    private val repo = FirestoreRepository()

    // Lista knjiga i njihovih Firestore ID-eva
    private val books = mutableListOf<Book>()
    private val bookIds = mutableListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        toolbar.title = "Početna"

        recyclerView = findViewById(R.id.rv_books)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Adapter prima listu knjiga i otvara detalje na klik
        recyclerView.adapter = BookAdapter(books) { book ->
            val intent = Intent(this, BookDetailActivity::class.java)
            // Šaljemo Book objekt i njegov Firestore ID kroz Intent
            intent.putExtra("book", book)
            intent.putExtra("bookId", bookIds[books.indexOf(book)])
            startActivity(intent)
        }

        // Slušamo promjene u Firestore kolekciji u stvarnom vremenu
        repo.getBooks { result ->
            books.clear()
            bookIds.clear()
            result.forEach { (id, book) ->
                bookIds.add(id)
                books.add(book)
            }
            recyclerView.adapter?.notifyDataSetChanged()
        }
    }

    override fun onResume() {
        super.onResume()
        bottomNav.menu.findItem(R.id.nav_home).isChecked = true
    }
}