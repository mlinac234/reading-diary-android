
package com.example.dnevnikcitanja
import java.io.Serializable
data class Book(
    val title: String = "",
    val author: String = "",
    val pages: Int = 0,
    val rating: Int = 0,
    val note: String = "",
    val month: Int = 0,
    val genre: String = "",
    val year: Int = 0
) : Serializable