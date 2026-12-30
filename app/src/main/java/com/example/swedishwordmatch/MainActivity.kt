package com.example.swedishwordmatch

//import androidx.compose.material3.Button
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.swedishwordmatch.ui.theme.SwedishWordMatchTheme
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.rememberScrollState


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

data class WordPair(
    val swedish:String,
    val english:String
)

@Composable
fun Greeting(modifier: Modifier = Modifier) {
    var selectedWord by remember {
        mutableStateOf("")
    }
    var selectedEnglishWord by remember {
        mutableStateOf("")
    }
    var matchedwords by remember {
        mutableStateOf(setOf<String>())
    }
    var matchResult by remember {
        mutableStateOf("")
    }
    /*val swedishWords = listOf(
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
    )*/
    val vocabulary = listOf(
        WordPair("Hund","Dog"),
        WordPair("Katt","Cat"),
        WordPair("Hus","House"),
        WordPair("Vatten","Water"),
        WordPair("Bok","Book"),
        WordPair("Bil", "Car"),
        WordPair("Skola", "School"),
        WordPair("Mat", "Food"),
        WordPair("Sol", "Sun"),
        WordPair("Bord", "Table"),
        WordPair("Ägg","Egg"),
        WordPair("Kök","Kitchen"),
        WordPair("Barn","Kid"),
        WordPair("Väder","Weather"),
        WordPair("Tack","Thank you")
    )

    val swedishWords = vocabulary.map { it.swedish }
    val englishWords = vocabulary.map { it.english }
    val translations = vocabulary.associate { it.swedish to it.english }
    /*
    englishWords.shuffled() generates a random order
    mutableStateOf() creates observable state that can change.

    In Jetpack Compose, when a state value changes, Compose may re-execute parts of your
    composable function. This is called recomposition.
    For example, tapping Hund might unexpectedly change the English button order. Every recomposition
    could rearrange the English words.
    Now the shuffled list stays stable across normal recompositions.
    remember keeps that state across normal recompositions, so the English words don't reshuffle
    whenever you press a button.
     */
    var shuffledEnglishWords by remember {
        mutableStateOf(englishWords.shuffled())
    }
   /* val translations = mapOf(
        "Hund" to "Dog",
        "Katt" to "Cat",
        "Hus" to "House",
        "Vatten" to "Water",
        "Bok" to "Book"
    )*/

    /*fun checkMatch() {
        if (
            selectedWord.isNotEmpty() &&
            selectedEnglishWord.isNotEmpty() &&
            translations[selectedWord] == selectedEnglishWord
        ) {
            matchedwords = matchedwords + selectedWord
        }
    }*/

    fun checkMatch(){
        if(selectedWord.isNotEmpty() && selectedEnglishWord.isNotEmpty()){
            if (translations[selectedWord] == selectedEnglishWord){
                matchedwords = matchedwords + selectedWord
                matchResult = "Correct"
                selectedWord = ""
                selectedEnglishWord = ""
            } else {
                matchResult = "Incorrect"
            }
        }
    }
    Column(modifier = modifier
        .fillMaxWidth()
        .verticalScroll(rememberScrollState())
        .padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(
            text = "Swedish Word Match",
            style = MaterialTheme.typography.headlineMedium,
        )
        Text(
            text = "Match the Swedish words with English",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = "Score: ${matchedwords.size} / ${swedishWords.size}"
        )

        LinearProgressIndicator(
            progress = {
                matchedwords.size.toFloat() / swedishWords.size
            },
            modifier = Modifier.fillMaxWidth(),
            color = Color.Green
        )

        if (matchedwords.size == swedishWords.size) {
            Text(
                text = "Congratulations! You matched all the words!",
                color = Color.Green
            )
        }

        Row(
            modifier = Modifier
                .fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text("Swedish ")
                //Text("Hund",modifier = Modifier.padding(12.dp))
                //Text("Katt",modifier = Modifier.padding(12.dp))
                //Text("Hus", modifier= Modifier.padding(12.dp))
                /*swedishWords.forEach { word ->
                    Button(
                        onClick = {
                            selectedWord = word
                        },
                        modifier = Modifier.padding(4.dp)
                    )
                    {
                        Text(text = word)
                    }
                } */
                swedishWords.filter { word ->
                    word !in matchedwords
                }.forEach { word ->
                    Button(
                        onClick = {
                            selectedWord = word
                            selectedEnglishWord = ""
                            matchResult = ""
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (selectedWord == word) {
                                Color.Green
                            } else {
                                MaterialTheme.colorScheme.primary
                            }
                        ),
                        modifier = Modifier.padding(4.dp)
                    )
                    {
                        Text(text = word)
                    }
                }
            }
            Column(modifier = Modifier.weight(1f)) {
                Text("English")

                //Text("Dog",modifier = Modifier.padding(12.dp))
                //Text("Cat",modifier = Modifier.padding(12.dp))
                //Text("House",modifier = Modifier.padding(12.dp))
                shuffledEnglishWords.filter { word ->
                    word !in matchedwords.mapNotNull { translations[it] }
                }.forEach { word ->
                    Button(
                        onClick = {
                            selectedEnglishWord = word
                            checkMatch()
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (selectedEnglishWord == word) {
                                Color.Green
                            } else {
                                MaterialTheme.colorScheme.primary
                            }
                        ),
                        modifier = Modifier.padding(4.dp)
                    ) {
                        Text(text = word)
                    }
                }
            }
        }
        Text("Selected Swedish Word: $selectedWord")
        Text("Selected English Word : $selectedEnglishWord")

        /*
        if (selectedWord.isNotEmpty() && selectedEnglishWord.isNotEmpty()) {

            if (translations[selectedWord] == selectedEnglishWord) {
                Text(
                    text = "Correct match",
                    color = Color.Green
                )
            } else {
                Text(
                    text = "Incorrect match. Try again !",
                    color = Color.Red
                )
            }
        } */
        if(matchResult == "Correct"){
            Text(
                text = "Correct match",
                color = Color.Green
            )
        } else if (matchResult == "Incorrect"){
            Text(
                text = "Incorrect match",
                color = Color.Red
            )
        }

        Button(
            onClick = {
                selectedWord = ""
                selectedEnglishWord = ""
                matchedwords = emptySet()
                shuffledEnglishWords = englishWords.shuffled()
                matchResult = ""
            }
        ) {
            Text("Restart Game")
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