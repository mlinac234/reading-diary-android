package com.example.dnevnikcitanja

import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseAuthInvalidUserException

// Activity za prijavu korisnika u aplikaciju
class LoginActivity : AppCompatActivity() {

    private val auth = FirebaseAuth.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Firebase pamti prijavu, pa prijavljeni korisnik ide ravno na početnu
        if (auth.currentUser != null) {
            openHome()
            return
        }

        setContentView(R.layout.activity_login)

        val emailField = findViewById<EditText>(R.id.et_email)
        val passwordField = findViewById<EditText>(R.id.et_password)
        val loginButton = findViewById<MaterialButton>(R.id.btn_login)
        val message = findViewById<TextView>(R.id.tv_message)

        findViewById<MaterialButton>(R.id.btn_register).setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }

        loginButton.setOnClickListener {
            val email = emailField.text.toString().trim()
            val password = passwordField.text.toString()

            if (email.isEmpty() || password.isEmpty()) {
                message.text = "Unesi email i lozinku."
                return@setOnClickListener
            }

            // Gumb je isključen dok čekamo odgovor, da se zahtjev ne pošalje dvaput
            loginButton.isEnabled = false
            auth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(this) { task ->
                    loginButton.isEnabled = true
                    if (task.isSuccessful) openHome()
                    else message.text = authMessage(task.exception)
                }
        }

        findViewById<MaterialButton>(R.id.btn_reset_password).setOnClickListener {
            val email = emailField.text.toString().trim()
            if (email.isEmpty()) {
                message.text = "Unesi email pa ponovno odaberi zaboravljenu lozinku."
                return@setOnClickListener
            }
            auth.sendPasswordResetEmail(email).addOnCompleteListener(this) { task ->
                // Ista poruka i kad račun ne postoji, da se to ne može saznati
                message.text =
                    if (task.isSuccessful || task.exception is FirebaseAuthInvalidUserException)
                        "Ako račun postoji, poslali smo upute na $email."
                    else authMessage(task.exception)
            }
        }
    }

    private fun openHome() {
        startActivity(Intent(this, HomeActivity::class.java))
        finish()
    }
}
