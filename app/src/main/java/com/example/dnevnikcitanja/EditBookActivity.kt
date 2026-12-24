package com.example.dnevnikcitanja

import android.os.Bundle
import android.widget.RatingBar
import android.widget.Spinner
import android.widget.Toast
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

// Ekran za uređivanje podataka već pročitane knjige
// Prima Book objekt kroz Intent, predpunjava formu i sprema izmjene u Firestore
class EditBookActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_book)

        toolbar.title = "Uredi knjigu"

        // Dohvaćamo knjigu iz Intenta
        val book = intent.getSerializableExtra("book") as? Book

        if (book == null) { finish(); return }

        val titleField = findViewById<TextInputEditText>(R.id.et_title)
        val authorField = findViewById<TextInputEditText>(R.id.et_author)
        val pagesField = findViewById<TextInputEditText>(R.id.et_pages)
        val monthSpinner = findViewById<Spinner>(R.id.sp_month)
        val yearSpinner = findViewById<Spinner>(R.id.sp_year)
        val genreSpinner = findViewById<Spinner>(R.id.sp_genre)
        val ratingBar = findViewById<RatingBar>(R.id.rb_rating)
        val noteField = findViewById<TextInputEditText>(R.id.et_note)
        val saveButton = findViewById<MaterialButton>(R.id.btn_save)

        // Predpunjavanje forme s postojećim podacima knjige
        titleField.setText(book.title)
        authorField.setText(book.author)
        pagesField.setText(book.pages.toString())
        monthSpinner.setSelection(book.month - 1)
        setupYearSpinner(yearSpinner, book.year)
        ratingBar.rating = book.rating.toFloat()
        noteField.setText(book.note)

        // Postavljanje žanra u spinneru
        val genres = resources.getStringArray(R.array.genres_array)
        val genreIndex = genres.indexOf(book.genre)
        if (genreIndex >= 0) genreSpinner.setSelection(genreIndex)

        // Gumb za spremanje izmjena
        saveButton.setOnClickListener {
            val title = titleField.text.toString().trim()
            val author = authorField.text.toString().trim()
            val pages = pagesField.text.toString().toIntOrNull() ?: 0
            val month = monthSpinner.selectedItemPosition + 1
            val year = yearSpinner.selectedItem as Int
            val genre = genreSpinner.selectedItem.toString()
            val rating = ratingBar.rating.toInt()
            val note = noteField.text.toString().trim()

            if (title.isEmpty() || author.isEmpty()) {
                Toast.makeText(this, "Unesi barem naslov i autora", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Spremanje ažurirane knjige u Firestore
            // copy zadržava ID i oznaku favorita
            FirestoreRepository().updateBook(book.copy(
                title = title, author = author, pages = pages, rating = rating,
                note = note, month = month, genre = genre, year = year))

            Toast.makeText(this, "Knjiga uspješno ažurirana!", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}