package com.example.dnevnikcitanja

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.UserProfileChangeRequest

// Ekran za registraciju novog korisnika
class RegisterActivity : AppCompatActivity() {

    private val auth = FirebaseAuth.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val nameField = findViewById<TextInputEditText>(R.id.et_name)
        val emailField = findViewById<TextInputEditText>(R.id.et_reg_email)
        val passwordField = findViewById<TextInputEditText>(R.id.et_reg_password)
        val registerButton = findViewById<MaterialButton>(R.id.btn_confirm_register)
        val message = findViewById<TextView>(R.id.tv_message)

        registerButton.setOnClickListener {
            val name = nameField.text.toString().trim()
            val email = emailField.text.toString().trim()
            val password = passwordField.text.toString()

            if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
                message.text = "Popuni sva polja."
                return@setOnClickListener
            }

            registerButton.isEnabled = false
            auth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(this) { task ->
                    if (task.isSuccessful) {
                        saveNameAndOpenHome(name)
                    } else {
                        registerButton.isEnabled = true
                        message.text = authMessage(task.exception)
                    }
                }
        }

        // Povratak na login ekran
        findViewById<MaterialButton>(R.id.btn_back_to_login).setOnClickListener { finish() }
    }

    // Račun je već otvoren i korisnik prijavljen, još samo dodajemo ime.
    // Ako spremanje imena ne uspije, aplikacija se i dalje može koristiti.
    private fun saveNameAndOpenHome(name: String) {
        val profile = UserProfileChangeRequest.Builder().setDisplayName(name).build()
        auth.currentUser?.updateProfile(profile)?.addOnCompleteListener(this) {
            val intent = Intent(this, HomeActivity::class.java)
            // Uklanja prijavu i registraciju, pa gumb natrag ne vodi na njih
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }
    }
}
