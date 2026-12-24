package com.example.dnevnikcitanja

import com.google.firebase.FirebaseNetworkException
import com.google.firebase.FirebaseTooManyRequestsException
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException
import com.google.firebase.auth.FirebaseAuthInvalidUserException
import com.google.firebase.auth.FirebaseAuthUserCollisionException
import com.google.firebase.auth.FirebaseAuthWeakPasswordException

// Pretvara grešku iz Firebasea u poruku koju korisnik razumije.
// Namjerno ne otkriva postoji li račun s unesenim emailom.
fun authMessage(error: Exception?): String = when (error) {
    // Slaba lozinka je podvrsta neispravnih podataka, zato mora biti prva
    is FirebaseAuthWeakPasswordException -> "Lozinka mora imati barem 6 znakova."
    is FirebaseAuthInvalidCredentialsException ->
        if (error.errorCode == "ERROR_INVALID_EMAIL") "Email nije ispravan."
        else "Pogrešan email ili lozinka."
    is FirebaseAuthInvalidUserException -> "Pogrešan email ili lozinka."
    is FirebaseAuthUserCollisionException -> "Račun s ovim emailom već postoji."
    is FirebaseTooManyRequestsException -> "Previše pokušaja. Pokušaj ponovno kasnije."
    is FirebaseNetworkException -> "Nema veze s internetom."
    else -> "Nešto je pošlo po zlu. Pokušaj ponovno."
}
