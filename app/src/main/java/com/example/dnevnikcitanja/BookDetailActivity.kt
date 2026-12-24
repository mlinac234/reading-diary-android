package com.example.dnevnikcitanja

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import android.content.Intent

// Ekran koji prikazuje sve detalje odabrane knjige
// Otvara se klikom na knjigu u HomeActivity
class BookDetailActivity : BaseActivity() {

    // Prati je li knjiga trenutno u favoritima
    private var isFavorite = false
    private var favoriteId = ""
    private val repo = FirestoreRepository()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_book_detail)

        // Dohvaćamo Book objekt i njegov Firestore ID ( kroz intent)
        val book = intent.getSerializableExtra("book") as? Book
        val bookId = intent.getStringExtra("bookId") ?: ""

        // Ako knjiga nije pronađena, zatvaramo ekran
        if (book == null) {
            finish()
            return
        }

        // Postavljamo naslov na zajednički toolbar iz BaseActivity
        toolbar.title = book.title

// Mijenjamo hamburger ikonu u strelicu za povratak
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
// Preuzimamo klik na navigacijsku ikonu i vraćamo se na prethodni ekran
        toolbar.setNavigationOnClickListener { finish() }

        // Gumb za uređivanje otvara EditBookActivity s predispunjenim podacima
        findViewById<MaterialButton>(R.id.btn_edit_book).setOnClickListener {
            val intent = Intent(this, EditBookActivity::class.java)
            intent.putExtra("book", book)
            intent.putExtra("bookId", bookId)
            startActivity(intent)
        }


        val btnFavorite = findViewById<MaterialButton>(R.id.btn_favorite)

// Provjeravamo je li knjiga već u favoritima
        repo.getFavorites { favorites ->
            val match = favorites.find { it.second.title == book.title && it.second.author == book.author }
            if (match != null) {
                isFavorite = true
                favoriteId = match.first
                btnFavorite.text = "Ukloni iz favorita ♥"
            }
        }

// Toggle favorita na klik
        btnFavorite.setOnClickListener {
            if (isFavorite) {
                // Uklanjamo iz favorita
                repo.deleteFromFavorites(favoriteId)
                isFavorite = false
                btnFavorite.text = "Dodaj u favorite ♡"
            } else {
                // Dodajemo u favorite
                repo.addToFavorites(book)
                isFavorite = true
                btnFavorite.text = "Ukloni iz favorita ♥"
            }
        }
        // Popunjavanje tekstualnih polja podacima knjige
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

        // Prikaz bilješke ili placeholder teksta ako bilješka ne postoji
        val noteText = if (book.note.isNotBlank()) book.note else "Nema bilješke."
        findViewById<TextView>(R.id.tv_detail_note).text = noteText

        // Gumb za brisanje — otvara dijalog za potvrdu
        findViewById<MaterialButton>(R.id.btn_delete_book).setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Obriši knjigu")
                .setMessage("Sigurno želiš obrisati \"${book.title}\"?")
                .setPositiveButton("Obriši") { _, _ ->
                    // Brišemo knjigu iz Firestore baze prema ID-u dokumenta
                    FirestoreRepository().deleteBook(bookId)
                    finish()
                }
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