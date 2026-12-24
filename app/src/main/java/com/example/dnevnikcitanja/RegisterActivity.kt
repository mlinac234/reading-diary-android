package com.example.dnevnikcitanja

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

// Ekran za registraciju novog korisnika
class RegisterActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val nameField = findViewById<TextInputEditText>(R.id.et_name)
        val emailField = findViewById<TextInputEditText>(R.id.et_reg_email)
        val passwordField = findViewById<TextInputEditText>(R.id.et_reg_password)
        val btnRegister = findViewById<MaterialButton>(R.id.btn_confirm_register)
        val btnBack = findViewById<MaterialButton>(R.id.btn_back_to_login)

        // Klik na registraciju prikazuje poruku uspjeha i vraća na login
        btnRegister.setOnClickListener {
            val name = nameField.text.toString()
            val email = emailField.text.toString()
            val password = passwordField.text.toString()

            if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Popuni sva polja", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Račun uspješno kreiran!", Toast.LENGTH_SHORT).show()
                finish()
            }
        }

        // Povratak na login ekran
        btnBack.setOnClickListener { finish() }
    }
}