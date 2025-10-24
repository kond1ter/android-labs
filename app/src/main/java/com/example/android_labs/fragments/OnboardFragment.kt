package com.example.android_labs.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.ui.platform.ComposeView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.android_labs.ui.screens.OnboardScreen

class OnboardFragment : Fragment() {

    private fun onContinue() {
        findNavController().navigate(
            OnboardFragmentDirections.actionOnboardFragmentToSignInFragment(null)
        )
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        return ComposeView(requireContext()).apply {
            setContent {
                OnboardScreen(
                    onContinue = { onContinue() }
                )
            }
        }
    }
}