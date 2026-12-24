package com.example.dnevnikcitanja

import com.google.firebase.firestore.DocumentId
import java.io.Serializable

data class Book(
    val title: String = "",
    val author: String = "",
    val pages: Int = 0,
    val rating: Int = 0,
    val note: String = "",
    val month: Int = 0,
    val genre: String = "",
    val year: Int = 0,
    val favorite: Boolean = false,
    // Firestore ovdje sam upisuje ID dokumenta, a pri spremanju ga preskače
    @DocumentId val id: String = ""
) : Serializable
