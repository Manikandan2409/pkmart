package com.manikandan.pkmart.prefernces

import android.content.Context
import com.google.firebase.firestore.auth.User


class UserPreferenceManager(context: Context) {
    private val prefs = context.getSharedPreferences("user_prefs", Context.MODE_PRIVATE)

    fun isLoggedIn(): Boolean = prefs.getBoolean("is_logged_in", false)

    fun setLoggedIn(loggedIn: Boolean) {
        prefs.edit().putBoolean("is_logged_in", loggedIn).apply()
    }

    fun saveUserData(userId :String?,name: String?, email: String?, phone: String?) {
        prefs.edit().apply {
            putString("id",userId?:"")
            putString("name", name ?: "")
            putString("email", email ?: "")
            putString("phone", phone ?: "")
            apply()
        }
    }

    fun getUserId(): String =prefs.getString("id","")?:""
    fun getUserName(): String = prefs.getString("name", "") ?: ""
    fun getUserEmail(): String = prefs.getString("email", "") ?: ""
    fun getUserPhone(): String = prefs.getString("phone", "") ?: ""

    fun  clearUserData(){
        prefs.edit().clear().apply()
    }
}
