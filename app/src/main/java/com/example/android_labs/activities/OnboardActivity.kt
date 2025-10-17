package com.example.android_labs.activities

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.android_labs.ui.screens.GreetScreen

class OnboardActivity : ComponentActivity() {
    fun navigateToLogIn() {
        // TODO: navigate to log in
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            GreetScreen(onContinue = { navigateToLogIn() })
        }

        enableEdgeToEdge()
    }
}