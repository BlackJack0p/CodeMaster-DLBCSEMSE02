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
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * Displays the CodeMaster home screen.
 *
 * Allows users to select a quiz category and difficulty,
 * start a quiz, or open the About screen.
 */
@Composable
fun HomeScreen(
    categories: List<String>,
    difficulties: List<String>,
    selectedCategory: String,
    selectedDifficulty: String,
    onCategorySelected: (String) -> Unit,
    onDifficultySelected: (String) -> Unit,
    onStartQuiz: () -> Unit,
    noQuestionsMessage: Boolean,
    onAboutClick: () -> Unit
) {
    // Arrange the home screen elements vertically.
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Display the application name and introduction.
        Text(
            text = "CodeMaster",
            style = MaterialTheme.typography.headlineLarge
        )

        Text("Test your programming knowledge!")

        Spacer(modifier = Modifier.height(12.dp))

        // Display the available quiz categories.
        Text(
            text = "Choose a category",
            style = MaterialTheme.typography.titleMedium
        )

        categories.forEach { category ->
            OutlinedButton(
                // Update the selected category when clicked.
                onClick = { onCategorySelected(category) },
                modifier = Modifier.fillMaxWidth()
            ) {
                // Mark the currently selected category.
                Text(
                    if (selectedCategory == category) {
                        "✓ $category"
                    } else {
                        category
                    }
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Display the available difficulty levels.
        Text(
            text = "Choose difficulty",
            style = MaterialTheme.typography.titleMedium
        )

        difficulties.forEach { difficulty ->
            OutlinedButton(
                // Update the selected difficulty when clicked.
                onClick = { onDifficultySelected(difficulty) },
                modifier = Modifier.fillMaxWidth()
            ) {
                // Mark the currently selected difficulty.
                Text(
                    if (selectedDifficulty == difficulty) {
                        "✓ $difficulty"
                    } else {
                        difficulty
                    }
                )
            }
        }

        // Show an error if the selected combination has no questions.
        if (noQuestionsMessage) {
            Text(
                text = "No questions available for this selection. Please choose another category or difficulty.",
                color = MaterialTheme.colorScheme.error
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Start the quiz using the selected options.
        Button(
            onClick = onStartQuiz,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Start Quiz")
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Open the separate About screen.
        Button(
            onClick = onAboutClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("About CodeMaster")
        }
    }
}
