package com.example.android_labs.activities

import android.content.Intent
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import com.example.android_labs.entities.User
import com.example.android_labs.ui.screens.LogInScreen

class SignInActivity : BaseActivity() {
    fun navigateToSignUp(email: String) {
        val intent = Intent(this, SignUpActivity::class.java)
        intent.putExtra("userEmail", email)
        startActivity(intent)
    }

    fun logIn(email: String, password: String) {
        val intent = Intent(this, HomeActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val user: User? = intent.getSerializableExtra("user") as? User
        val userEmail: String? = intent.getSerializableExtra("userEmail") as? String

        setContent {
            val email = rememberSaveable { mutableStateOf(user?.email ?: userEmail ?: "") }
            val password = rememberSaveable { mutableStateOf(user?.password ?: "") }

            LogInScreen(
                email = email.value,
                password = password.value,
                onEmailChange = { email.value = it },
                onPasswordChange = { password.value = it },
                onLogIn = { logIn(email.value, password.value) },
                onSignUp = { navigateToSignUp(email.value) }
            )
        }

        enableEdgeToEdge()
    }
}
