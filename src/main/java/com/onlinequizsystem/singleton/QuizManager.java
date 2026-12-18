
package com.onlinequizsystem.singleton;

import java.sql.Connection;
import java.sql.SQLException;

public class QuizManager {

    // The only instance of QuizManager
    private static final QuizManager instance = new QuizManager();

    // Current quiz information
    private int currentQuizId;
    private String currentQuizTitle;
    private int currentQuestionIndex;
    private int totalQuestions;

    private boolean quizActive;

    // Private constructor prevents creating other instances
    private QuizManager() {
        resetData();
    }

    // Get the single instance
    public static QuizManager getInstance() {
        return instance;
    }

    // Register a quiz after the teacher successfully creates and saves it
    public void registerCreatedQuiz(int quizId, String title) {

        if (quizId <= 0) {
            throw new IllegalArgumentException("Invalid quiz ID.");
        }

        currentQuizId = quizId;
        currentQuizTitle = title;
        currentQuestionIndex = 0;
        totalQuestions = 0;
        quizActive = false;
    }

    // Start a quiz for a student
    public void startQuiz(Connection con, int studentId, int quizId)
            throws SQLException {

        if (con == null || con.isClosed()) {
            throw new SQLException("Database connection is unavailable.");
        }

        if (studentId <= 0 || quizId <= 0) {
            throw new SQLException("Invalid student or quiz ID.");
        }

        // Load and initialize the student's quiz session
        QuizSessionManager session = QuizSessionManager.getInstance();

        session.startSession(con, studentId, quizId);

        currentQuizId = quizId;
        currentQuizTitle = session.getQuizTitle();
        currentQuestionIndex = session.getCurrentIndex();
        totalQuestions = session.getTotalQuestions();

        quizActive = true;
    }

    // Move to the next question
    public boolean nextQuestion() {

        if (!quizActive) {
            return false;
        }

        QuizSessionManager session = QuizSessionManager.getInstance();

        boolean moved = session.nextQuestion();

        if (moved) {
            currentQuestionIndex = session.getCurrentIndex();
        }

        return moved;
    }

    // Move to the previous question
    public boolean previousQuestion() {

        if (!quizActive) {
            return false;
        }

        QuizSessionManager session = QuizSessionManager.getInstance();

        boolean moved = session.previousQuestion();

        if (moved) {
            currentQuestionIndex = session.getCurrentIndex();
        }

        return moved;
    }

    // Get current quiz ID
    public int getCurrentQuizId() {
        return currentQuizId;
    }

    // Get current quiz title
    public String getCurrentQuizTitle() {
        return currentQuizTitle;
    }

    // Get current question index
    public int getCurrentQuestionIndex() {
        if (quizActive) {
            currentQuestionIndex =
                    QuizSessionManager.getInstance().getCurrentIndex();
        }

        return currentQuestionIndex;
    }

    // Get total number of questions
    public int getTotalQuestions() {
        return totalQuestions;
    }

    // Calculate quiz progress percentage
    public double getProgress() {

    if (!quizActive || totalQuestions <= 0) {
        return 0;
    }

    currentQuestionIndex =
            QuizSessionManager.getInstance().getCurrentIndex();

    return ((currentQuestionIndex + 1) * 100.0)
            / totalQuestions;
}

    // Check whether a quiz is currently active
    public boolean isQuizActive() {
        return quizActive;
    }

    // Finish the current quiz
    public void finishQuiz() {

        if (quizActive) {
            QuizSessionManager.getInstance().clearSession();
        }

        resetData();
    }

    // Reset quiz information
    public void resetProgress() {

        if (!quizActive) {
            currentQuestionIndex = 0;
            return;
        }

        QuizSessionManager session = QuizSessionManager.getInstance();

        session.resetProgress();
        currentQuestionIndex = session.getCurrentIndex();
    }

    private void resetData() {
        currentQuizId = 0;
        currentQuizTitle = null;
        currentQuestionIndex = 0;
        totalQuestions = 0;
        quizActive = false;
    }
    
}
