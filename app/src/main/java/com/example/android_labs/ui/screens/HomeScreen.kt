package com.example.android_labs.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.android_labs.R
import com.example.android_labs.entities.Dog
import com.example.android_labs.ui.components.DogInfoCard
import com.example.android_labs.ui.theme.AndroidlabsTheme

val dogsList = listOf(
    Dog(
        breed = "Бульдог",
        temperament = "Дружелюбный, любит поиграть",
        lifeSpan = "10 - 12 лет",
        origin = "Германия",
        image = R.drawable.buldog
    ),
    Dog(
        breed = "Бульдог",
        temperament = "Дружелюбный, любит поиграть",
        lifeSpan = "10 - 12 лет",
        origin = "Германия",
        image = R.drawable.buldog
    ),
    Dog(
        breed = "Бульдог",
        temperament = "Дружелюбный, любит поиграть",
        lifeSpan = "10 - 12 лет",
        origin = "Германия",
        image = R.drawable.buldog
    ),
    Dog(
        breed = "Бульдог",
        temperament = "Дружелюбный, любит поиграть",
        lifeSpan = "10 - 12 лет",
        origin = "Германия",
        image = R.drawable.buldog
    ),
    Dog(
        breed = "Бульдог",
        temperament = "Дружелюбный, любит поиграть",
        lifeSpan = "10 - 12 лет",
        origin = "Германия",
        image = R.drawable.buldog
    ),
    Dog(
        breed = "Бульдог",
        temperament = "Дружелюбный, любит поиграть",
        lifeSpan = "10 - 12 лет",
        origin = "Германия",
        image = R.drawable.buldog
    ),
    Dog(
        breed = "Бульдог",
        temperament = "Дружелюбный, любит поиграть",
        lifeSpan = "10 - 12 лет",
        origin = "Германия",
        image = R.drawable.buldog
    ),
)

@Composable
fun HomeScreen() {
    AndroidlabsTheme {
        Column(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.surfaceVariant)
                .fillMaxSize()
                .statusBarsPadding()
                .padding(horizontal = 16.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(4.dp, 16.dp)
            ) {
                Text(
                    style = MaterialTheme.typography.headlineLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                    text = "DOGLIB",
                )
            }

            LazyColumn(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(dogsList) { dog ->
                    DogInfoCard(
                        dog = dog,
                        dogImage = painterResource(dog.image)
                    )
                }

                item {
                    Spacer(modifier = Modifier.height(32.dp))
                }
            }
        }
    }
}
