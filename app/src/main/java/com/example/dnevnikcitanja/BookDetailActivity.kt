package com.example.dnevnikcitanja

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import com.google.android.material.button.MaterialButton

// Ekran koji prikazuje sve detalje odabrane knjige
// Otvara se klikom na knjigu na početnoj ili u favoritima
class BookDetailActivity : BaseActivity() {

    private val repo = FirestoreRepository()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_book_detail)

        // Mijenjamo hamburger ikonu u strelicu za povratak
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener { finish() }

        val bookId = intent.getStringExtra("bookId")
        if (bookId.isNullOrEmpty()) {
            finish()
            return
        }

        // Slušamo promjene, pa se nakon uređivanja odmah vide novi podaci
        repo.getBook(this, bookId) { book ->
            // Obrisana knjiga zatvara ekran
            if (book == null) finish() else showBook(book)
        }
    }

    private fun showBook(book: Book) {
        toolbar.title = book.title

        findViewById<TextView>(R.id.tv_detail_title).text = book.title
        findViewById<TextView>(R.id.tv_detail_author).text = book.author
        findViewById<TextView>(R.id.tv_detail_pages).text = "Stranice: ${book.pages}"
        findViewById<TextView>(R.id.tv_detail_genre).text = "Žanr: ${book.genre}"

        // Prikaz ocjene zvjezdicama
        val stars = "★".repeat(book.rating) + "☆".repeat(5 - book.rating)
        findViewById<TextView>(R.id.tv_detail_rating).text = stars

        // Prikaz datuma čitanja (mjesec + godina)
        val monthNames = arrayOf("","siječanj","veljača","ožujak","travanj","svibanj",
            "lipanj","srpanj","kolovoz","rujan","listopad","studeni","prosinac")
        val monthStr = if (book.month in 1..12) monthNames[book.month] else ""
        val dateStr = if (book.year > 0) "$monthStr ${book.year}" else monthStr
        findViewById<TextView>(R.id.tv_detail_date).text = "Pročitano: $dateStr"

        // Prikaz bilješke ili zamjenskog teksta ako bilješka ne postoji
        findViewById<TextView>(R.id.tv_detail_note).text = book.note.ifBlank { "Nema bilješke." }

        // Gumb dodaje knjigu u favorite ili je uklanja iz njih
        val btnFavorite = findViewById<MaterialButton>(R.id.btn_favorite)
        btnFavorite.text = if (book.favorite) "Ukloni iz favorita ♥" else "Dodaj u favorite ♡"
        btnFavorite.setOnClickListener { repo.setFavorite(book.id, !book.favorite) }

        // Gumb za uređivanje otvara EditBookActivity s predispunjenim podacima
        findViewById<MaterialButton>(R.id.btn_edit_book).setOnClickListener {
            val intent = Intent(this, EditBookActivity::class.java)
            intent.putExtra("book", book)
            startActivity(intent)
        }

        // Gumb za brisanje otvara dijalog za potvrdu
        findViewById<MaterialButton>(R.id.btn_delete_book).setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Obriši knjigu")
                .setMessage("Sigurno želiš obrisati \"${book.title}\"?")
                // Nakon brisanja slušatelj dobije null i zatvori ekran
                .setPositiveButton("Obriši") { _, _ -> repo.deleteBook(book.id) }
                .setNegativeButton("Odustani", null)
                .show()
        }
    }

    // Omogućuje povratak na prethodni ekran klikom na strelicu u toolbaru
    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
