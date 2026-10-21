package com.example.codemaster

import com.example.codemaster.data.repository.QuizRepository
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class QuizRepositoryTest {

    @Test
    fun questionsListIsNotEmpty() {
        assertFalse(QuizRepository.questions.isEmpty())
    }

    @Test
    fun everyQuestionHasFourOptions() {
        QuizRepository.questions.forEach { question ->
            assertEquals(4, question.options.size)
        }
    }

    @Test
    fun everyCorrectAnswerIndexIsValid() {
        QuizRepository.questions.forEach { question ->
            assertTrue(
                question.correctAnswer in question.options.indices
            )
        }
    }

    @Test
    fun everyQuestionHasAnExplanation() {
        QuizRepository.questions.forEach { question ->
            assertTrue(question.explanation.isNotBlank())
        }
    }

    @Test
    fun categoriesContainAllExpectedOptions() {
        assertTrue(QuizRepository.categories.contains("Mixed"))
        assertTrue(QuizRepository.categories.contains("Kotlin"))
        assertTrue(QuizRepository.categories.contains("Java"))
        assertTrue(QuizRepository.categories.contains("HTML & CSS"))
    }

    @Test
    fun difficultiesContainAllExpectedLevels() {
        assertEquals(
            listOf("Easy", "Medium", "Hard"),
            QuizRepository.difficulties
        )
    }
}
