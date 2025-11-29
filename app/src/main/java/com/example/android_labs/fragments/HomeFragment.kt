package com.example.android_labs.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.ComposeView
import androidx.compose.ui.unit.dp
import androidx.fragment.app.Fragment
import com.example.android_labs.entities.Dog
import com.example.android_labs.repositories.DogRepository
import com.example.android_labs.ui.screens.HomeScreen

class HomeFragment : Fragment() {

    private val repository = DogRepository()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        return ComposeView(requireContext()).apply {
            setContent {
                var dogs by remember { mutableStateOf<List<Dog>>(emptyList()) }
                var loading by remember { mutableStateOf(true) }

                LaunchedEffect(Unit) {
                    loading = true
                    dogs = repository.loadDogs()
                    loading = false
                }

                if (loading) {
                    Text("Загрузка...", Modifier.padding(16.dp))
                } else {
                    HomeScreen(dogs)
                }
            }
        }
    }
}
