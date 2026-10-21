package com.example.codemaster.data.repository

import com.example.codemaster.data.model.QuizQuestion
/**
 * Stores the quiz questions, categories, and difficulty levels
 * used by the CodeMaster application.
 */
object QuizRepository {

    // Questions include the text, answer options, correct answer,
    // explanation, category, and difficulty level.
    val questions = listOf(
        QuizQuestion(
            "Which keyword declares a read-only variable in Kotlin?",
            listOf("var", "val", "fun", "class"), 1,
            "val declares a reference that cannot be reassigned.",
            "Kotlin", "Easy"
        ),
        QuizQuestion(
            "Which keyword declares a function in Kotlin?",
            listOf("func", "function", "fun", "def"), 2,
            "Kotlin uses fun to declare a function.",
            "Kotlin", "Easy"
        ),
        QuizQuestion(
            "Which type stores true or false?",
            listOf("String", "Int", "Boolean", "Double"), 2,
            "Boolean stores either true or false.",
            "Kotlin", "Easy"
        ),
        QuizQuestion(
            "What does a nullable type allow in Kotlin?",
            listOf("Only numbers", "A null value", "Only text", "No values"),
            1,
            "A nullable type can hold null, usually indicated by ?.",
            "Kotlin", "Medium"
        ),
        QuizQuestion(
            "Which function transforms each item in a Kotlin list?",
            listOf("filter", "map", "find", "count"), 1,
            "map transforms each item and returns a new list.",
            "Kotlin", "Medium"
        ),
        QuizQuestion(
            "What does the !! operator do in Kotlin?",
            listOf(
                "Checks equality",
                "Declares a variable",
                "Asserts a non-null value",
                "Creates a loop"
            ), 2,
            "!! asserts that a value is not null and can throw an exception if it is.",
            "Kotlin", "Hard"
        ),
        QuizQuestion(
            "Which keyword creates a class in Java?",
            listOf("define", "class", "newclass", "object"), 1,
            "Java uses the class keyword to define a class.",
            "Java", "Easy"
        ),
        QuizQuestion(
            "Which symbol ends most Java statements?",
            listOf(".", ":", ";", ","), 2,
            "Most Java statements end with a semicolon.",
            "Java", "Easy"
        ),
        QuizQuestion(
            "Which keyword inherits a class in Java?",
            listOf("implements", "extends", "inherits", "super"), 1,
            "extends is used when a Java class inherits another class.",
            "Java", "Medium"
        ),
        QuizQuestion(
            "Which Java collection does not allow duplicate elements?",
            listOf("List", "ArrayList", "Set", "Array"), 2,
            "A Set stores unique elements.",
            "Java", "Medium"
        ),
        QuizQuestion(
            "What does method overloading mean in Java?",
            listOf(
                "Deleting methods",
                "Same method name with different parameters",
                "Making a method private",
                "Calling a method twice"
            ), 1,
            "Overloaded methods share a name but have different parameter lists.",
            "Java", "Hard"
        ),
        QuizQuestion(
            "Which HTML tag creates a hyperlink?",
            listOf("<link>", "<a>", "<href>", "<url>"), 1,
            "The a tag creates a hyperlink using its href attribute.",
            "HTML & CSS", "Easy"
        ),
        QuizQuestion(
            "Which CSS property changes text colour?",
            listOf("font-style", "background", "color", "text-size"), 2,
            "The color property changes the foreground text colour.",
            "HTML & CSS", "Easy"
        ),
        QuizQuestion(
            "Which HTML attribute provides an image description?",
            listOf("src", "href", "alt", "title-only"), 2,
            "The alt attribute provides alternative text for an image.",
            "HTML & CSS", "Medium"
        ),
        QuizQuestion(
            "Which CSS layout system is designed for two-dimensional layouts?",
            listOf("Float", "CSS Grid", "Inline", "Text flow"), 1,
            "CSS Grid handles rows and columns.",
            "HTML & CSS", "Medium"
        ),
        QuizQuestion(
            "What does CSS specificity help determine?",
            listOf(
                "HTML file size",
                "Which CSS rule takes precedence",
                "Image resolution",
                "Page loading speed"
            ), 1,
            "Specificity helps determine which competing CSS declaration applies.",
            "HTML & CSS", "Hard"
        )
    )

    // Categories available for filtering quiz questions.
    val categories = listOf("Mixed", "Kotlin", "Java", "HTML & CSS")

    // Difficulty levels available to the user.
    val difficulties = listOf("Easy", "Medium", "Hard")
}
