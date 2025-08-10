package com.manikandan.pkmart.screens

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.google.firebase.firestore.FirebaseFirestore
import com.manikandan.pkmart.prefernces.UserPreferenceManager

@Composable
fun LoginScreen(onLoginSuccess: () -> Unit, onRegisterClick: () -> Unit, ) {
    val context = LocalContext.current
    val userPreferenceManager: UserPreferenceManager  = UserPreferenceManager(context)
    val db = FirebaseFirestore.getInstance()

    var emailOrPhone by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    if (userPreferenceManager.isLoggedIn()){
        onLoginSuccess()
    }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Login", style = MaterialTheme.typography.titleLarge)

        Spacer(Modifier.height(16.dp))
        OutlinedTextField(value = emailOrPhone, onValueChange = { emailOrPhone = it }, label = { Text("Email or Phone") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text))
        OutlinedTextField(value = password, onValueChange = { password = it }, label = { Text("Password") },
            visualTransformation = PasswordVisualTransformation())

        Spacer(Modifier.height(16.dp))
        Button(onClick = {
            if (emailOrPhone.isBlank() || password.isBlank()) {
                Toast.makeText(context, "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@Button
            }

            db.collection("users")
                .whereEqualTo("email", emailOrPhone)
                .get()
                .addOnSuccessListener { documents ->
                    if (documents.isEmpty) {
                        // Try phone
                        db.collection("users")
                            .whereEqualTo("phone", emailOrPhone)
                            .get()
                            .addOnSuccessListener { phoneDocs ->
                                if (!phoneDocs.isEmpty) {
                                    val user = phoneDocs.first()
                                    if (user.getString("password") == password) {
                                        userPreferenceManager.saveUserData(user.getString("id"),user.getString("name"),user.getString("email"),user.getString("phone"))
                                        userPreferenceManager.setLoggedIn(true)
                                        Toast.makeText(context, "Login Successful", Toast.LENGTH_SHORT).show()

                                        onLoginSuccess()
                                    } else {
                                        Toast.makeText(context, "Incorrect password", Toast.LENGTH_SHORT).show()
                                    }
                                } else {
                                    Toast.makeText(context, "User not found", Toast.LENGTH_SHORT).show()
                                }
                            }
                    } else {
                        val user = documents.first()
                        if (user.getString("password") == password) {
                            userPreferenceManager.saveUserData(user.getString("id"),user.getString("name"),user.getString("email"),user.getString("phone"))

                            Toast.makeText(context, "Login Successful", Toast.LENGTH_SHORT).show()
                            userPreferenceManager.setLoggedIn(true)
                            onLoginSuccess()
                        } else {
                            Toast.makeText(context, "Incorrect password", Toast.LENGTH_SHORT).show()
                        }
                    }
                }
        }) {
            Text("Login")
        }

        Spacer(Modifier.height(8.dp))
        TextButton(onClick = { onRegisterClick() }) {
            Text("Don't have an account? Register")
        }
    }
}
