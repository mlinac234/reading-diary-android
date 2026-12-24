package com.example.dnevnikcitanja

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import android.content.Intent

// Ekran koji prikazuje listu omiljenih knjiga
// Knjige se označavaju kao omiljene u BookDetailActivity
class FavoritesActivity : BaseActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var tvEmpty: TextView

    private val repo = FirestoreRepository()
    private val books = mutableListOf<Book>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_wishlist)

        toolbar.title = "Favoriti"

        recyclerView = findViewById(R.id.rv_wishlist)
        tvEmpty = findViewById(R.id.tv_empty_wishlist)

        recyclerView.layoutManager = LinearLayoutManager(this)

        recyclerView.adapter = FavoritesAdapter(
            books,
            onRemove = { book ->
                // Knjiga ostaje u dnevniku, samo više nije omiljena
                repo.setFavorite(book.id, false)
            },
            onItemClick = { book ->
                // Otvaramo detalje knjige
                val intent = Intent(this, BookDetailActivity::class.java)
                intent.putExtra("bookId", book.id)
                startActivity(intent)
            }
        )

        // Slušamo promjene u stvarnom vremenu i prikazujemo samo omiljene knjige
        repo.getBooks(this) { result ->
            books.clear()
            books.addAll(result.filter { it.favorite })
            recyclerView.adapter?.notifyDataSetChanged()
            tvEmpty.visibility = if (books.isEmpty()) View.VISIBLE else View.GONE
        }
    }

    override fun onResume() {
        super.onResume()
    }
}