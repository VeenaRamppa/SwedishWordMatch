package com.example.swedishwordmatch

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.swedishwordmatch.ui.theme.SwedishWordMatchTheme
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.ui.unit.dp



class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SwedishWordMatchTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting( modifier: Modifier = Modifier) {
    val swedishWords = listOf(
        "Hund",
        "Katt",
        "Hus",
        "Vatten",
        "Bok"
    )
    val englishWords = listOf(
        "Dog",
        "Cat",
        "House",
        "Water",
        "Book"
    )
    Row(modifier = modifier.fillMaxWidth().padding(16.dp)){
        Column (modifier = Modifier.weight(1f)){
            Text("Swedish ")
            //Text("Hund",modifier = Modifier.padding(12.dp))
            //Text("Katt",modifier = Modifier.padding(12.dp))
            //Text("Hus", modifier= Modifier.padding(12.dp))
            swedishWords.forEach { word ->
                Text(
                    text = word,
                    modifier = Modifier.padding(12.dp)
                )
            }
        }
        Column (modifier = Modifier.weight(1f)){
            Text("English")

            //Text("Dog",modifier = Modifier.padding(12.dp))
            //Text("Cat",modifier = Modifier.padding(12.dp))
            //Text("House",modifier = Modifier.padding(12.dp))
            englishWords.forEach { word ->
               Text(
                   text = word,
                   modifier = Modifier.padding((12.dp))
               )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    SwedishWordMatchTheme {
        Greeting()
    }
}