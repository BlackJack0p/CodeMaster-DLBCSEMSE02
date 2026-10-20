package com.example.codemaster

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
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
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class QuizQuestion(
    val question: String,
    val options: List<String>,
    val correctAnswer: Int,
    val explanation: String
)

val questions = listOf(
    QuizQuestion(
        question = "Which language is used to develop Android apps in this project?",
        options = listOf("HTML", "Kotlin", "SQL", "CSS"),
        correctAnswer = 1,
        explanation = "Kotlin is a programming language commonly used to develop Android apps."
    ),
    QuizQuestion(
        question = "Which data type stores true or false values in Kotlin?",
        options = listOf("String", "Int", "Boolean", "Double"),
        correctAnswer = 2,
        explanation = "Boolean stores one of two values: true or false."
    ),
    QuizQuestion(
        question = "Which keyword declares a read-only variable in Kotlin?",
        options = listOf("var", "val", "fun", "class"),
        correctAnswer = 1,
        explanation = "The val keyword declares a reference that cannot be reassigned."
    )
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                CodeMasterApp()
            }
        }
    }
}

@Composable
fun CodeMasterApp() {
    var onQuizScreen by remember { mutableStateOf(false) }
    var questionIndex by remember { mutableIntStateOf(0) }
    var selectedAnswer by remember { mutableIntStateOf(-1) }
    var answerChecked by remember { mutableStateOf(false) }
    var score by remember { mutableIntStateOf(0) }
    var quizFinished by remember { mutableStateOf(false) }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            if (!onQuizScreen) {
                Text(
                    text = "CodeMaster",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text("Test your programming knowledge!")

                Spacer(modifier = Modifier.height(32.dp))

                Button(
                    onClick = {
                        onQuizScreen = true
                    }
                ) {
                    Text("Start Quiz")
                }
            } else if (quizFinished) {
                Text(
                    text = "Quiz Complete!",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Your score: $score / ${questions.size}",
                    fontSize = 22.sp
                )

                Spacer(modifier = Modifier.height(24.dp))

                Button(
                    onClick = {
                        questionIndex = 0
                        selectedAnswer = -1
                        answerChecked = false
                        score = 0
                        quizFinished = false
                    }
                ) {
                    Text("Try Again")
                }

                OutlinedButton(
                    onClick = {
                        onQuizScreen = false
                        questionIndex = 0
                        selectedAnswer = -1
                        answerChecked = false
                        score = 0
                        quizFinished = false
                    }
                ) {
                    Text("Home")
                }
            } else {
                val currentQuestion = questions[questionIndex]

                Text(
                    text = "Question ${questionIndex + 1} of ${questions.size}",
                    color = MaterialTheme.colorScheme.primary
                )

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = currentQuestion.question,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(20.dp))

                currentQuestion.options.forEachIndexed { index, option ->
                    OutlinedButton(
                        onClick = {
                            if (!answerChecked) {
                                selectedAnswer = index
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                        enabled = !answerChecked
                    ) {
                        Text(
                            text = if (selectedAnswer == index) {
                                "✓ $option"
                            } else {
                                option
                            }
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                }

                if (answerChecked) {
                    val correct = selectedAnswer == currentQuestion.correctAnswer

                    Text(
                        text = if (correct) {
                            "Correct!"
                        } else {
                            "Incorrect. Correct answer: ${
                                currentQuestion.options[
                                    currentQuestion.correctAnswer
                                ]
                            }"
                        },
                        color = if (correct) {
                            MaterialTheme.colorScheme.primary
                        } else {
                            MaterialTheme.colorScheme.error
                        },
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(currentQuestion.explanation)

                    Spacer(modifier = Modifier.height(16.dp))

                    Button(
                        onClick = {
                            if (questionIndex < questions.lastIndex) {
                                questionIndex++
                                selectedAnswer = -1
                                answerChecked = false
                            } else {
                                quizFinished = true
                            }
                        }
                    ) {
                        Text(
                            if (questionIndex == questions.lastIndex) {
                                "See Results"
                            } else {
                                "Next Question"
                            }
                        )
                    }
                } else {
                    Spacer(modifier = Modifier.height(12.dp))

                    Button(
                        onClick = {
                            if (selectedAnswer != -1) {
                                if (
                                    selectedAnswer ==
                                    currentQuestion.correctAnswer
                                ) {
                                    score++
                                }

                                answerChecked = true
                            }
                        },
                        enabled = selectedAnswer != -1
                    ) {
                        Text("Check Answer")
                    }
                }
            }
        }
    }
}
