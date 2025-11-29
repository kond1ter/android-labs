package com.example.android_labs.fragments

import android.content.Context
import android.os.Bundle
import android.os.Environment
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
import androidx.navigation.fragment.findNavController
import com.example.android_labs.entities.Dog
import com.example.android_labs.repositories.DogRepository
import com.example.android_labs.ui.screens.HomeScreen
import java.io.File

class HomeFragment : Fragment() {

    val repository = DogRepository()

    private val backupFileName = "20.txt"

    private fun onNavigateToSettings() {
        findNavController().navigate(
            HomeFragmentDirections.actionHomeFragmentToSettingsFragment()
        )
    }

    private fun createBackup(dogs: List<Dog>) {
        val externalDir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS)
        if (!externalDir.exists()) externalDir.mkdirs()
        val file = File(externalDir, backupFileName)
        val content = dogs.joinToString("\n") { dog ->
            "Breed: ${dog.breed}\nTemperament: ${dog.temperament}\nLife span: ${dog.lifeSpan}\nOrigin: ${dog.origin}\nImage: ${dog.image}\n"
        }
        file.writeText(content)
    }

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
                    createBackup(dogs)
                }

                if (!loading) {
                    HomeScreen(dogs, navigateToSettings = { onNavigateToSettings() })
                }
            }
        }
    }
}
