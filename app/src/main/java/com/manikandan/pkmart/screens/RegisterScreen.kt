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
import java.util.*
import kotlin.collections.hashMapOf
import com.manikandan.pkmart.R
import com.manikandan.pkmart.prefernces.UserPreferenceManager

@Composable
fun RegisterScreen(onRegisterSuccess: () -> Unit, onLoginClick: () -> Unit) {
    val context = LocalContext.current
    val db = FirebaseFirestore.getInstance()
    val userManager : UserPreferenceManager = UserPreferenceManager(context)
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Register", style = MaterialTheme.typography.titleLarge)

        Spacer(Modifier.height(16.dp))
        OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Name") })
        OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("Email") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email))
        OutlinedTextField(value = phone, onValueChange = { phone = it }, label = { Text("Phone") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone))
        OutlinedTextField(value = password, onValueChange = { password = it }, label = { Text("Password") },
            visualTransformation = PasswordVisualTransformation())
        OutlinedTextField(value = confirmPassword, onValueChange = { confirmPassword = it }, label = { Text("Confirm Password") },
            visualTransformation = PasswordVisualTransformation())

        Spacer(Modifier.height(16.dp))
        Button(onClick = {
            if (name.isBlank() || email.isBlank() || phone.isBlank() || password.isBlank() || confirmPassword.isBlank()) {
                Toast.makeText(context, "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@Button
            }
            if (password != confirmPassword) {
                Toast.makeText(context, "Passwords do not match", Toast.LENGTH_SHORT).show()
                return@Button
            }


            val userId = UUID.randomUUID().toString()


            val userData = hashMapOf(
              "id"   to userId,
                "name" to name,
                "email" to email,
                "phone" to phone,
                "password" to password
            )

            db.collection("users").document(userId).set(userData)
                .addOnSuccessListener {
                    Toast.makeText(context, "Registration Successful", Toast.LENGTH_SHORT).show()
                    userManager.saveUserData(userId = userId, name = name, email = email, phone = phone)
                    onRegisterSuccess()
                }
                .addOnFailureListener {
                    Toast.makeText(context, "Error: ${it.message}", Toast.LENGTH_SHORT).show()
                }
        }) {
            Text("Register")
        }

        Spacer(Modifier.height(8.dp))
        TextButton(onClick = { onLoginClick() }) {
            Text("Already have an account? Login")
        }
    }
}
