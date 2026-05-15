package com.example.nama_jatre

import android.app.Application
import android.util.Log
import com.google.firebase.FirebaseApp

class NamaJatreApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        runCatching { FirebaseApp.initializeApp(this) }
            .onFailure { Log.w(TAG, "Firebase initialization skipped: ${it.message}") }
    }

    companion object {
        private const val TAG = "NamaJatreApplication"
    }
}
