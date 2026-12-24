package com.example.dnevnikcitanja

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

// Adapter služi za prikaz liste knjiga u RecyclerView-u
class BookAdapter(
    private val books: MutableList<Book>,
    private val onItemClick: (Book) -> Unit
) :
    RecyclerView.Adapter<BookAdapter.BookViewHolder>() {

    // ViewHolder drži reference na elemente jednog itema
    class BookViewHolder(view: View) : RecyclerView.ViewHolder(view) {

        // Povezivanje TextView elemenata iz item_book.xml
        val title: TextView = view.findViewById(R.id.tv_book_title)
        val author: TextView = view.findViewById(R.id.tv_book_author)
        val pages: TextView = view.findViewById(R.id.tv_book_pages)
        val genre: TextView = view.findViewById(R.id.tv_book_genre)
        val rating: TextView = view.findViewById(R.id.tv_book_rating)
        val month: TextView = view.findViewById(R.id.tv_book_month)
    }

    // Poziva se kada RecyclerView treba napraviti novi item
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BookViewHolder {

        // Učitavanje XML layouta za jedan item knjige
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_book, parent, false)

        return BookViewHolder(view)
    }

    // Povezuje podatke knjige s elementima na ekranu
    override fun onBindViewHolder(holder: BookViewHolder, position: Int) {

        // Dohvaćamo knjigu s trenutne pozicije
        val book = books[position]

        // Postavljanje podataka u TextView elemente
        holder.title.text = book.title
        holder.author.text = book.author

        // Dodajemo tekst "stranica" uz broj stranica
        holder.pages.text = "${book.pages} stranica"

        holder.genre.text = book.genre

        // Prikaz ocjene pomoću zvjezdica
        // npr. ★★★☆☆
        val stars = "★".repeat(book.rating) + "☆".repeat(5 - book.rating)

        holder.rating.text = stars

        // Ako postoji godina, prikazuje mjesec i godinu
        // Inače samo mjesec
        holder.month.text = if (book.year > 0)
            "${monthName(book.month)} ${book.year}"
        else
            monthName(book.month)

        holder.itemView.setOnClickListener {
            onItemClick(book)
        }
    }

    // Funkcija pretvara broj mjeseca u naziv mjeseca
    private fun monthName(m: Int): String {

        val names = arrayOf(
            "",
            "siječanj",
            "veljača",
            "ožujak",
            "travanj",
            "svibanj",
            "lipanj",
            "srpanj",
            "kolovoz",
            "rujan",
            "listopad",
            "studeni",
            "prosinac"
        )

        // Provjera je li broj mjeseca između 1 i 12
        return if (m in 1..12) names[m] else ""
    }

    // Vraća ukupan broj knjiga u listi
    override fun getItemCount(): Int = books.size
}