# CodeMaster-DLBCSEMSE02

## 1. Project Overview

CodeMaster is an Android programming quiz application developed for the DLBCSEMSE02 Mobile Software Engineering II assignment.

The application helps users practise programming concepts through interactive multiple-choice quizzes. Users can select a programming category and difficulty level, answer questions, receive feedback, view explanations, track their scores, and review incorrect answers.

## 2. Features

- **Quiz categories:** Mixed, Kotlin, Java, and HTML & CSS.
- **Difficulty levels:** Easy, Medium, and Hard.
- **Interactive questions:** Answer multiple-choice programming questions.
- **Answer feedback:** Identify correct and incorrect answers.
- **Explanations:** Read explanations after checking an answer.
- **Score tracking:** View the score and percentage achieved.
- **Personal best:** Save high scores for each category and difficulty level.
- **Incorrect-answer review:** Practise questions answered incorrectly.
- **About screen:** View information about the application.

## 3. Technologies Used

- **Programming language:** Kotlin
- **Platform:** Android
- **User interface:** Jetpack Compose
- **Design system:** Material Design 3
- **Local storage:** SharedPreferences for high scores
- **Testing:** JUnit
- **Development environment:** Android Studio
- **Version control:** Git and GitHub

## 4. Application Structure

The application separates its main responsibilities into different files.

| File                    | Responsibility                                                                             |
| ----------------------- | ------------------------------------------------------------------------------------------ |
| `MainActivity.kt`       | Manages quiz navigation, progress, scoring, and high-score tracking.                       |
| `AboutActivity.kt`      | Displays information about the application.                                                |
| `QuizQuestion.kt`       | Defines the data structure for a quiz question.                                            |
| `QuizRepository.kt`     | Stores quiz questions, categories, and difficulty levels.                                  |
| `HomeScreen.kt`         | Displays category and difficulty selection.                                                |
| `QuizScreen.kt`         | Displays questions, answer options, feedback, and explanations.                            |
| `ResultScreen.kt`       | Displays results and provides options to replay, return home, or review incorrect answers. |
| `QuizRepositoryTest.kt` | Tests the quiz repository data and question structure.                                     |

## 5. Requirements

To build and run the project, you need:

- Android Studio.
- A compatible Java Development Kit (JDK), as configured for the project.
- The Android SDK version required by the project.
- An Android emulator or a physical Android device.
- Git, if you want to clone the repository.

## 6. Installation and Setup

1. Clone the GitHub repository or download the project source code.
2. Open Android Studio.
3. Select **Open** and choose the project folder.
4. Allow Gradle to synchronise and download the required dependencies.
5. Connect an Android device or start an emulator.
6. Select the `app` run configuration.
7. Click **Run** to install and launch CodeMaster.

## 7. Running Unit Tests

The project includes unit tests for the quiz repository.

To run the tests in Android Studio:

1. Open the `QuizRepositoryTest.kt` file.
2. Right-click the test class.
3. Select **Run 'QuizRepositoryTest'**.

Alternatively, run the following command from the project root in a terminal:

**Windows Command Prompt:**

```bat
gradlew.bat testDebugUnitTest --tests "com.example.codemaster.QuizRepositoryTest"
```

**PowerShell:**

```powershell
.\gradlew.bat testDebugUnitTest --tests "com.example.codemaster.QuizRepositoryTest"
```

A successful test run should report `BUILD SUCCESSFUL`.

## 8. Data Storage

CodeMaster uses SharedPreferences to save the user's personal best percentage for each selected quiz category and difficulty level.

The quiz questions are stored locally in `QuizRepository.kt`. The application does not require a remote database or an internet connection for its core quiz functionality.

## 9. Future Improvements

Possible future improvements include:

- Adding more programming questions and categories.
- Introducing a larger question bank and randomised quizzes.
- Improving accessibility and support for different screen sizes.
- Adding additional automated tests for scoring and navigation.
- Introducing a database for managing a larger question collection.
- Adding optional progress history and statistics.

## 10. Author and Repository

**Author:** Juan Louis Steyn

**Module:** DLBCSEMSE02 – Mobile Software Engineering II

**GitHub Repository:** https://github.com/BlackJack0p/CodeMaster-DLBCSEMSE02
