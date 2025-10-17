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
fun SignUpScreen(
    firstName: String,
    lastName: String,
    email: String,
    password: String,
    onFirstNameChange: (String) -> Unit,
    onLastNameChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onLogIn: () -> Unit,
    onSignUp: () -> Unit,
) {
    var passwordAgain by rememberSaveable { mutableStateOf("") }

    var firstNameError by rememberSaveable { mutableStateOf<String?>(null) }
    var lastNameError by rememberSaveable { mutableStateOf<String?>(null) }
    var emailError by rememberSaveable { mutableStateOf<String?>(null) }
    var passwordError by rememberSaveable { mutableStateOf<String?>(null) }

    fun onSubmit() {
        var hasFormErrors = false;

        if (firstName.isBlank()) {
            hasFormErrors = true;
            firstNameError = "Необходимо заполнить имя"
        }

        if (lastName.isBlank()) {
            hasFormErrors = true;
            firstNameError = "Необходимо заполнить фамилию"
        }

        if (!email.contains("@")) {
            hasFormErrors = true;
            emailError = "Неверный формат e-mail"
        }

        if (password != passwordAgain) {
            hasFormErrors = true;
            passwordError = "Пароли не совпадают"
        }

        if (password.length < 8) {
            hasFormErrors = true;
            passwordError = "Пароль должен состоять из не менее чем 8 символов"
        }

        if (!hasFormErrors) {
            firstNameError = null
            lastNameError = null
            emailError = null
            passwordError = null
            onSignUp()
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
                text = "Регистрация",
                modifier = Modifier.fillMaxWidth(),
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.onBackground,
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Чтобы использовать приложение вам создать учетную запись, если у вас уже есть аккаунт - нажмите \"Войти\"",
                modifier = Modifier.fillMaxWidth(),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground,
            )

            Spacer(modifier = Modifier.height(32.dp))

            TextField(
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                singleLine = true,
                placeholder = { Text(text = "Имя") },
                value = firstName,
                isError = firstNameError != null,
                onValueChange = {
                    onFirstNameChange(it)
                    firstNameError = null
                })
            firstNameError?.let {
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
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                singleLine = true,
                placeholder = { Text(text = "Фамилия") },
                value = lastName,
                isError = lastNameError != null,
                onValueChange = {
                    onLastNameChange(it)
                    lastNameError = null
                })
            lastNameError?.let {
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
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                singleLine = true,
                placeholder = { Text(text = "E-mail") },
                value = email,
                isError = emailError != null,
                onValueChange = {
                    onEmailChange(it)
                    emailError = null
                })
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
                })
            passwordError?.let {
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
                placeholder = { Text(text = "Повторите пароль") },
                value = passwordAgain,
                isError = passwordError != null,
                visualTransformation = PasswordVisualTransformation(),
                onValueChange = {
                    passwordAgain = it
                    passwordError = null
                })

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick = { onSubmit() },
                enabled = firstName.isNotBlank()
                        && lastName.isNotBlank()
                        && email.isNotBlank()
                        && password.isNotBlank()
                        && passwordAgain.isNotBlank()
            ) {
                Text(
                    text = "Зарегистрироваться",
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onPrimary,
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            TextButton(
                modifier = Modifier.fillMaxWidth(),
                onClick = { onLogIn() },
            ) {
                Text(
                    text = "Войти",
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.bodyMedium,
                )
            }
        }
    }
}
