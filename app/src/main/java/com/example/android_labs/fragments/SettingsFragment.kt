package com.example.android_labs.fragments

import android.content.Context
import android.os.Bundle
import android.os.Environment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.ComposeView
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.fragment.app.Fragment
import com.example.android_labs.activities.settingsDataStore
import com.example.android_labs.ui.screens.SettingsScreen
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class SettingsFragment : Fragment() {

    private val backupFileName = "20.txt"

    private fun getExternalBackupFile(): File {
        val dir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS)
        if (!dir.exists()) dir.mkdirs()
        return File(dir, backupFileName)
    }

    private fun getInternalBackupFile(context: Context): File {
        return File(context.filesDir, backupFileName)
    }

    private fun deleteBackup(context: Context) {
        val externalFile = getExternalBackupFile()
        if (externalFile.exists()) {
            val internalFile = getInternalBackupFile(context)
            externalFile.copyTo(internalFile, overwrite = true)
            externalFile.delete()
        }
    }

    private fun restoreBackup(context: Context) {
        val internalFile = getInternalBackupFile(context)
        val externalFile = getExternalBackupFile()
        if (internalFile.exists()) {
            internalFile.copyTo(externalFile, overwrite = true)
        }
    }

    private fun isBackupFileExists(): Boolean {
        return getExternalBackupFile().exists();
    }

    private fun getBackupFileInfo(): String {
        val file = getExternalBackupFile()
        return if (file.exists()) {
            val sdf = SimpleDateFormat("dd.MM.yyyy HH:mm:ss", Locale.getDefault())
            "Файл: ${file.name}\nПуть: ${file.absolutePath}\nРазмер: ${file.length()} байт\nСоздан: ${sdf.format(Date(file.lastModified()))}"
        } else {
            "Резервный файл отсутствует"
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View {
        return ComposeView(requireContext()).apply {
            setContent {
                val sharedPrefs = requireContext().getSharedPreferences("settings_prefs", Context.MODE_PRIVATE)
                val dataStore = requireContext().settingsDataStore

                var notifications by remember { mutableStateOf(sharedPrefs.getBoolean("notifications", false)) }
                var darkTheme by remember { mutableStateOf(sharedPrefs.getBoolean("dark_theme", false)) }
                var fontSize by remember { mutableStateOf(runBlocking { dataStore.data.first()[intPreferencesKey("font_size")] ?: 16 }) }

                var backupFileExists by remember { mutableStateOf(isBackupFileExists()) }
                var backupInfo by remember { mutableStateOf(getBackupFileInfo()) }

                SettingsScreen(
                    notificationsEnabled = notifications,
                    darkThemeEnabled = darkTheme,
                    fontSize = fontSize,
                    backupInfo = backupInfo,
                    backupFileExists = backupFileExists,
                    onNotificationsChange = { enabled ->
                        notifications = enabled
                        sharedPrefs.edit().putBoolean("notifications", enabled).apply()
                    },
                    onThemeChange = { enabled ->
                        darkTheme = enabled
                        sharedPrefs.edit().putBoolean("dark_theme", enabled).apply()
                    },
                    onFontSizeChange = { size ->
                        fontSize = size
                        runBlocking { dataStore.edit { it[intPreferencesKey("font_size")] = size } }
                    },
                    onDeleteBackup = {
                        deleteBackup(requireContext())
                        backupInfo = getBackupFileInfo()
                        backupFileExists = isBackupFileExists()
                    },
                    onRestoreBackup = {
                        restoreBackup(requireContext())
                        backupInfo = getBackupFileInfo()
                        backupFileExists = isBackupFileExists()
                    }
                )
            }
        }
    }
}