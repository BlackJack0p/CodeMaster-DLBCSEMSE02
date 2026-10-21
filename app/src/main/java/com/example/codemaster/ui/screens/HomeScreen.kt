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
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "CodeMaster",
            style = MaterialTheme.typography.headlineLarge
        )

        Text("Test your programming knowledge!")

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Choose a category",
            style = MaterialTheme.typography.titleMedium
        )

        categories.forEach { category ->
            OutlinedButton(
                onClick = { onCategorySelected(category) },
                modifier = Modifier.fillMaxWidth()
            ) {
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

        Text(
            text = "Choose difficulty",
            style = MaterialTheme.typography.titleMedium
        )

        difficulties.forEach { difficulty ->
            OutlinedButton(
                onClick = { onDifficultySelected(difficulty) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    if (selectedDifficulty == difficulty) {
                        "✓ $difficulty"
                    } else {
                        difficulty
                    }
                )
            }
        }

        if (noQuestionsMessage) {
            Text(
                text = "No questions available for this selection. Please choose another category or difficulty.",
                color = MaterialTheme.colorScheme.error
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = onStartQuiz,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Start Quiz")
        }
        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = onAboutClick,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("About CodeMaster")
        }
    }
}

