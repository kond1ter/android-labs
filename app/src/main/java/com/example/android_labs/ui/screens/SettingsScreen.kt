package com.example.android_labs.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.android_labs.ui.theme.AndroidlabsTheme

@Composable
fun SettingsScreen(
    notificationsEnabled: Boolean,
    darkThemeEnabled: Boolean,
    fontSize: Int,
    backupInfo: String,
    backupFileExists: Boolean,
    onNotificationsChange: (Boolean) -> Unit,
    onThemeChange: (Boolean) -> Unit,
    onFontSizeChange: (Int) -> Unit,
    onDeleteBackup: () -> Unit,
    onRestoreBackup: () -> Unit
) {
    AndroidlabsTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("Настройки", style = MaterialTheme.typography.headlineLarge)

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Уведомления")
                Switch(
                    checked = notificationsEnabled,
                    onCheckedChange = onNotificationsChange
                )
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Темная тема")
                Switch(
                    checked = darkThemeEnabled,
                    onCheckedChange = onThemeChange
                )
            }

            Column {
                Text("Размер шрифта: $fontSize")
                Slider(
                    value = fontSize.toFloat(),
                    onValueChange = { onFontSizeChange(it.toInt()) },
                    valueRange = 12f..30f,
                    steps = 18
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text("Резервная копия", style = MaterialTheme.typography.titleLarge)
            Text(backupInfo)

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                if (backupFileExists) {
                    Button(onClick = onDeleteBackup) { Text("Удалить") }
                } else {
                    Button(onClick = onRestoreBackup) { Text("Восстановить") }
                }
            }
        }
    }
}