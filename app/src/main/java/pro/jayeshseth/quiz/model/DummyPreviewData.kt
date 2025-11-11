package pro.jayeshseth.quiz.model

import pro.jayeshseth.quiz.model.uiModel.QuestionModel
import pro.jayeshseth.quiz.model.uiModel.QuestionsModel
import pro.jayeshseth.quiz.model.uiModel.QuizUIModel

val quizQuestions = listOf(
    QuestionModel(
        id = 1,
        question = "What hidden feature do recent Android versions reveal when you tap the version number multiple times in Settings?",
        options = listOf(
            "Flappy Bird–style game",
            "Virtual pet",
            "Hidden performance menu",
            "System UI tuner"
        ),
        correctOptionIndex = 0
    ),
    QuestionModel(
        id = 2,
        question = "If you were to implement 'shake to undo' in your Android app, what’s the biggest technical challenge you'd face?",
        options = listOf(
            "Detecting accidental shakes",
            "Battery drain due to sensors",
            "Android doesn't allow motion APIs",
            "Undo logic is illegal on Android"
        ),
        correctOptionIndex = 0
    ),
    QuestionModel(
        id = 3,
        question = "Which Android system permission is needed to draw a floating game dashboard overlay on top of all apps?",
        options = listOf(
            "SYSTEM_ALERT_WINDOW",
            "ACCESS_OVERLAY_UI",
            "FOREGROUND_SERVICE",
            "BIND_NOTIFICATION_LISTENER_SERVICE"
        ),
        correctOptionIndex = 0
    ),
    QuestionModel(
        id = 4,
        question = "If your app’s CPU usage is constantly above 90%, what's the most likely user-facing symptom?",
        options = listOf(
            "Janky animations and slow UI",
            "More Google Play reviews",
            "Better battery life",
            "High-resolution screenshots"
        ),
        correctOptionIndex = 0
    ),
    QuestionModel(
        id = 5,
        question = "You added a hidden gesture that unlocks a secret screen in your app. How should users discover it?",
        options = listOf(
            "Let influencers leak it",
            "Add subtle hints in UI",
            "Keep it undocumented forever",
            "Send a notification at midnight"
        ),
        correctOptionIndex = 1
    ),
    QuestionModel(
        id = 6,
        question = "Which gesture is most consistent across both Android and iOS notification systems?",
        options = listOf(
            "Swipe to dismiss",
            "Double tap to expand",
            "Pinch to close",
            "Shake to open"
        ),
        correctOptionIndex = 0
    ),
    QuestionModel(
        id = 7,
        question = "You're building a cross-platform mobile app. What’s the best strategy to handle platform-specific UX features?",
        options = listOf(
            "Respect native behaviors per platform",
            "Force one design for all",
            "Add toggles for users to choose",
            "Ignore iOS, it’s annoying"
        ),
        correctOptionIndex = 0
    ),
    QuestionModel(
        id = 8,
        question = "Which approach best improves cold start time of your Android app?",
        options = listOf(
            "Move logic to background thread after splash",
            "Add more splash screen animations",
            "Force dark mode",
            "Use larger drawables"
        ),
        correctOptionIndex = 0
    ),
    QuestionModel(
        id = 9,
        question = "If a feature relies heavily on sensors (gyroscope, accelerometer), what’s one accessibility concern to keep in mind?",
        options = listOf(
            "Not all users can perform physical gestures",
            "Sensors drain Wi-Fi speed",
            "Apps become less colorful",
            "It won’t run in dark mode"
        ),
        correctOptionIndex = 0
    ),
    QuestionModel(
        id = 10,
        question = "Which Android system option helps developers visualize screen redraws and UI jank during testing?",
        options = listOf(
            "Show GPU overdraw",
            "System WebView debug",
            "Location simulator",
            "Enable dark theme"
        ),
        correctOptionIndex = 0
    )
)

val dummyQuestions = QuestionsModel(
    questions = quizQuestions
)


val dummyUIModel = QuizUIModel(
    currentStreak = 2,
    highestStreak = 3,
    questions = dummyQuestions
)