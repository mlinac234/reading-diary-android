package com.example.dnevnikcitanja

object BookRepository {
    val books = mutableListOf(
        Book("Mali princ", "Antoine de Saint-Exupéry", 96, 5, "Predivna priča.", 3, "Klasika", 2026),
        Book("1984", "George Orwell", 328, 5, "Vrlo intenzivno.", 1, "Distopija", 2026),
        Book("Zločin i kazna", "Fjodor Dostojevski", 671, 4, "Zahtjevno ali vrijedi.", 2, "Klasika", 2025),
        Book("Harry Potter i Kamen mudraca", "J.K. Rowling", 223, 5, "Klasik.", 4, "Fantasy", 2025),
        Book("Stranac", "Albert Camus", 159, 4, "Filozofski.", 5, "Filozofija", 2026),
        Book("Mrtvi pjesnici", "N.H. Kleinbaum", 175, 4, "Inspirativno.", 1, "Drama", 2024),
        Book("Lovac u žitu", "J.D. Salinger", 277, 3, "Dobar.", 6, "Klasika", 2024),
        Book("Knjiga o smijehu i zaboravu", "Milan Kundera", 280, 5, "Genijalna.", 3, "Roman", 2025),
        Book("Dvorac", "Franz Kafka", 320, 3, "Apstraktno.", 2, "Klasika", 2024),
        Book("Mali život", "Hanya Yanagihara", 720, 5, "Razorno.", 4, "Roman", 2026)
    )
    // Lista knjiga koje korisnik želi pročitati
    val wishlist = mutableListOf<Book>()
}