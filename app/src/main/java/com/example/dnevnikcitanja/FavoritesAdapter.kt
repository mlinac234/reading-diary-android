package com.example.dnevnikcitanja

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.button.MaterialButton

// Adapter za prikaz omiljenih knjiga
// onRemove se poziva kad korisnik ukloni knjigu iz favorita
    // Adapter prima listu favorita, callback za uklanjanje i callback za klik na knjigu
    class FavoritesAdapter(
        private val books: MutableList<Book>,
        private val onRemove: (Book) -> Unit,
        private val onItemClick: (Book) -> Unit
    ) : RecyclerView.Adapter<FavoritesAdapter.FavoritesViewHolder>() {

    class FavoritesViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val title: TextView = view.findViewById(R.id.tv_wishlist_title)
        val author: TextView = view.findViewById(R.id.tv_wishlist_author)
        val genre: TextView = view.findViewById(R.id.tv_wishlist_genre)
        val btnRemove: MaterialButton = view.findViewById(R.id.btn_mark_as_read)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FavoritesViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_wishlist, parent, false)
        return FavoritesViewHolder(view)
    }

    override fun onBindViewHolder(holder: FavoritesViewHolder, position: Int) {
        val book = books[position]
        holder.title.text = book.title
        holder.author.text = book.author
        holder.genre.text = book.genre

        // Klik na gumb uklanja knjigu iz favorita
        holder.btnRemove.setOnClickListener {
            onRemove(book)
        }
        // Klik na karticu otvara detalje knjige
        holder.itemView.setOnClickListener {
            onItemClick(book)
        }
    }

    override fun getItemCount(): Int = books.size
}