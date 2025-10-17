package com.example.android_labs.activities

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import com.example.android_labs.ui.screens.LogInScreen

class SignInActivity : ComponentActivity() {
    fun navigateToSignUp() {
        // TODO navigate to sign up
    }

    fun logIn(email: String, password: String) {
        // TODO log in
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            val email = rememberSaveable { mutableStateOf("") }
            val password = rememberSaveable { mutableStateOf("") }

            LogInScreen(
                email = email.value,
                password = password.value,
                onEmailChange = { email.value = it },
                onPasswordChange = { password.value = it },
                onLogIn = { logIn(email.value, password.value) },
                onSignUp = { navigateToSignUp() }
            )
        }

        enableEdgeToEdge()
    }
}
