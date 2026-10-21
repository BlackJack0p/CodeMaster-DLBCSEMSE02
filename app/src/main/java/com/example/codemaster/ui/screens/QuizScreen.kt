package com.example.codemaster.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.codemaster.data.model.QuizQuestion

/**
 * Displays a quiz question, answer options, feedback, and explanations.
 * Uses callbacks to communicate user actions to MainActivity.
 */
@Composable
fun QuizScreen(
    question: QuizQuestion,
    questionNumber: Int,
    totalQuestions: Int,
    selectedAnswer: Int,
    answerChecked: Boolean,
    onAnswerSelected: (Int) -> Unit,
    onCheckAnswer: () -> Unit,
    onNextQuestion: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Shows the current question number and total questions.
        Text(
            text = "Question $questionNumber of $totalQuestions",
            style = MaterialTheme.typography.titleMedium
        )

        // Displays progress through the quiz.
        LinearProgressIndicator(
            progress = {
                if (totalQuestions > 0) {
                    questionNumber.toFloat() / totalQuestions
                } else {
                    0f
                }
            },
            modifier = Modifier.fillMaxWidth()
        )

        // Displays the current question.
        Text(
            text = question.question,
            style = MaterialTheme.typography.headlineSmall
        )

        // Displays answer options and records the selected option.
        question.options.forEachIndexed { index, option ->
            OutlinedButton(
                onClick = { onAnswerSelected(index) },
                enabled = !answerChecked,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = if (selectedAnswer == index) {
                        MaterialTheme.colorScheme.primary
                    } else {
                        MaterialTheme.colorScheme.onSurface
                    }
                )
            ) {
                Text(option)
            }
        }

        // Displays feedback after the answer has been checked.
        if (answerChecked) {
            val correct = selectedAnswer == question.correctAnswer

            // Tells the user whether their answer was correct.
            Text(
                text = if (correct) {
                    "Correct answer!"
                } else {
                    "Incorrect answer"
                },
                color = if (correct) {
                    MaterialTheme.colorScheme.primary
                } else {
                    MaterialTheme.colorScheme.error
                },
                style = MaterialTheme.typography.titleMedium
            )

            // Shows the correct answer when the user is incorrect.
            if (!correct) {
                Text(
                    text = "Correct answer: ${
                        question.options.getOrNull(question.correctAnswer)
                            ?: "Unavailable"
                    }",
                    style = MaterialTheme.typography.bodyLarge
                )
            }

            // Explains the answer to support learning.
            Text(
                text = question.explanation,
                style = MaterialTheme.typography.bodyMedium
            )

            // Moves to the next question or completes the quiz.
            Button(
                onClick = onNextQuestion,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Next Question")
            }
        } else {
            Spacer(modifier = Modifier.height(4.dp))

            // Checks the selected answer when the user taps the button.
            Button(
                onClick = onCheckAnswer,
                enabled = selectedAnswer >= 0,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Check Answer")
            }
        }
    }
}

