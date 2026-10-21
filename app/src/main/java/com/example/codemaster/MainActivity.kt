package com.example.codemaster

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import com.example.codemaster.data.model.QuizQuestion
import com.example.codemaster.data.repository.QuizRepository
import com.example.codemaster.ui.screens.HomeScreen
import com.example.codemaster.ui.screens.QuizScreen
import com.example.codemaster.ui.screens.ResultScreen
import com.example.codemaster.ui.theme.CodeMasterTheme

/**
 * Main entry point of CodeMaster.
 * Applies the shared theme and displays the application.
 */
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            CodeMasterTheme {
                CodeMasterApp()
            }
        }
    }
}

/**
 * Controls screen navigation, quiz progress, answer checking,
 * scoring, incorrect-answer review, and high-score tracking.
 */
@Composable
fun CodeMasterApp() {

    // Tracks the currently displayed screen.
    var currentScreen by remember { mutableStateOf("home") }

    // Stores the selected category and difficulty.
    var selectedCategory by remember { mutableStateOf("Mixed") }
    var selectedDifficulty by remember { mutableStateOf("Easy") }

    // Tracks normal quiz progress.
    var questionIndex by remember { mutableIntStateOf(0) }
    var selectedAnswer by remember { mutableIntStateOf(-1) }
    var answerChecked by remember { mutableStateOf(false) }
    var score by remember { mutableIntStateOf(0) }

    // Stores incorrectly answered questions.
    var incorrectQuestions by remember {
        mutableStateOf<List<QuizQuestion>>(emptyList())
    }

    var noQuestionsMessage by remember { mutableStateOf(false) }

    // Provides access to Android context and AboutActivity.
    val context = LocalContext.current

    // Tracks incorrect-answer review progress.
    var isReviewingIncorrect by remember { mutableStateOf(false) }
    var reviewQuestionIndex by remember { mutableIntStateOf(0) }
    var reviewScore by remember { mutableIntStateOf(0) }
    var showingReviewResults by remember { mutableStateOf(false) }

    // Stores personal-best scores between app sessions.
    val preferences = remember(context) {
        context.getSharedPreferences(
            "codemaster_prefs",
            Context.MODE_PRIVATE
        )
    }

    var highScorePercent by remember { mutableIntStateOf(0) }

    // Loads the personal best for the selected quiz.
    LaunchedEffect(selectedCategory, selectedDifficulty) {
        highScorePercent = preferences.getInt(
            "high_score_${selectedCategory}_${selectedDifficulty}",
            0
        )
    }

    // Filters questions by category and difficulty.
    val activeQuestions = QuizRepository.questions.filter { question ->
        (selectedCategory == "Mixed" ||
                question.category == selectedCategory) &&
                question.difficulty == selectedDifficulty
    }

    // Uses incorrect questions during review.
    val questionsToShow = if (isReviewingIncorrect) {
        incorrectQuestions
    } else {
        activeQuestions
    }

    // Safely retrieves the current question.
    val currentQuestion = questionsToShow.getOrNull(
        if (isReviewingIncorrect) {
            reviewQuestionIndex
        } else {
            questionIndex
        }
    )

    // Displays the appropriate screen.
    when (currentScreen) {

        "home" -> {
            HomeScreen(
                categories = QuizRepository.categories,
                difficulties = QuizRepository.difficulties,
                selectedCategory = selectedCategory,
                selectedDifficulty = selectedDifficulty,
                onCategorySelected = { selectedCategory = it },
                onDifficultySelected = { selectedDifficulty = it },
                noQuestionsMessage = noQuestionsMessage,

                // Starts a new quiz.
                onStartQuiz = {
                    val matchingQuestions = QuizRepository.questions.filter {
                            question ->
                        (selectedCategory == "Mixed" ||
                                question.category == selectedCategory) &&
                                question.difficulty == selectedDifficulty
                    }

                    if (matchingQuestions.isNotEmpty()) {
                        questionIndex = 0
                        selectedAnswer = -1
                        answerChecked = false
                        score = 0
                        incorrectQuestions = emptyList()
                        isReviewingIncorrect = false
                        reviewQuestionIndex = 0
                        reviewScore = 0
                        showingReviewResults = false
                        noQuestionsMessage = false
                        currentScreen = "quiz"
                    } else {
                        noQuestionsMessage = true
                    }
                },

                // Opens the separate About screen.
                onAboutClick = {
                    val intent = Intent(context, AboutActivity::class.java)
                    context.startActivity(intent)
                }
            )
        }

        "quiz" -> {
            if (currentQuestion != null) {
                QuizScreen(
                    question = currentQuestion,
                    questionNumber = if (isReviewingIncorrect) {
                        reviewQuestionIndex + 1
                    } else {
                        questionIndex + 1
                    },
                    totalQuestions = questionsToShow.size,
                    selectedAnswer = selectedAnswer,
                    answerChecked = answerChecked,

                    // Records the selected answer.
                    onAnswerSelected = { answer ->
                        selectedAnswer = answer
                    },

                    // Checks the answer and updates the correct score.
                    onCheckAnswer = {
                        if (!answerChecked) {
                            if (selectedAnswer == currentQuestion.correctAnswer) {
                                if (isReviewingIncorrect) {
                                    reviewScore++
                                } else {
                                    score++
                                }
                            } else if (!isReviewingIncorrect) {
                                incorrectQuestions =
                                    incorrectQuestions + currentQuestion
                            }

                            answerChecked = true
                        }
                    },

                    // Advances the review or normal quiz.
                    onNextQuestion = {
                        if (isReviewingIncorrect) {

                            if (reviewQuestionIndex < incorrectQuestions.lastIndex) {
                                reviewQuestionIndex++
                                selectedAnswer = -1
                                answerChecked = false
                            } else {
                                // Finishes review and displays review results.
                                isReviewingIncorrect = false
                                showingReviewResults = true
                                reviewQuestionIndex = 0
                                selectedAnswer = -1
                                answerChecked = false
                                currentScreen = "result"
                            }

                        } else {

                            if (questionIndex < activeQuestions.lastIndex) {
                                questionIndex++
                                selectedAnswer = -1
                                answerChecked = false
                            } else {
                                // Calculates the final quiz percentage.
                                val finalPercentage =
                                    if (activeQuestions.isNotEmpty()) {
                                        score * 100 / activeQuestions.size
                                    } else {
                                        0
                                    }

                                // Saves a new personal best if achieved.
                                val highScoreKey =
                                    "high_score_${selectedCategory}_${selectedDifficulty}"

                                val savedHighScore = preferences.getInt(
                                    highScoreKey,
                                    0
                                )

                                if (finalPercentage > savedHighScore) {
                                    preferences.edit()
                                        .putInt(highScoreKey, finalPercentage)
                                        .apply()
                                }

                                highScorePercent = maxOf(
                                    savedHighScore,
                                    finalPercentage
                                )

                                showingReviewResults = false
                                currentScreen = "result"
                            }
                        }
                    }
                )
            } else {
                // Handles an empty question list safely.
                ResultScreen(
                    score = 0,
                    totalQuestions = 0,
                    highScorePercent = highScorePercent,
                    incorrectCount = incorrectQuestions.size,

                    onReviewIncorrect = {
                        if (incorrectQuestions.isNotEmpty()) {
                            isReviewingIncorrect = true
                            showingReviewResults = false
                            reviewQuestionIndex = 0
                            reviewScore = 0
                            selectedAnswer = -1
                            answerChecked = false
                            currentScreen = "quiz"
                        }
                    },

                    onPlayAgain = {
                        isReviewingIncorrect = false
                        showingReviewResults = false
                        reviewScore = 0
                        questionIndex = 0
                        selectedAnswer = -1
                        answerChecked = false
                        score = 0
                        incorrectQuestions = emptyList()
                        currentScreen = "quiz"
                    },

                    onGoHome = {
                        isReviewingIncorrect = false
                        showingReviewResults = false
                        currentScreen = "home"
                    }
                )
            }
        }

        "result" -> {
            ResultScreen(
                score = score,
                totalQuestions = activeQuestions.size,
                highScorePercent = highScorePercent,
                incorrectCount = incorrectQuestions.size,

                // Displays review performance separately.
                reviewScore = reviewScore,
                reviewTotalQuestions = incorrectQuestions.size,
                showReviewResults = showingReviewResults,

                // Starts reviewing incorrect answers.
                onReviewIncorrect = {
                    isReviewingIncorrect = true
                    showingReviewResults = false
                    reviewQuestionIndex = 0
                    reviewScore = 0
                    selectedAnswer = -1
                    answerChecked = false
                    currentScreen = "quiz"
                },

                // Resets state for another quiz attempt.
                onPlayAgain = {
                    isReviewingIncorrect = false
                    showingReviewResults = false
                    reviewScore = 0
                    questionIndex = 0
                    selectedAnswer = -1
                    answerChecked = false
                    score = 0
                    incorrectQuestions = emptyList()
                    currentScreen = "quiz"
                },

                // Returns to the home screen.
                onGoHome = {
                    isReviewingIncorrect = false
                    showingReviewResults = false
                    currentScreen = "home"
                }
            )
        }
    }
}
