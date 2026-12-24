package com.example.dnevnikcitanja

import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView
import androidx.core.content.ContextCompat

// Activity za prikaz statistike pročitanih knjiga
class StatsActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Povezivanje activity-ja s XML layoutom
        setContentView(R.layout.activity_stats)

        // Postavljanje naslova toolbar-a
        toolbar.title = "Statistika"

        // Dohvaćanje knjiga iz Firestorea u stvarnom vremenu
        val repo = FirestoreRepository()
        repo.getBooks { result ->
            val books = result.map { it.second }

            // Prikaz ukupnog broja knjiga
            findViewById<TextView>(R.id.tv_total_books).text =
                books.size.toString()

            // Računanje prosječnog broja stranica
            val avgPages = if (books.isEmpty()) 0
            else books.sumOf { it.pages } / books.size

            findViewById<TextView>(R.id.tv_avg_pages).text =
                avgPages.toString()

            val monthCounts = IntArray(12)
            books.forEach {
                if (it.month in 1..12)
                    monthCounts[it.month - 1]++
            }

            renderBarChart(findViewById(R.id.chart_container), monthCounts)
            renderYearBreakdown(findViewById(R.id.years_container), books)
            renderTopGenres(findViewById(R.id.genres_container), books)
        }

    }

    // Funkcija za crtanje stupčastog grafikona
    private fun renderBarChart(
        container: LinearLayout,
        monthCounts: IntArray
    ) {

        // Briše stare elemente iz containera
        container.removeAllViews()

        // Najveća vrijednost u grafu
        val maxCount = (monthCounts.maxOrNull() ?: 1)
            .coerceAtLeast(1)

        // Maksimalna visina stupca u dp
        val maxBarHeightDp = 100

        // Pretvaranje dp u piksele
        val density = resources.displayMetrics.density

        // Kratice mjeseci
        val months = arrayOf(
            "S", "V", "O", "T", "S", "L",
            "S", "K", "R", "L", "S", "P"
        )

        // Petlja prolazi kroz svih 12 mjeseci
        for (i in 0..11) {

            // Jedan stupac u grafikonu
            val column = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL

                // Elementi su centrirani
                gravity = Gravity.CENTER_HORIZONTAL or Gravity.BOTTOM

                // Svaki stupac zauzima jednaki prostor
                layoutParams = LinearLayout.LayoutParams(
                    0,
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    1f
                )
            }

            // Broj knjiga iznad stupca
            val countLabel = TextView(this).apply {

                // Ako je vrijednost 0 ne prikazuje ništa
                text = if (monthCounts[i] > 0)
                    monthCounts[i].toString()
                else
                    ""

                textSize = 11f
                gravity = Gravity.CENTER

                setTextColor(
                    ContextCompat.getColor(
                        this@StatsActivity,
                        R.color.text_dark
                    )
                )
            }

            // Izračun visine stupca
            val barHeightPx =
                (
                        monthCounts[i].toFloat() /
                                maxCount *
                                maxBarHeightDp *
                                density
                        ).toInt()

            // Sam stupac grafikona
            val bar = View(this).apply {

                layoutParams = LinearLayout.LayoutParams(
                    (20 * density).toInt(),
                    barHeightPx
                ).apply {

                    topMargin = (4 * density).toInt()
                    bottomMargin = (4 * density).toInt()
                }

                // Boja stupca
                setBackgroundColor(
                    ContextCompat.getColor(
                        this@StatsActivity,
                        R.color.sage_dark
                    )
                )
            }

            // Naziv mjeseca ispod stupca
            val monthLabel = TextView(this).apply {
                text = months[i]
                textSize = 11f
                gravity = Gravity.CENTER

                setTextColor(
                    ContextCompat.getColor(
                        this@StatsActivity,
                        R.color.text_dark
                    )
                )
            }

            // Dodavanje elemenata u stupac
            column.addView(countLabel)
            column.addView(bar)
            column.addView(monthLabel)

            // Dodavanje stupca u container
            container.addView(column)
        }
    }

    // Funkcija prikazuje broj pročitanih knjiga po godinama
    private fun renderYearBreakdown(
        container: LinearLayout,
        books: List<Book>
    ) {

        container.removeAllViews()

        // Grupiranje knjiga po godinama
        val byYear = books

            // Uzimamo samo knjige koje imaju godinu
            .filter { it.year > 0 }

            // Grupiranje po godini
            .groupBy { it.year }

            // Brojanje knjiga u svakoj grupi
            .mapValues { it.value.size }

            // Pretvaranje u listu
            .toList()

            // Sortiranje od najveće godine prema manjoj
            .sortedByDescending { it.first }

        // Prolazak kroz svaku godinu
        byYear.forEach { (year, count) ->

            // Red za prikaz godine i broja knjiga
            val row = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
                setPadding(0, 12, 0, 12)
            }

            // TextView za godinu
            val yearTv = TextView(this).apply {

                text = year.toString()
                textSize = 18f

                // Podebljani tekst
                setTypeface(
                    null,
                    android.graphics.Typeface.BOLD
                )

                setTextColor(
                    ContextCompat.getColor(
                        this@StatsActivity,
                        R.color.sage_dark
                    )
                )

                // Zauzima sav slobodan prostor lijevo
                layoutParams = LinearLayout.LayoutParams(
                    0,
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    1f
                )
            }

            // TextView za broj knjiga
            val countTv = TextView(this).apply {

                text = "$count knjiga"
                textSize = 16f

                setTextColor(
                    ContextCompat.getColor(
                        this@StatsActivity,
                        R.color.text_dark
                    )
                )
            }

            // Dodavanje elemenata u red
            row.addView(yearTv)
            row.addView(countTv)

            // Dodavanje reda u container
            container.addView(row)
        }
    }

    // Funkcija prikazuje top 3 najčešća žanra
    private fun renderTopGenres(
        container: LinearLayout,
        books: List<Book>
    ) {

        container.removeAllViews()

        // Grupiranje knjiga po žanru
        val topGenres = books

            // Uzimamo samo knjige koje imaju žanr
            .filter { it.genre.isNotEmpty() }

            // Grupiranje po žanru
            .groupBy { it.genre }

            // Brojanje knjiga po žanru
            .mapValues { it.value.size }

            .toList()

            // Sortiranje od najvećeg prema najmanjem
            .sortedByDescending { it.second }

            // Uzimamo samo prva 3
            .take(3)

        // Medalje za top 3 mjesta
        val medals = arrayOf("🥇", "🥈", "🥉")

        // Prolazak kroz top žanrove
        topGenres.forEachIndexed { index, (genre, count) ->

            // TextView za prikaz žanra
            val tv = TextView(this).apply {

                text = "${medals[index]}   $genre   ($count)"

                textSize = 18f

                setTextColor(
                    ContextCompat.getColor(
                        this@StatsActivity,
                        R.color.text_dark
                    )
                )

                setPadding(0, 12, 0, 12)
            }

            // Dodavanje TextView-a u container
            container.addView(tv)
        }
    }
}