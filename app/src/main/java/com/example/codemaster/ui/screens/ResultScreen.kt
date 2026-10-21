package com.example.codemaster.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * Displays the quiz results, percentage score, personal best,
 * and options to review mistakes, replay, or return home.
 */
@Composable
fun ResultScreen(
    score: Int,
    totalQuestions: Int,
    highScorePercent: Int,
    incorrectCount: Int,
    onReviewIncorrect: () -> Unit,
    onPlayAgain: () -> Unit,
    onGoHome: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Displays the completion heading.
        Text(
            text = "Quiz Complete!",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Shows the number of correct answers.
        Text(
            text = "Your score: $score / $totalQuestions",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Calculates and displays the percentage achieved.
        Text(
            text = if (totalQuestions > 0) {
                "You got ${score * 100 / totalQuestions}% correct."
            } else {
                "No questions were available."
            }
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Displays the user's saved personal-best percentage.
        Text(text = "Personal Best: $highScorePercent%")

        Spacer(modifier = Modifier.height(24.dp))

        // Offers revision when the user has incorrect answers.
        if (incorrectCount > 0) {
            Button(
                onClick = onReviewIncorrect,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Review Incorrect Answers ($incorrectCount)")
            }

            Spacer(modifier = Modifier.height(8.dp))
        }

        // Allows the user to start the quiz again.
        Button(
            onClick = onPlayAgain,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Play Again")
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Returns the user to the home screen.
        Button(
            onClick = onGoHome,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Home")
        }
    }
}
