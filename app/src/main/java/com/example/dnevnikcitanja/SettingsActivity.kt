package com.example.dnevnikcitanja

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import com.google.firebase.auth.FirebaseAuth

// Activity za postavke aplikacije
class SettingsActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Povezivanje activity-ja s XML layoutom
        setContentView(R.layout.activity_settings)

        // Postavljanje naslova toolbar-a
        toolbar.title = "Postavke"

        // Podaci prijavljenog korisnika
        val auth = FirebaseAuth.getInstance()
        findViewById<TextView>(R.id.tv_user_name).text = auth.currentUser?.displayName
        findViewById<TextView>(R.id.tv_user_email).text = auth.currentUser?.email

        // Povezivanje logout gumba
        val logoutButton = findViewById<Button>(R.id.btn_logout)

        // Klik na logout gumb
        logoutButton.setOnClickListener {

            auth.signOut()
            openLogin()
        }
    }

    override fun onResume() {
        super.onResume()

        // Označava Settings ikonu u bottom navigationu
        bottomNav.menu.findItem(R.id.nav_settings).isChecked = true
    }
}