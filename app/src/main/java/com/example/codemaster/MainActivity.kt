package com.example.codemaster

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import com.example.codemaster.data.repository.QuizRepository
import com.example.codemaster.ui.screens.HomeScreen
import com.example.codemaster.ui.screens.QuizScreen
import com.example.codemaster.ui.screens.ResultScreen
import android.content.Context
import androidx.compose.ui.platform.LocalContext
import androidx.compose.runtime.LaunchedEffect
import com.example.codemaster.data.model.QuizQuestion
import android.content.Intent

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            CodeMasterApp()
        }
    }
}

@Composable
fun CodeMasterApp() {
    var currentScreen by remember { mutableStateOf("home") }
    var selectedCategory by remember { mutableStateOf("Mixed") }
    var selectedDifficulty by remember { mutableStateOf("Easy") }
    var questionIndex by remember { mutableIntStateOf(0) }
    var selectedAnswer by remember { mutableIntStateOf(-1) }
    var answerChecked by remember { mutableStateOf(false) }
    var score by remember { mutableIntStateOf(0) }
    var incorrectQuestions by remember {
        mutableStateOf<List<QuizQuestion>>(emptyList())
    }
    var noQuestionsMessage by remember { mutableStateOf(false) }
    val context = LocalContext.current
    var isReviewingIncorrect by remember {
        mutableStateOf(false)
    }

    var reviewQuestionIndex by remember {
        mutableIntStateOf(0)
    }

    var reviewScore by remember {
        mutableIntStateOf(0)
    }

    val preferences = remember(context) {
        context.getSharedPreferences(
            "codemaster_prefs",
            Context.MODE_PRIVATE
        )
    }

    var highScorePercent by remember {
        mutableIntStateOf(0)
    }

    LaunchedEffect(selectedCategory, selectedDifficulty) {
        highScorePercent = preferences.getInt(
            "high_score_${selectedCategory}_${selectedDifficulty}",
            0
        )
    }

    val activeQuestions = QuizRepository.questions.filter { question ->
        (selectedCategory == "Mixed" ||
                question.category == selectedCategory) &&
                question.difficulty == selectedDifficulty
    }

    val questionsToShow = if (isReviewingIncorrect) {
        incorrectQuestions
    } else {
        activeQuestions
    }

    val currentQuestion = questionsToShow.getOrNull(
        if (isReviewingIncorrect) reviewQuestionIndex else questionIndex
    )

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

                onStartQuiz = {
                    val matchingQuestions = QuizRepository.questions.filter { question ->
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
                        noQuestionsMessage = false
                        currentScreen = "quiz"
                    } else {
                        noQuestionsMessage = true
                    }
                },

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

                    onAnswerSelected = { answer ->
                        selectedAnswer = answer
                    },

                    onCheckAnswer = {
                        if (!answerChecked && currentQuestion != null) {
                            if (selectedAnswer == currentQuestion.correctAnswer) {
                                if (isReviewingIncorrect) {
                                    reviewScore++
                                } else {
                                    score++
                                }
                            } else if (!isReviewingIncorrect) {
                                incorrectQuestions = incorrectQuestions + currentQuestion
                            }

                            answerChecked = true
                        }
                    },

                    onNextQuestion = {
                        if (isReviewingIncorrect) {
                            // Move to the next question in the review
                            if (reviewQuestionIndex < incorrectQuestions.lastIndex) {
                                reviewQuestionIndex++
                                selectedAnswer = -1
                                answerChecked = false
                            } else {
                                // Finish the review and return to results
                                isReviewingIncorrect = false
                                reviewQuestionIndex = 0
                                selectedAnswer = -1
                                answerChecked = false
                                currentScreen = "result"
                            }
                        } else {
                            // Normal quiz navigation
                            if (questionIndex < activeQuestions.lastIndex) {
                                questionIndex++
                                selectedAnswer = -1
                                answerChecked = false
                            } else {
                                // Save the normal quiz high score
                                val finalPercentage =
                                    if (activeQuestions.isNotEmpty()) {
                                        score * 100 / activeQuestions.size
                                    } else {
                                        0
                                    }

                                val highScoreKey =
                                    "high_score_${selectedCategory}_${selectedDifficulty}"

                                val savedHighScore = preferences.getInt(highScoreKey, 0)

                                if (finalPercentage > savedHighScore) {
                                    preferences.edit()
                                        .putInt(highScoreKey, finalPercentage)
                                        .apply()
                                }

                                highScorePercent = maxOf(savedHighScore, finalPercentage)
                                currentScreen = "result"
                            }
                        }
                    },
                )
            } else {
                ResultScreen(
                    score = 0,
                    totalQuestions = 0,
                    highScorePercent = highScorePercent,
                    incorrectCount = incorrectQuestions.size,

                    onReviewIncorrect = {
                        isReviewingIncorrect = true
                        reviewQuestionIndex = 0
                        reviewScore = 0
                        selectedAnswer = -1
                        answerChecked = false
                        currentScreen = "quiz"
                    },

                    onPlayAgain = {
                        isReviewingIncorrect = false
                        questionIndex = 0
                        selectedAnswer = -1
                        answerChecked = false
                        score = 0
                        incorrectQuestions = emptyList()
                        currentScreen = "quiz"
                    },

                    onGoHome = {
                        isReviewingIncorrect = false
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

                onReviewIncorrect = {
                    isReviewingIncorrect = true
                    reviewQuestionIndex = 0
                    reviewScore = 0
                    selectedAnswer = -1
                    answerChecked = false
                    currentScreen = "quiz"
                },

                onPlayAgain = {
                    isReviewingIncorrect = false
                    questionIndex = 0
                    selectedAnswer = -1
                    answerChecked = false
                    score = 0
                    incorrectQuestions = emptyList()
                    currentScreen = "quiz"
                },

                onGoHome = {
                    isReviewingIncorrect = false
                    currentScreen = "home"
                }
            )
        }
    }
}
