package com.example.android_labs.fragments

import android.os.Bundle
import android.os.Environment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.ComposeView
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.android_labs.entities.Dog
import com.example.android_labs.repositories.DogRepository
import com.example.android_labs.ui.screens.HomeScreen
import kotlinx.coroutines.launch
import java.io.File

class HomeFragment : Fragment() {

    private lateinit var repository: DogRepository
    private val backupFileName = "20.txt"
    private val pageSize = 20
    private var currentOffset = 0

    private fun onNavigateToSettings() {
        findNavController().navigate(HomeFragmentDirections.actionHomeFragmentToSettingsFragment())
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
        repository = DogRepository(requireContext())

        return ComposeView(requireContext()).apply {
            setContent {
                val dogs by repository.dogsFlow.collectAsState(initial = emptyList())
                val loading by repository.isLoading.collectAsState()
                val loadingMore by repository.isLoadingMore.collectAsState()

                HomeScreen(
                    dogs = dogs,
                    loading = loading,
                    loadingMore = loadingMore,
                    navigateToSettings = { onNavigateToSettings() },
                    onRefresh = {
                        currentOffset = 0
                        lifecycleScope.launch {
                            repository.clearDogs()
                            repository.loadDogsFromApi(limit = pageSize, offset = currentOffset)
                        }
                    },
                    onLoadMore = {
                        currentOffset += pageSize
                        lifecycleScope.launch {
                            repository.loadDogsFromApi(limit = pageSize, offset = currentOffset, isLoadMore = true)
                        }
                    }
                )

                LaunchedEffect(dogs) {
                    if (dogs.isNotEmpty()) createBackup(dogs)
                }
            }
        }
    }
}
