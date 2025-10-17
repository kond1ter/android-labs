package com.example.android_labs.activities

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import com.example.android_labs.ui.screens.SignUpScreen

class SignUpActivity : ComponentActivity() {
    fun navigateToLogIn() {
        // TODO navigate to log in
    }

    fun signUp(firstName: String, lastName: String, email: String, password: String) {
        // TODO sign up
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            val firstName = rememberSaveable { mutableStateOf("") }
            val lastName = rememberSaveable { mutableStateOf("") }
            val email = rememberSaveable { mutableStateOf("") }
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
                onLogIn = { navigateToLogIn() }
            )
        }

        enableEdgeToEdge()
    }
}
