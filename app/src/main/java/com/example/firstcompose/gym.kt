package com.example.firstcompose

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Place
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.unit.dp
import com.example.firstcompose.ui.theme.Purple40

@Composable
fun GumListScreen(modifier: Modifier.Companion, padding: Modifier) {
    GymList()

}

@Composable
fun GymList() {

    LazyColumn{
        items(30){index ->
            GymlistItem()

        }
    }
}

@Composable
fun GymlistItem() {
    Card (elevation = CardDefaults.cardElevation(defaultElevation = 4.dp), modifier = Modifier.padding(10.dp)){
        Row (verticalAlignment = Alignment.CenterVertically){
            CardIcon(Icons.Filled.Place , Modifier.weight(0.15f) )
            MonoText(Modifier.weight(0.85f))
        }

    }
}
@Composable
fun CardIcon(image: ImageVector, modifier: Modifier) {
    Image(
        imageVector = image,
        modifier = modifier,
        contentDescription = "Photo"
    )
}

@Composable
fun MonoText(modifier: Modifier) {
Column(modifier) {
    Text(text="Gym",
        style = MaterialTheme.typography.headlineLarge,
        color = Purple40,
        modifier = Modifier.alpha(0.80f)
    )
    Text(text = "location",
        style = MaterialTheme.typography.bodyLarge,
        modifier = Modifier.alpha(0.40f)
        )
}
}


