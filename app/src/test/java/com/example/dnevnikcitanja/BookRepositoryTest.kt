package com.example.dnevnikcitanja

import org.junit.Test
import org.junit.Assert.*
class BookRepositoryTest {
    @Test
    fun bookHasCorrectTitle() {
        val book = Book("Mali princ", "Antoine de Saint-Exupéry", 96, 5, "Predivna priča.", 3, "Klasika", 2026)
        assertEquals("Mali princ", book.title)
    }
    @Test
    fun bookRatingIsInValidRange() {
        val book = Book("1984", "George Orwell", 328, 5, "Vrlo intenzivno.", 1, "Distopija", 2026)
        assertTrue(book.rating in 1..5)
    }
    @Test
    fun repositoryIsNotEmpty() {
        assertTrue(BookRepository.books.isNotEmpty())
    }
    @Test
    fun allBooksHaveValidRatings() {
        val allValid = BookRepository.books.all { it.rating in 1..5 }
        assertTrue(allValid)
    }
    @Test
    fun bookPagesArePositive() {
        val book = Book("Stranac", "Albert Camus", 159, 4, "Filozofski.", 5, "Filozofija", 2026)
        assertTrue(book.pages > 0)
    }
}