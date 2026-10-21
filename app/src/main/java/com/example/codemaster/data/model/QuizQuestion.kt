package com.example.codemaster.data.model

/**
 * Represents one question in the CodeMaster quiz.
 *
 * Stores the question text, answer options, correct answer,
 * explanation, category, and difficulty level.
 */
data class QuizQuestion(
    // The text displayed to the user.
    val question: String,

    // The list of possible answers.
    val options: List<String>,

    // The index of the correct answer in the options list.
    // Indexing starts at 0, so the first option is index 0.
    val correctAnswer: Int,

    // Explanation displayed after the user checks their answer.
    val explanation: String,

    // The programming category, such as Kotlin or Java.
    val category: String,

    // The difficulty level: Easy, Medium, or Hard.
    val difficulty: String
)
