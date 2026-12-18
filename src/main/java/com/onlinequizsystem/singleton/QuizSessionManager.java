
package com.onlinequizsystem.singleton;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.onlinequizsystem.Decorator.QuestionOrder;
import com.onlinequizsystem.Decorator.BasicQuestionOrder;
import com.onlinequizsystem.Decorator.ShuffleQuestionsDecorator;

public class QuizSessionManager {

    // ================= SINGLETON =================

    private static final QuizSessionManager instance =
            new QuizSessionManager();

    private QuizSessionManager() {
    }

    public static QuizSessionManager getInstance() {
        return instance;
    }

    // ================= SESSION DATA =================

    private int studentId;
    private int quizId;
    private String quizTitle;

    private int secondsLeft;
    private int currentIndex;

    private final List<QuizQuestion> questions =
            new ArrayList<>();

    private final Map<Integer, StudentAnswer> answers =
            new HashMap<>();

    // ================= START QUIZ =================

    public void startSession(
        Connection con,
        int studentId,
        int quizId) throws SQLException {

    // 1. Validate database connection
    if (con == null || con.isClosed()) {
        throw new SQLException(
                "Database connection is not available."
        );
    }

    // 2. Validate IDs
    if (studentId <= 0 || quizId <= 0) {
        throw new SQLException(
                "Invalid student ID or quiz ID."
        );
    }

    // 3. Prevent starting another active quiz
    if (isSessionActive()) {
        throw new SQLException(
                "Another quiz session is already active."
        );
    }

    clearSession();

    try {

        this.studentId = studentId;
        this.quizId = quizId;

        // 4. Load quiz information
        String quizSql =
                "SELECT Title, Duration "
                + "FROM Quizzes "
                + "WHERE Quiz_id = ?";

        try (PreparedStatement st =
                con.prepareStatement(quizSql)) {

            st.setInt(1, quizId);

            try (ResultSet rs = st.executeQuery()) {

                if (!rs.next()) {
                    throw new SQLException("Quiz not found.");
                }

                quizTitle = rs.getString("Title");

                int duration = rs.getInt("Duration");

                if (duration <= 0) {
                    throw new SQLException(
                            "Invalid quiz duration."
                    );
                }

                // Duration is stored in minutes
                secondsLeft = duration * 60;
            }
        }

        // 5. Load quiz questions
        String questionSql =
                "SELECT Question_id, Question_text, "
                + "Question_type, Marks, Correct_answer "
                + "FROM Questions "
                + "WHERE Quiz_id = ? "
                + "ORDER BY Question_id";

        try (PreparedStatement st =
                con.prepareStatement(questionSql)) {

            st.setInt(1, quizId);

            try (ResultSet rs = st.executeQuery()) {

                while (rs.next()) {

                    QuizQuestion question = new QuizQuestion();

                    question.setQuestionId(
                            rs.getInt("Question_id")
                    );

                    question.setQuestionText(
                            rs.getString("Question_text")
                    );

                    question.setQuestionType(
                            rs.getString("Question_type")
                    );

                    question.setMarks(
                            rs.getInt("Marks")
                    );

                    question.setCorrectAnswer(
                            rs.getString("Correct_answer")
                    );

                    // Load options for this question
                    loadOptions(con, question);

                    questions.add(question);
                }
            }
        }

       
        // 6. Check if quiz contains questions
if (questions.isEmpty()) {
    throw new SQLException(
            "This quiz has no questions."
    );
}

// 7. Apply Decorator Pattern to shuffle questions

// Store questions using their original IDs
Map<Integer, QuizQuestion> questionsMap = new HashMap<>();
List<Integer> questionIds = new ArrayList<>();

for (QuizQuestion question : questions) {
    questionsMap.put(question.getQuestionId(), question);
    questionIds.add(question.getQuestionId());
}

// Start with the basic question order
QuestionOrder questionOrder = new BasicQuestionOrder();

// Decorate it with the shuffle behavior
questionOrder = new ShuffleQuestionsDecorator(questionOrder);

// Get the shuffled question IDs
List<Integer> shuffledIds = questionOrder.arrange(questionIds);

// Rebuild the questions list using the shuffled IDs
List<QuizQuestion> shuffledQuestions = new ArrayList<>();

for (Integer id : shuffledIds) {
    QuizQuestion question = questionsMap.get(id);

    if (question != null) {
        shuffledQuestions.add(question);
    }
}

// Replace the original questions order
questions.clear();
questions.addAll(shuffledQuestions);

// 8. Start from first question
currentIndex = 0;

        

    } catch (SQLException | RuntimeException e) {

        // Clear incomplete session if anything goes wrong
        clearSession();

        if (e instanceof SQLException) {
            throw (SQLException) e;
        }

        throw new SQLException(
                "Failed to start quiz session.",
                e
        );
    }
}

    // ================= LOAD OPTIONS =================

    private void loadOptions(
            Connection con,
            QuizQuestion question) throws SQLException {

        String sql =
                "SELECT Option_id, Option_text "
                + "FROM Options "
                + "WHERE Question_id = ? "
                + "ORDER BY Option_id";

        try (PreparedStatement st = con.prepareStatement(sql)) {

            st.setInt(1, question.getQuestionId());

            try (ResultSet rs = st.executeQuery()) {

                while (rs.next()) {

                    QuizOption option = new QuizOption();

                    option.setOptionId(
                            rs.getInt("Option_id"));

                    option.setOptionText(
                            rs.getString("Option_text"));

                    question.getOptions().add(option);
                }
            }
        }
    }

    // ================= QUESTIONS NAVIGATION =================

    public QuizQuestion getCurrentQuestion() {

        if (questions.isEmpty()
                || currentIndex < 0
                || currentIndex >= questions.size()) {

            return null;
        }

        return questions.get(currentIndex);
    }
    
    public String getCurrentQuestionType() {

    QuizQuestion question = getCurrentQuestion();

    if (question == null || question.getQuestionType() == null) {
        return "unknown";
    }

    String type = question.getQuestionType()
            .trim()
            .toLowerCase(java.util.Locale.ENGLISH)
            .replace("_", "")
            .replace("-", "")
            .replace("/", "")
            .replace(" ", "");

    if (type.equals("mcq")
            || type.equals("multiplechoice")
            || type.equals("multiplechoicequestion")) {
        return "mcq";
    }

    if (type.equals("truefalse")
            || type.equals("trueorfalse")
            || type.equals("truefalsequestion")) {
        return "truefalse";
    }

    if (type.equals("shortanswer")
            || type.equals("essay")
            || type.equals("shortanswerquestion")) {
        return "short";
    }

    return "unknown";
}

    public boolean nextQuestion() {

        if (currentIndex < questions.size() - 1) {
            currentIndex++;
            return true;
        }

        return false;
    }

    public boolean previousQuestion() {

        if (currentIndex > 0) {
            currentIndex--;
            return true;
        }

        return false;
    }

    public void setCurrentIndex(int index) {

        if (index >= 0 && index < questions.size()) {
            currentIndex = index;
        }
    }

    public int getCurrentIndex() {
        return currentIndex;
    }

    public int getTotalQuestions() {
        return questions.size();
    }

    public List<QuizQuestion> getQuestions() {
        return questions;
    }

    // ================= SAVE STUDENT ANSWERS =================

    public void saveSelectedOption(int questionId, int optionId) {

        // Remove the answer if no option is selected
        if (optionId <= 0) {
            answers.remove(questionId);
            return;
        }

        StudentAnswer answer = answers.computeIfAbsent(
                questionId,
                id -> new StudentAnswer()
        );

        answer.setSelectedOptionId(optionId);
        answer.setAnswerText(null);
    }

    public void saveTextAnswer(int questionId, String text) {

        // Remove empty text answers
        if (text == null || text.trim().isEmpty()) {
            answers.remove(questionId);
            return;
        }

        StudentAnswer answer = answers.computeIfAbsent(
                questionId,
                id -> new StudentAnswer()
        );

        answer.setAnswerText(text.trim());
        answer.setSelectedOptionId(null);
    }

    public StudentAnswer getAnswer(int questionId) {
        return answers.get(questionId);
    }

    public Map<Integer, StudentAnswer> getAnswers() {
        return answers;
    }

    // ================= TIMER =================

    public int getSecondsLeft() {
        return secondsLeft;
    }

    public void setSecondsLeft(int secondsLeft) {
        this.secondsLeft = Math.max(0, secondsLeft);
    }

    public void decreaseTime() {

        if (secondsLeft > 0) {
            secondsLeft--;
        }
    }

    // ================= SESSION INFORMATION =================

    public int getStudentId() {
        return studentId;
    }

    public int getQuizId() {
        return quizId;
    }

    public String getQuizTitle() {
        return quizTitle;
    }

    public boolean isLastQuestion() {
        return !questions.isEmpty()
                && currentIndex == questions.size() - 1;
    }

    public boolean isSessionActive() {
        return quizId > 0 && !questions.isEmpty();
    }

    // ================= CLEAR SESSION =================

    public void clearSession() {

        studentId = 0;
        quizId = 0;
        quizTitle = null;

        secondsLeft = 0;
        currentIndex = 0;

        questions.clear();
        answers.clear();
    }

    // ================= QUESTION CLASS =================

    public static class QuizQuestion {

        private int questionId;
        private String questionText;
        private String questionType;
        private int marks;
        private String correctAnswer;

        private final List<QuizOption> options =
                new ArrayList<>();

        public int getQuestionId() {
            return questionId;
        }

        public void setQuestionId(int questionId) {
            this.questionId = questionId;
        }

        public String getQuestionText() {
            return questionText;
        }

        public void setQuestionText(String questionText) {
            this.questionText = questionText;
        }

        public String getQuestionType() {
            return questionType;
        }

        public void setQuestionType(String questionType) {
            this.questionType = questionType;
        }

        public int getMarks() {
            return marks;
        }

        public void setMarks(int marks) {
            this.marks = marks;
        }

        public String getCorrectAnswer() {
            return correctAnswer;
        }

        public void setCorrectAnswer(String correctAnswer) {
            this.correctAnswer = correctAnswer;
        }

        public List<QuizOption> getOptions() {
            return options;
        }
    }

    // ================= OPTION CLASS =================

    public static class QuizOption {

        private int optionId;
        private String optionText;

        public int getOptionId() {
            return optionId;
        }

        public void setOptionId(int optionId) {
            this.optionId = optionId;
        }

        public String getOptionText() {
            return optionText;
        }

        public void setOptionText(String optionText) {
            this.optionText = optionText;
        }
    }

    // ================= STUDENT ANSWER CLASS =================

    public static class StudentAnswer {

        private Integer selectedOptionId;
        private String answerText;

        public Integer getSelectedOptionId() {
            return selectedOptionId;
        }

        public void setSelectedOptionId(Integer selectedOptionId) {
            this.selectedOptionId = selectedOptionId;
        }

        public String getAnswerText() {
            return answerText;
        }

        public void setAnswerText(String answerText) {
            this.answerText = answerText;
        }
    }
    
    public void resetProgress() {
    currentIndex = 0;
}
}
