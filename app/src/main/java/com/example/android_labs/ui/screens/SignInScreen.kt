package com.example.android_labs.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.android_labs.ui.theme.AndroidlabsTheme

@Composable
fun LogInScreen(
    email: String,
    password: String,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onLogIn: () -> Unit,
    onSignUp: () -> Unit,
) {
    var emailError by rememberSaveable { mutableStateOf<String?>(null) }
    var passwordError by rememberSaveable { mutableStateOf<String?>(null) }

    fun onSubmit() {
        var hasFormErrors = false;

        if (!email.contains("@")) {
            hasFormErrors = true;
            emailError = "Неверный формат e-mail"
        }

        if (password.length < 8) {
            hasFormErrors = true;
            passwordError = "Неверный пароль"
        }

        if (!hasFormErrors) {
            emailError = null
            passwordError = null
            onLogIn()
        };
    }

    AndroidlabsTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(16.dp, 64.dp),
            verticalArrangement = Arrangement.Center,
        ) {
            Text(
                text = "Авторизация",
                modifier = Modifier.fillMaxWidth(),
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.onBackground,
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Чтобы продолжить вам необходимо войти в свою учетную запись, если вы здесь впервые - нажмите \"Зарегистрироваться\"",
                modifier = Modifier.fillMaxWidth(),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground,
            )

            Spacer(modifier = Modifier.height(32.dp))

            TextField(
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                singleLine = true,
                placeholder = { Text(text = "E-mail") },
                value = email,
                isError = emailError != null,
                onValueChange = {
                    onEmailChange(it)
                    emailError = null
                }
            )
            emailError?.let {
                Text(
                    text = it,
                    textAlign = TextAlign.Left,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            TextField(
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                singleLine = true,
                placeholder = { Text(text = "Пароль") },
                value = password,
                isError = passwordError != null,
                visualTransformation = PasswordVisualTransformation(),
                onValueChange = {
                    onPasswordChange(it)
                    passwordError = null
                }
            )
            passwordError?.let {
                Text(
                    text = it,
                    textAlign = TextAlign.Left,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick = { onSubmit() },
                enabled = email.isNotBlank() && password.isNotBlank()
            ) {
                Text(
                    text = "Войти",
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onPrimary,
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            TextButton(
                modifier = Modifier.fillMaxWidth(),
                onClick = { onSignUp() },
            ) {
                Text(
                    text = "Зарегистрироваться",
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.bodyMedium,
                )
            }
        }
    }
}
