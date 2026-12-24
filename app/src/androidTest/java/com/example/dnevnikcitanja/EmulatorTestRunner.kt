package com.example.dnevnikcitanja

import android.app.Application
import androidx.test.runner.AndroidJUnitRunner
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

// Spaja aplikaciju na lokalni Firebase emulator, pa testovi ne diraju prave podatke
class EmulatorTestRunner : AndroidJUnitRunner() {
    override fun callApplicationOnCreate(app: Application) {
        FirebaseAuth.getInstance().useEmulator("10.0.2.2", 9099)
        FirebaseFirestore.getInstance().useEmulator("10.0.2.2", 8080)
        super.callApplicationOnCreate(app)
    }
}
