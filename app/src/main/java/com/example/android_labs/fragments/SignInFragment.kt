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
import androidx.navigation.fragment.navArgs
import com.example.android_labs.ui.screens.LogInScreen
import kotlin.getValue

class SignInFragment() : Fragment() {

    private val args: SignInFragmentArgs by navArgs()

    private fun onLogIn() {
        findNavController().navigate(
            SignInFragmentDirections.actionSignInFragmentToHomeFragment()
        )
    }

    private fun onSignUp() {
        findNavController().navigate(
            SignInFragmentDirections.actionSignInFragmentToSignUpFragment()
        )
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        return ComposeView(requireContext()).apply {
            setContent {
                val email = rememberSaveable { mutableStateOf(args.user?.email ?: "") }
                val password = rememberSaveable { mutableStateOf(args.user?.password ?: "") }

                LogInScreen(
                    email = email.value,
                    password = password.value,
                    onEmailChange = { email.value = it },
                    onPasswordChange = { password.value = it },
                    onLogIn = { onLogIn() },
                    onSignUp = { onSignUp() }
                )
            }
        }
    }
}
