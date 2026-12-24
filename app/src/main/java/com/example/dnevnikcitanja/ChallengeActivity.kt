package com.example.dnevnikcitanja

import android.os.Bundle
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import com.google.firebase.auth.FirebaseAuth
import java.util.Calendar

// Ekran za praćenje godišnjeg cilja čitanja
class ChallengeActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_challenge)

        toolbar.title = "Izazov čitanja"

        val etGoal = findViewById<TextInputEditText>(R.id.et_goal)
        val btnSave = findViewById<MaterialButton>(R.id.btn_save_goal)
        val tvCount = findViewById<TextView>(R.id.tv_progress_count)
        val progressBar = findViewById<ProgressBar>(R.id.progress_bar)
        val tvMotivation = findViewById<TextView>(R.id.tv_motivation)

        // Učitavanje prethodno spremljenog cilja iz SharedPreferences
        val prefs = getSharedPreferences("challenge_prefs", MODE_PRIVATE)
        // Svaki korisnik na istom uređaju ima svoj cilj
        val goalKey = "goal_" + FirebaseAuth.getInstance().currentUser?.uid
        val savedGoal = prefs.getInt(goalKey, 0)
        if (savedGoal > 0) etGoal.setText(savedGoal.toString())

        // Gumb za spremanje novog cilja
        btnSave.setOnClickListener {
            val input = etGoal.text.toString().toIntOrNull()
            if (input == null || input <= 0) {
                Toast.makeText(this, "Unesi ispravan broj knjiga.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            // Spremanje cilja u SharedPreferences
            prefs.edit().putInt(goalKey, input).apply()
            updateProgress(input, tvCount, progressBar, tvMotivation)
            Toast.makeText(this, "Cilj spremljen!", Toast.LENGTH_SHORT).show()
        }

        // Prikaz napretka pri otvaranju ekrana
        if (savedGoal > 0) updateProgress(savedGoal, tvCount, progressBar, tvMotivation)
    }

    // Dohvaća knjige iz Firestorea i ažurira prikaz napretka
    private fun updateProgress(goal: Int, tvCount: TextView, progressBar: ProgressBar, tvMotivation: TextView) {
        val currentYear = Calendar.getInstance().get(Calendar.YEAR)
        val repo = FirestoreRepository()

        // Dohvaćamo knjige iz Firestorea i filtriramo po tekućoj godini
        repo.getBooks(this) { result ->
            val readThisYear = result.count { it.year == currentYear }

            tvCount.text = "$readThisYear / $goal"

            // Izračun postotka za progress bar (max 100%)
            val percent = if (goal > 0) (readThisYear * 100 / goal).coerceAtMost(100) else 0
            progressBar.progress = percent

            // Motivacijska poruka ovisno o napretku
            tvMotivation.text = when {
                readThisYear == 0 -> "Kreni s prvom knjigom!"
                percent >= 100 -> "Čestitamo! Ostvaren je tvoj cilj!"
                percent >= 75 -> "Odlično! Skoro si tamo!"
                percent >= 50 -> "Na pola puta, samo nastavi!"
                percent >= 25 -> "Dobar početak, nemoj stati sada!"
                else -> "Svaka knjiga je korak naprijed!"
            }
        }
    }

}