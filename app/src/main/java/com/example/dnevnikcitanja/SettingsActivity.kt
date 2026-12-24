package com.example.dnevnikcitanja

import android.content.Intent
import android.os.Bundle
import android.widget.Button

// Activity za postavke aplikacije
class SettingsActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Povezivanje activity-ja s XML layoutom
        setContentView(R.layout.activity_settings)

        // Postavljanje naslova toolbar-a
        toolbar.title = "Postavke"

        // Povezivanje logout gumba
        val logoutButton = findViewById<Button>(R.id.btn_logout)

        // Klik na logout gumb
        logoutButton.setOnClickListener {

            // Kreira intent za povratak na LoginActivity
            val intent = Intent(this, LoginActivity::class.java)

            // Briše ostale aktivnosti iz memorije
            // kako se korisnik ne bi mogao vratiti natrag
            intent.flags =
                Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK

            // Pokretanje LoginActivity-ja
            startActivity(intent)

            // Zatvara sve otvorene aktivnosti
            finishAffinity()
        }
    }

    override fun onResume() {
        super.onResume()

        // Označava Settings ikonu u bottom navigationu
        bottomNav.menu.findItem(R.id.nav_settings).isChecked = true
    }
}