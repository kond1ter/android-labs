package com.example.android_labs.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.platform.ComposeView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.android_labs.entities.User
import com.example.android_labs.ui.screens.SignUpScreen

class SignUpFragment() : Fragment() {

    private fun onLogIn() {
        findNavController().navigate(
            SignUpFragmentDirections.actionSignUpFragmentToSignInFragment(null)
        )
    }

    private fun onSignUp(user: User) {
        findNavController().navigate(
            SignUpFragmentDirections.actionSignUpFragmentToSignInFragment(user)
        )
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        return ComposeView(requireContext()).apply {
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
                    onSignUp = { onSignUp(User(firstName.value, lastName.value, email.value, password.value)) },
                    onLogIn = { onLogIn() }
                )
            }
        }
    }
}
