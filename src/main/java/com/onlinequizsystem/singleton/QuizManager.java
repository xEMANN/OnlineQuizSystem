package com.onlinequizsystem.singleton;

import com.onlinequizsystem.Prototype.Quiz;
import com.onlinequizsystem.Prototype.QuizTemplate;

public class QuizManager {

    private static final QuizManager instance = new QuizManager();

    private QuizTemplate currentQuiz;
    private int currentQuestionIndex;

    private QuizManager() {
    }

    public static QuizManager getInstance() {
        return instance;
    }

    // Create a new quiz by cloning a prototype
    public QuizTemplate createQuiz(Quiz prototype) {
        currentQuiz = (QuizTemplate) prototype.clone();
        currentQuestionIndex = 0;
        return currentQuiz;
    }

    // Start a quiz
    public void startQuiz(QuizTemplate quiz) {
        currentQuiz = quiz;
        currentQuestionIndex = 0;
    }

    // Move to the next question
    public void nextQuestion() {

    if (currentQuiz != null
            && currentQuestionIndex
            < currentQuiz.getQuestions().size() - 1) {

        currentQuestionIndex++;
    }
}

    // Get current question number
    public int getCurrentQuestionIndex() {
        return currentQuestionIndex;
    }

    // Get quiz progress percentage
    public double getProgress() {

    if (currentQuiz == null
            || currentQuiz.getQuestions().isEmpty()) {
        return 0;
    }

    return ((currentQuestionIndex + 1) * 100.0)
            / currentQuiz.getQuestions().size();
}

    public QuizTemplate getCurrentQuiz() {
        return currentQuiz;
    }
}