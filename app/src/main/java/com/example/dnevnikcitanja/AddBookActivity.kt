package com.example.dnevnikcitanja

import android.os.Bundle
import android.widget.RatingBar
import android.widget.Spinner
import android.widget.Toast
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

// Activity za dodavanje nove knjige u dnevnik
class AddBookActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Povezujemo activity s XML layoutom
        setContentView(R.layout.activity_add_book)

        // Postavljamo naslov na toolbaru
        toolbar.title = "Dodaj knjigu"

        // Povezivanje elemenata iz XML-a s Kotlin kodom
        val titleField = findViewById<TextInputEditText>(R.id.et_title)
        val authorField = findViewById<TextInputEditText>(R.id.et_author)
        val pagesField = findViewById<TextInputEditText>(R.id.et_pages)
        val monthSpinner = findViewById<Spinner>(R.id.sp_month)
        val yearSpinner = findViewById<Spinner>(R.id.sp_year)
        val genreSpinner = findViewById<Spinner>(R.id.sp_genre)
        val ratingBar = findViewById<RatingBar>(R.id.rb_rating)
        val noteField = findViewById<TextInputEditText>(R.id.et_note)
        val saveButton = findViewById<MaterialButton>(R.id.btn_save)

        // Default godina je 2026.
        // setSelection(6) označava sedmi item u spinneru
        yearSpinner.setSelection(6)

        // Klik na gumb za spremanje knjige
        saveButton.setOnClickListener {

            // Uzimamo tekst koji je korisnik unio
            val title = titleField.text.toString().trim()
            val author = authorField.text.toString().trim()

            // Pretvaramo broj stranica u Int
            // Ako korisnik ništa ne unese -> vrijednost je 0
            val pages = pagesField.text.toString().toIntOrNull() ?: 0

            // selectedItemPosition vraća index pa dodajemo +1 za pravi mjesec
            val month = monthSpinner.selectedItemPosition + 1

            // Godina počinje od 2020 pa dodajemo poziciju spinnera
            val year = 2020 + yearSpinner.selectedItemPosition

            // Uzimamo odabrani žanr
            val genre = genreSpinner.selectedItem.toString()

            // RatingBar vraća decimalni broj pa ga pretvaramo u Int
            val rating = ratingBar.rating.toInt()

            // Uzimamo korisnikovu bilješku
            val note = noteField.text.toString().trim()

            // Provjera jesu li uneseni naslov i autor
            if (title.isEmpty() || author.isEmpty()) {

                // Prikazuje kratku poruku korisniku
                Toast.makeText(
                    this,
                    "Unesi barem naslov i autora",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                // Spremanje knjige u firestore
                val repo = FirestoreRepository()
                repo.addBook(Book(title, author, pages, rating, note, month, genre, year))

                // Poruka da je knjiga uspješno spremljena
                Toast.makeText(
                    this,
                    "Knjiga \"$title\" je spremljena!",
                    Toast.LENGTH_SHORT
                ).show()

                // Zatvara trenutni activity i vraća se nazad
                finish()
            }
        }
    }

    override fun onResume() {
        super.onResume()

        // Označava Add ikonu u bottom navigationu
        bottomNav.menu.findItem(R.id.nav_add).isChecked = true
    }
}