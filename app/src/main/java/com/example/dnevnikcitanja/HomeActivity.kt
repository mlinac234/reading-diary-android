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

    private val books = mutableListOf<Book>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        toolbar.title = "Početna"

        recyclerView = findViewById(R.id.rv_books)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Adapter prima listu knjiga i otvara detalje na klik
        recyclerView.adapter = BookAdapter(books) { book ->
            val intent = Intent(this, BookDetailActivity::class.java)
            intent.putExtra("bookId", book.id)
            startActivity(intent)
        }

        // Slušamo promjene u Firestore kolekciji u stvarnom vremenu
        repo.getBooks(this) { result ->
            books.clear()
            books.addAll(result)
            recyclerView.adapter?.notifyDataSetChanged()
        }
    }

    override fun onResume() {
        super.onResume()
        bottomNav.menu.findItem(R.id.nav_home).isChecked = true
    }
}