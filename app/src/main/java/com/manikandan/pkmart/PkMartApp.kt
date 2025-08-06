package com.manikandan.pkmart

import android.app.Application
import com.google.firebase.FirebaseApp

class PkMartApp : Application() {
    override fun onCreate() {
        super.onCreate()
        FirebaseApp.initializeApp(this)
    }
}
