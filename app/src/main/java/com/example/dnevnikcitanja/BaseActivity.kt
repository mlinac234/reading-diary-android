package com.example.dnevnikcitanja

import android.content.Intent
import android.widget.FrameLayout
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.drawerlayout.widget.DrawerLayout
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.navigation.NavigationView

// BaseActivity služi kao zajednička baza za ostale aktivnosti.
// Ovdje se nalazi toolbar, drawer menu i bottom navigation.
open class BaseActivity : AppCompatActivity() {

    // lateinit koristimo jer će se vrijednosti postaviti kasnije preko findViewById
    lateinit var drawerLayout: DrawerLayout
    lateinit var toolbar: MaterialToolbar
    lateinit var navigationView: NavigationView
    lateinit var bottomNav: BottomNavigationView

    override fun setContentView(layoutResID: Int) {

        // Učitavanje glavnog layouta koji sadrži drawer i navigation
        val fullView = layoutInflater.inflate(R.layout.activity_base_drawer, null)

        // FrameLayout služi kao mjesto gdje ubacujemo sadržaj svake aktivnosti
        val contentFrame = fullView.findViewById<FrameLayout>(R.id.content_frame)

        // Učitava layout trenutne aktivnosti unutar content frame-a
        layoutInflater.inflate(layoutResID, contentFrame, true)

        super.setContentView(fullView)

        // Povezivanje elemenata iz XML-a
        drawerLayout = findViewById(R.id.drawer_layout)
        toolbar = findViewById(R.id.toolbar)
        navigationView = findViewById(R.id.nav_view)
        bottomNav = findViewById(R.id.bottom_nav)

        // Toolbar postavljamo kao glavni ActionBar
        setSupportActionBar(toolbar)

        // Pozivanje funkcija za navigaciju
        setupDrawer()
        setupBottomNav()
    }

    // Funkcija za postavljanje side drawer menija
    private fun setupDrawer() {

        // ActionBarDrawerToggle povezuje toolbar i drawer
        val toggle = ActionBarDrawerToggle(
            this,
            drawerLayout,
            toolbar,
            R.string.open,
            R.string.close
        )

        // Dodavanje listenera za drawer
        drawerLayout.addDrawerListener(toggle)

        // Sinkronizira stanje hamburger ikone
        toggle.syncState()

        // Mijenjamo boju hamburger ikone
        toggle.drawerArrowDrawable.color =
            ContextCompat.getColor(this, R.color.cream_background)

        // Listener za klik na item u drawer meniju
        navigationView.setNavigationItemSelectedListener { item ->

            when (item.itemId) {

                // Otvaranje aktivnosti ovisno o odabiru korisnika
                R.id.nav_home -> openIfNotCurrent(HomeActivity::class.java)

                R.id.nav_add -> openIfNotCurrent(AddBookActivity::class.java)

                R.id.nav_stats -> openIfNotCurrent(StatsActivity::class.java)

                R.id.nav_settings -> openIfNotCurrent(SettingsActivity::class.java)

                R.id.nav_favorites -> openIfNotCurrent(FavoritesActivity::class.java)

                R.id.nav_challenge -> openIfNotCurrent(ChallengeActivity::class.java)
            }

            // Zatvara drawer nakon klika
            drawerLayout.closeDrawers()

            true
        }
    }

    // Funkcija za bottom navigation
    private fun setupBottomNav() {

        // Listener za klik na donji navigation menu
        bottomNav.setOnItemSelectedListener { item ->

            when (item.itemId) {

                // Otvaranje odgovarajuće aktivnosti
                R.id.nav_home -> openIfNotCurrent(HomeActivity::class.java)

                R.id.nav_add -> openIfNotCurrent(AddBookActivity::class.java)

                R.id.nav_settings -> openIfNotCurrent(SettingsActivity::class.java)
            }

            true
        }
    }

    // Funkcija provjerava jesmo li već na toj aktivnosti
    // Ako nismo, otvara novu aktivnost
    private fun openIfNotCurrent(target: Class<*>) {

        if (this::class.java != target) {

            val intent = Intent(this, target)

            // Ako je activity već otvoren vraća ga naprijed umjesto stvaranja novog
            intent.addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT)

            startActivity(intent)
        }
    }
}