package com.example.codemaster

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * Displays information about the CodeMaster application.
 *
 * This is a separate Android Activity that users can open
 * from the home screen to learn about the application's features.
 */
class AboutActivity : ComponentActivity() {

    // Create the About screen when this Activity starts.
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Build the screen using Jetpack Compose and Material Design.
        setContent {
            MaterialTheme {
                // Arrange the About screen content vertically.
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    // Display the screen heading.
                    Text(
                        text = "About CodeMaster",
                        style = MaterialTheme.typography.headlineMedium
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Explain the main features of the application.
                    Text(
                        text = "CodeMaster helps you practise programming " +
                                "through interactive quizzes, difficulty levels, " +
                                "answer explanations, score tracking, and " +
                                "incorrect-answer review."
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    // Close this Activity and return to the previous screen.
                    Button(onClick = { finish() }) {
                        Text("Back")
                    }
                }
            }
        }
    }
}

