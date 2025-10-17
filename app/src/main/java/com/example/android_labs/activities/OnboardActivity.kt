package com.example.android_labs.activities

import android.content.Intent
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.android_labs.ui.screens.GreetScreen

class OnboardActivity : BaseActivity() {
    fun navigateToLogIn() {
        val intent = Intent(this, SignInActivity::class.java)
        startActivity(intent)
        finish()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            GreetScreen(onContinue = { navigateToLogIn() })
        }

        enableEdgeToEdge()
    }
}