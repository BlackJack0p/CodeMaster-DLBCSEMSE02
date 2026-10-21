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
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.codemaster.data.model.QuizQuestion
import androidx.compose.material3.LinearProgressIndicator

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

        Text(
            text = "Question $questionNumber of $totalQuestions",
            style = MaterialTheme.typography.titleMedium
        )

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


        Text(
            text = question.question,
            style = MaterialTheme.typography.headlineSmall
        )

        question.options.forEachIndexed { index, option ->
            OutlinedButton(
                onClick = { onAnswerSelected(index) },
                enabled = !answerChecked,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = if (selectedAnswer == index)
                        MaterialTheme.colorScheme.primary
                    else
                        MaterialTheme.colorScheme.onSurface
                )
            ) {
                Text(option)
            }
        }


        if (answerChecked) {
            val correct = selectedAnswer == question.correctAnswer

            Text(
                text = if (correct) "Correct answer!" else "Incorrect answer",
                color = if (correct) {
                    MaterialTheme.colorScheme.primary
                } else {
                    MaterialTheme.colorScheme.error
                },
                style = MaterialTheme.typography.titleMedium
            )

            if (!correct) {
                Text(
                    text = "Correct answer: ${
                        question.options.getOrNull(question.correctAnswer)
                            ?: "Unavailable"
                    }",
                    style = MaterialTheme.typography.bodyLarge
                )
            }

            Text(
                text = question.explanation,
                style = MaterialTheme.typography.bodyMedium
            )

            Button(
                onClick = onNextQuestion,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Next Question")
            }
        } else {
            Spacer(modifier = Modifier.height(4.dp))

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
