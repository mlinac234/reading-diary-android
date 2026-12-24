package com.example.dnevnikcitanja

import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

import com.google.android.material.button.MaterialButton

// Activity za prijavu korisnika u aplikaciju
class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Povezivanje activity-ja s XML layoutom
        setContentView(R.layout.activity_login)


        // Povezivanje input polja i gumba
        val emailField = findViewById<EditText>(R.id.et_email)
        val passwordField = findViewById<EditText>(R.id.et_password)
        val loginButton = findViewById<MaterialButton>(R.id.btn_login)
        // Povezivanje gumba za registraciju
        val registerButton = findViewById<MaterialButton>(R.id.btn_register)

        // Klik otvara ekran za registraciju
        registerButton.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }

        // Klik na login gumb
        loginButton.setOnClickListener {

            // Dohvaćamo uneseni email i lozinku
            val email = emailField.text.toString()
            val password = passwordField.text.toString()

            // Provjera jesu li polja prazna
            if (email.isEmpty() || password.isEmpty()) {

                // Prikaz poruke korisniku
                Toast.makeText(
                    this,
                    "Unesi email i lozinku",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                // Kreiranje intenta za prelazak na HomeActivity
                val intent = Intent(this, HomeActivity::class.java)

                // Pokretanje nove aktivnosti
                startActivity(intent)
            }
        }
    }
}