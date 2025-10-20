package com.example.android_labs.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.platform.ComposeView
import androidx.fragment.app.Fragment
import com.example.android_labs.activities.MainActivity
import com.example.android_labs.entities.User
import com.example.android_labs.ui.screens.LogInScreen

class SignInFragment : Fragment() {

    private var user: User? = null
    private var userEmail: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        user = arguments?.getSerializable("user") as? User
        userEmail = arguments?.getString("userEmail")
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        return ComposeView(requireContext()).apply {
            setContent {
                val email = rememberSaveable { mutableStateOf(user?.email ?: userEmail ?: "") }
                val password = rememberSaveable { mutableStateOf(user?.password ?: "") }

                LogInScreen(
                    email = email.value,
                    password = password.value,
                    onEmailChange = { email.value = it },
                    onPasswordChange = { password.value = it },
                    onLogIn = {
                        (requireActivity() as MainActivity).navigateToHome()
                    },
                    onSignUp = {
                        (requireActivity() as MainActivity).navigateToSignUp(email.value)
                    }
                )
            }
        }
    }
}
