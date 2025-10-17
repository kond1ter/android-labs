package com.example.android_labs.activities

import android.content.Intent
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import com.example.android_labs.entities.User
import com.example.android_labs.ui.screens.SignUpScreen

class SignUpActivity : BaseActivity() {
    fun navigateToLogIn(email: String) {
        val intent = Intent(this, SignInActivity::class.java)
        intent.putExtra("userEmail", email)
        startActivity(intent)
    }

    fun signUp(firstName: String, lastName: String, email: String, password: String) {
        val user = User(firstName, lastName, email, password)
        val intent = Intent(this, SignInActivity::class.java)
        intent.putExtra("user", user)
        startActivity(intent)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val userEmail: String? = intent.getSerializableExtra("userEmail") as? String

        setContent {
            val firstName = rememberSaveable { mutableStateOf("") }
            val lastName = rememberSaveable { mutableStateOf("") }
            val email = rememberSaveable { mutableStateOf(userEmail ?: "") }
            val password = rememberSaveable { mutableStateOf("") }

            SignUpScreen(
                firstName = firstName.value,
                lastName = lastName.value,
                email = email.value,
                password = password.value,
                onFirstNameChange = { firstName.value = it },
                onLastNameChange = { lastName.value = it },
                onEmailChange = { email.value = it },
                onPasswordChange = { password.value = it },
                onSignUp = { signUp(firstName.value, lastName.value, email.value, password.value) },
                onLogIn = { navigateToLogIn(email.value) }
            )
        }

        enableEdgeToEdge()
    }
}
