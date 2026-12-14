package com.onlinequizsystem.gui;

import com.onlinequizsystem.database.DatabaseConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * The data classes the three student pages use (Student, Quiz, QuizManager ...)
 * and the code that reads and writes them in the database.
 */
public class QuizData {

    private QuizData() {
    }
}

enum Role {

    STUDENT("Student"),
    TEACHER("Teacher"),
    ADMIN("Administrator");

    private final String label;

    Role(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}

/**
 * One student account. The admin creates it in the Users table, the student
 * logs in with it, and the student pages read the name, the id and the
 * initials from it.
 */
class Student {

    private final String studentId;
    private final String fullName;
    private String username;
    private String password;
    private final Role role = Role.STUDENT;

    public Student(String studentId, String fullName) {
        this(studentId, fullName, "", "");
    }

    public Student(String studentId, String fullName, String username, String password) {
        this.studentId = studentId;
        this.fullName = fullName;
        this.username = username;
        this.password = password;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getFullName() {
        return fullName;
    }

    public Role getRole() {
        return role;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    /** The first word of the full name, for "Welcome back, ..." in the dashboard. */
    public String getFirstName() {
        if (fullName == null || fullName.trim().isEmpty()) {
            return "";
        }
        String[] words = fullName.trim().split("\\s+");
        return words[0];
    }

    /** The first letter of the first and of the last word, for the small avatar in the top bar. */
    public String getInitials() {
        if (fullName == null || fullName.trim().isEmpty()) {
            return "?";
        }
        String[] words = fullName.trim().split("\\s+");
        String initials = words[0].substring(0, 1).toUpperCase(Locale.ENGLISH);
        if (words.length > 1) {
            initials = initials + words[words.length - 1].substring(0, 1).toUpperCase(Locale.ENGLISH);
        }
        return initials;
    }

    /** The id as a number, or -1 when the id is not a number. */
    public int getStudentIdNumber() {
        try {
            return Integer.parseInt(studentId);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    @Override
    public String toString() {
        return fullName + " (" + studentId + ")";
    }
}

/** The three kinds of question the quiz page can draw. */
enum QuestionType {

    MULTIPLE_CHOICE("Multiple choice"),
    TRUE_FALSE("True / False"),
    SHORT_ANSWER("Short answer");

    private final String label;

    QuestionType(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    /** Reads the Question_type column, for example "True / False" or "Short Answer". */
    static QuestionType from(String text) {
        String value = (text == null) ? "" : text.toLowerCase(Locale.ENGLISH);
        if (value.contains("true") || value.contains("t/f")) {
            return TRUE_FALSE;
        }
        if (value.contains("short") || value.contains("essay")
                || value.contains("text") || value.contains("written")) {
            return SHORT_ANSWER;
        }
        return MULTIPLE_CHOICE;
    }
}

/**
 * One question of a quiz.
 *
 * The answer is kept as text and compared with correctAnswer:
 *   multiple choice : the letter of the choice, "A", "B", ...
 *   true / false    : the word "True" or "False"
 *   short answer    : the text itself, compared without upper / lower case
 *
 * optionIds holds the Option_id of every choice, so the chosen answer can be
 * saved in StudentAnswers.Selected_option_id.
 */
class Question {

    private final String id;
    private final String text;
    private final QuestionType type;
    private final int points;
    private final List<String> choices;
    private final List<Integer> optionIds;
    private final String correctAnswer;

    public Question(String id, String text, QuestionType type, int points,
                    List<String> choices, String correctAnswer) {
        this(id, text, type, points, choices, new ArrayList<Integer>(), correctAnswer);
    }

    Question(String id, String text, QuestionType type, int points, List<String> choices,
             List<Integer> optionIds, String correctAnswer) {
        this.id = id;
        this.text = text;
        this.type = type;
        this.points = points;
        this.choices = (choices == null) ? new ArrayList<String>() : new ArrayList<String>(choices);
        this.optionIds = (optionIds == null) ? new ArrayList<Integer>() : new ArrayList<Integer>(optionIds);
        this.correctAnswer = correctAnswer;
    }

    /** Factory method for a multiple choice question. The correct answer is a letter, "A" for the first choice. */
    public static Question multipleChoice(String id, String text, int points, String correctAnswer, String... choices) {
        List<String> list = new ArrayList<String>();
        for (int i = 0; i < choices.length; i++) {
            list.add(choices[i]);
        }
        return new Question(id, text, QuestionType.MULTIPLE_CHOICE, points, list, correctAnswer);
    }

    /** Factory method for a true / false question. */
    public static Question trueFalse(String id, String text, int points, boolean answerIsTrue) {
        List<String> list = new ArrayList<String>();
        list.add("True");
        list.add("False");
        return new Question(id, text, QuestionType.TRUE_FALSE, points, list, answerIsTrue ? "True" : "False");
    }

    /** Factory method for a short answer question. */
    public static Question shortAnswer(String id, String text, int points, String correctAnswer) {
        return new Question(id, text, QuestionType.SHORT_ANSWER, points, new ArrayList<String>(), correctAnswer);
    }

    /**
     * Factory method for a question that comes from the database.
     * The kind of question is read from the options: no options means a short
     * answer, two options that say True and False mean a true / false question,
     * anything else is multiple choice. correctIndex is the position of the
     * option whose Is_correct is 1, or -1 when the database does not say which
     * option is the right one.
     */
    static Question fromDatabase(String id, String text, String typeText, int points,
                                 List<Integer> optionIds, List<String> choices, int correctIndex) {
        QuestionType type;
        if (choices.isEmpty()) {
            type = QuestionType.SHORT_ANSWER;
        } else if (choices.size() == 2 && isTrueFalse(choices)) {
            type = QuestionType.TRUE_FALSE;
        } else {
            type = QuestionType.MULTIPLE_CHOICE;
        }

        String correct = null;
        if (correctIndex >= 0 && correctIndex < choices.size()) {
            correct = (type == QuestionType.MULTIPLE_CHOICE)
                    ? String.valueOf((char) ('A' + correctIndex))
                    : choices.get(correctIndex);
        }
        return new Question(id, text, type, points, choices, optionIds, correct);
    }

    private static boolean isTrueFalse(List<String> choices) {
        String first = choices.get(0).trim().toLowerCase(Locale.ENGLISH);
        String second = choices.get(1).trim().toLowerCase(Locale.ENGLISH);
        return (first.equals("true") && second.equals("false"))
                || (first.equals("false") && second.equals("true"));
    }

    public String getId() {
        return id;
    }

    public String getText() {
        return text;
    }

    public QuestionType getType() {
        return type;
    }

    public int getPoints() {
        return points;
    }

    public String getCorrectAnswer() {
        return correctAnswer;
    }

    public List<String> getChoices() {
        return Collections.unmodifiableList(choices);
    }

    /** The Option_id of the choice the student picked, or null when there is none. */
    public Integer getOptionIdForAnswer(String answer) {
        if (answer == null || optionIds.isEmpty()) {
            return null;
        }
        String value = answer.trim();
        for (int i = 0; i < choices.size(); i++) {
            if (choices.get(i).equalsIgnoreCase(value)) {
                return optionIds.get(i);
            }
        }
        if (value.length() == 1) {
            int index = Character.toUpperCase(value.charAt(0)) - 'A';
            if (index >= 0 && index < optionIds.size()) {
                return optionIds.get(index);
            }
        }
        return null;
    }

    /** True when the answer the student gave is the right one. */
    public boolean isCorrect(String answer) {
        if (answer == null || correctAnswer == null) {
            return false;
        }
        return correctAnswer.trim().equalsIgnoreCase(answer.trim());
    }
}

/** A quiz: a title, the course it belongs to, a time limit and a list of questions. */
class Quiz {

    private final String id;
    private final String title;
    private final String description;
    private final int timeLimitMinutes;
    private final int storedQuestionCount;
    private final List<Question> questions = new ArrayList<Question>();

    public Quiz(String id, String title, String description, int timeLimitMinutes) {
        this(id, title, description, timeLimitMinutes, -1);
    }

    /** A quiz that is only read from the database, so its questions are not loaded. */
    Quiz(String id, String title, String description, int timeLimitMinutes, int questionCount) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.timeLimitMinutes = timeLimitMinutes;
        this.storedQuestionCount = questionCount;
    }

    public void addQuestion(Question question) {
        questions.add(question);
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public int getTimeLimitMinutes() {
        return timeLimitMinutes;
    }

    public List<Question> getQuestions() {
        return Collections.unmodifiableList(questions);
    }

    public int getQuestionCount() {
        return (storedQuestionCount >= 0) ? storedQuestionCount : questions.size();
    }

    public Question getQuestion(int index) {
        return questions.get(index);
    }

    /** Sum of the points of all the questions. */
    public int getTotalPoints() {
        int total = 0;
        for (Question question : questions) {
            total += question.getPoints();
        }
        return total;
    }

    @Override
    public String toString() {
        return title;
    }
}

/** One line of the answer review on the result page. */
class AnswerRecord {

    private final String questionText;
    private final String givenAnswer;
    private final String correctAnswer;
    private final int points;
    private final boolean correct;
    private final boolean known;

    public AnswerRecord(String questionText, String givenAnswer, String correctAnswer,
                        int points, boolean correct) {
        this(questionText, givenAnswer, correctAnswer, points, correct, true);
    }

    /**
     * known is false for a short answer that is read back from the database:
     * the database keeps the answer of the student but not the model answer,
     * so the result page cannot say by itself if it was right.
     */
    AnswerRecord(String questionText, String givenAnswer, String correctAnswer,
                 int points, boolean correct, boolean known) {
        this.questionText = questionText;
        this.givenAnswer = (givenAnswer == null) ? "" : givenAnswer;
        this.correctAnswer = correctAnswer;
        this.points = points;
        this.correct = correct;
        this.known = known;
    }

    public String getQuestionText() {
        return questionText;
    }

    public String getGivenAnswer() {
        return givenAnswer;
    }

    public String getCorrectAnswer() {
        return correctAnswer;
    }

    public int getPoints() {
        return points;
    }

    public boolean isCorrect() {
        return correct;
    }

    public boolean isKnown() {
        return known;
    }

    /** The points of this question if the answer was right, otherwise 0. */
    public int getEarnedPoints() {
        return (correct && known) ? points : 0;
    }
}

/** A quiz the student is solving right now: which question is open and the answers given so far. */
class QuizAttempt {

    private final Quiz quiz;
    private final Student student;
    private final Map<String, String> answers = new LinkedHashMap<String, String>();
    private int currentIndex;

    public QuizAttempt(Quiz quiz, Student student) {
        this.quiz = quiz;
        this.student = student;
        this.currentIndex = 0;
    }

    public Quiz getQuiz() {
        return quiz;
    }

    public Student getStudent() {
        return student;
    }

    public Question getCurrentQuestion() {
        return quiz.getQuestion(currentIndex);
    }

    public int getCurrentIndex() {
        return currentIndex;
    }

    /** How many questions have an answer, not counting empty ones. */
    public int getAnsweredCount() {
        return answers.size();
    }

    /** The saved answer of a question, or null when the student left it empty. */
    public String getAnswer(String questionId) {
        return answers.get(questionId);
    }

    /** All the answers given so far, keyed by Question_id. */
    public Map<String, String> getAnswers() {
        return Collections.unmodifiableMap(answers);
    }

    /** Saves the answer of the current question. An empty answer counts as not answered. */
    public void answerCurrentQuestion(String answer) {
        Question question = getCurrentQuestion();
        if (answer == null || answer.trim().isEmpty()) {
            answers.remove(question.getId());
        } else {
            answers.put(question.getId(), answer.trim());
        }
    }

    public boolean isFirst() {
        return currentIndex == 0;
    }

    public boolean isLast() {
        return currentIndex >= quiz.getQuestionCount() - 1;
    }

    public boolean moveNext() {
        if (isLast()) {
            return false;
        }
        currentIndex++;
        return true;
    }

    public boolean movePrevious() {
        if (isFirst()) {
            return false;
        }
        currentIndex--;
        return true;
    }

    /** Builds the answer review that the result page shows. */
    public List<AnswerRecord> buildRecords() {
        List<AnswerRecord> records = new ArrayList<AnswerRecord>();
        for (Question question : quiz.getQuestions()) {
            String given = answers.get(question.getId());
            // a written answer has no model answer in the database, so it stays unmarked
            boolean known = question.getCorrectAnswer() != null;
            records.add(new AnswerRecord(question.getText(), given, question.getCorrectAnswer(),
                    question.getPoints(), question.isCorrect(given), known));
        }
        return records;
    }
}

/** The result of one finished quiz: the score, the grade and the answer review. */
class QuizResult {

    /** A percentage of 50 or more is a pass. */
    private static final int PASS_PERCENTAGE = 50;

    private final Quiz quiz;
    private final Student student;
    private final List<AnswerRecord> records;
    private final int score;
    private final int totalPoints;
    private final Date finishedAt;

    public QuizResult(Quiz quiz, Student student, List<AnswerRecord> records) {
        this(quiz, student, records, -1, quiz.getTotalPoints(), new Date());
    }

    /** Builds a result that was read back from the database. */
    QuizResult(Quiz quiz, Student student, List<AnswerRecord> records, int score,
               int totalPoints, Date finishedAt) {
        this.quiz = quiz;
        this.student = student;
        this.records = new ArrayList<AnswerRecord>(records);
        this.finishedAt = new Date(finishedAt.getTime());

        if (score >= 0) {
            this.score = score;
            this.totalPoints = totalPoints;
        } else {
            int earned = 0;
            for (AnswerRecord record : this.records) {
                earned += record.getEarnedPoints();
            }
            this.score = earned;
            this.totalPoints = quiz.getTotalPoints();
        }
    }

    public Quiz getQuiz() {
        return quiz;
    }

    public Student getStudent() {
        return student;
    }

    public List<AnswerRecord> getRecords() {
        return Collections.unmodifiableList(records);
    }

    public int getScore() {
        return score;
    }

    public int getTotalPoints() {
        return totalPoints;
    }

    public Date getFinishedAt() {
        return new Date(finishedAt.getTime());
    }

    public int getCorrectCount() {
        int count = 0;
        for (AnswerRecord record : records) {
            if (record.isKnown() && record.isCorrect()) {
                count++;
            }
        }
        return count;
    }

    /** How many answers the application could mark by itself. */
    public int getMarkedCount() {
        int count = 0;
        for (AnswerRecord record : records) {
            if (record.isKnown()) {
                count++;
            }
        }
        return count;
    }

    /** The score as a whole percentage, for example 80 for 8 points out of 10. */
    public int getPercentage() {
        if (totalPoints <= 0) {
            return 0;
        }
        return Math.round(score * 100f / totalPoints);
    }

    public String getGrade() {
        int percentage = getPercentage();
        if (percentage >= 90) {
            return "A";
        }
        if (percentage >= 80) {
            return "B";
        }
        if (percentage >= 70) {
            return "C";
        }
        if (percentage >= 60) {
            return "D";
        }
        if (percentage >= PASS_PERCENTAGE) {
            return "E";
        }
        return "F";
    }

    public boolean isPassed() {
        return getPercentage() >= PASS_PERCENTAGE;
    }

    public String getStatusText() {
        return isPassed() ? "Passed" : "Failed";
    }

    /** For example "9 Dec 2026, 12:15 AM". */
    public String getFinishedAtText() {
        return new SimpleDateFormat("d MMM yyyy, h:mm a", Locale.ENGLISH).format(finishedAt);
    }

    /** Short form for the history table, for example "9 Dec 2026, 00:15". */
    public String getShortDateText() {
        return new SimpleDateFormat("d MMM yyyy, HH:mm", Locale.ENGLISH).format(finishedAt);
    }
}

/**
 * Keeps the results of the quizzes the students have finished.
 * Singleton: ScoreManager.getInstance().
 */
class ScoreManager {

    private static ScoreManager instance;

    /** Newest result first. */
    private final List<QuizResult> results = new ArrayList<QuizResult>();
    private boolean loadedFromDatabase;

    private ScoreManager() {
    }

    public static ScoreManager getInstance() {
        if (instance == null) {
            instance = new ScoreManager();
        }
        return instance;
    }

    /** Reads the results that are already in the database, once. */
    private void loadOnce() {
        if (loadedFromDatabase) {
            return;
        }
        results.addAll(QuizDatabase.loadResults());
        loadedFromDatabase = true;
    }

    /** Saves the result in the database and keeps it in the list. */
    public void addResult(QuizAttempt attempt, QuizResult result) {
        loadOnce();
        QuizDatabase.saveResult(attempt, result);
        results.add(0, result);
    }

    /** Every result of one student, newest first. */
    public List<QuizResult> getResultsFor(Student student) {
        loadOnce();
        List<QuizResult> mine = new ArrayList<QuizResult>();
        for (QuizResult result : results) {
            if (isSameStudent(result, student)) {
                mine.add(result);
            }
        }
        return Collections.unmodifiableList(mine);
    }

    /** The last result of one student, or null when the student has not finished a quiz yet. */
    public QuizResult getLatestResult(Student student) {
        List<QuizResult> mine = getResultsFor(student);
        return mine.isEmpty() ? null : mine.get(0);
    }

    private boolean isSameStudent(QuizResult result, Student student) {
        if (result.getStudent() == null || student == null) {
            return false;
        }
        return result.getStudent().getStudentId().equals(student.getStudentId());
    }
}

/**
 * Holds the quizzes of the logged in student and the quiz the student is
 * solving right now.
 * Singleton: the whole application uses QuizManager.getInstance().
 */
class QuizManager {

    private static QuizManager instance;

    private final List<Quiz> quizzes = new ArrayList<Quiz>();
    private QuizAttempt currentAttempt;

    private QuizManager() {
    }

    public static QuizManager getInstance() {
        if (instance == null) {
            instance = new QuizManager();
        }
        return instance;
    }

    /** Reads the quizzes of the courses this student is enrolled in. */
    public List<Quiz> getQuizzesFor(Student student) {
        quizzes.clear();
        if (student != null) {
            quizzes.addAll(QuizDatabase.loadQuizzes(student.getStudentIdNumber()));
        }
        return Collections.unmodifiableList(quizzes);
    }

    public List<Quiz> getQuizzes() {
        return Collections.unmodifiableList(quizzes);
    }

    public Quiz getQuizById(String quizId) {
        for (Quiz quiz : quizzes) {
            if (quiz.getId().equals(quizId)) {
                return quiz;
            }
        }
        return null;
    }

    public boolean hasActiveAttempt() {
        return currentAttempt != null;
    }

    public QuizAttempt getCurrentAttempt() {
        return currentAttempt;
    }

    /** Opens a new attempt on a quiz for this student. */
    public void startQuiz(String quizId, Student student) {
        Quiz quiz = getQuizById(quizId);
        if (quiz == null) {
            throw new IllegalArgumentException("There is no quiz with id " + quizId);
        }
        currentAttempt = new QuizAttempt(quiz, student);
    }

    /** Drops the attempt without saving a result. */
    public void cancelCurrentAttempt() {
        currentAttempt = null;
    }

    public void answerCurrentQuestion(String answer) {
        if (currentAttempt != null) {
            currentAttempt.answerCurrentQuestion(answer);
        }
    }

    public boolean moveNext() {
        return currentAttempt != null && currentAttempt.moveNext();
    }

    public boolean movePrevious() {
        return currentAttempt != null && currentAttempt.movePrevious();
    }

    /** Closes the attempt, saves the result in the database and returns it. */
    public QuizResult submitCurrentAttempt() {
        if (currentAttempt == null) {
            return null;
        }
        QuizAttempt attempt = currentAttempt;
        currentAttempt = null;

        QuizResult result = new QuizResult(attempt.getQuiz(), attempt.getStudent(), attempt.buildRecords());
        ScoreManager.getInstance().addResult(attempt, result);
        return result;
    }
}

/**
 * All the SQL of the student pages in one place: the student account, the
 * quizzes of the courses the student is enrolled in, and the results.
 */
final class QuizDatabase {

    private static final String DATE_FORMAT = "yyyy-MM-dd HH:mm:ss";

    private QuizDatabase() {
    }

    private static Connection connection() {
        return DatabaseConnection.getInstance().getConnection();
    }

    /** The account whose e-mail was typed on the login page, or null when there is none. */
    static Student loadStudent(String email) {
        String sql = "SELECT User_id, Name, Email FROM Users WHERE LOWER(TRIM(Email)) = ?";
        try (PreparedStatement statement = connection().prepareStatement(sql)) {
            statement.setString(1, (email == null) ? "" : email.trim().toLowerCase(Locale.ENGLISH));
            try (ResultSet result = statement.executeQuery()) {
                if (result.next()) {
                    Student student = new Student(String.valueOf(result.getInt("User_id")),
                            result.getString("Name"));
                    student.setUsername(result.getString("Email"));
                    return student;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    /** The quizzes of the courses this student is enrolled in, with their questions and options. */
    static List<Quiz> loadQuizzes(int studentId) {
        List<Quiz> quizzes = new ArrayList<Quiz>();
        if (studentId <= 0) {
            return quizzes;
        }

        String sql = "SELECT q.Quiz_id, q.Title, q.Duration, c.Course_name "
                + "FROM Quizzes q "
                + "JOIN Courses c ON c.Course_id = q.Course_id "
                + "JOIN Enrollments e ON e.Course_id = q.Course_id "
                + "WHERE e.Student_id = ? "
                + "ORDER BY c.Course_name, q.Quiz_id";

        try (PreparedStatement statement = connection().prepareStatement(sql)) {
            statement.setInt(1, studentId);
            try (ResultSet result = statement.executeQuery()) {
                while (result.next()) {
                    Quiz quiz = new Quiz(String.valueOf(result.getInt("Quiz_id")),
                            result.getString("Title"),
                            result.getString("Course_name"),
                            result.getInt("Duration"));
                    loadQuestions(quiz);
                    quizzes.add(quiz);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return quizzes;
    }

    private static void loadQuestions(Quiz quiz) {
        String sql = "SELECT Question_id, Question_text, Question_type, Marks "
                + "FROM Questions WHERE Quiz_id = ? ORDER BY Question_id";

        try (PreparedStatement statement = connection().prepareStatement(sql)) {
            statement.setInt(1, Integer.parseInt(quiz.getId()));
            try (ResultSet result = statement.executeQuery()) {
                while (result.next()) {
                    int questionId = result.getInt("Question_id");
                    List<Integer> optionIds = new ArrayList<Integer>();
                    List<String> choices = new ArrayList<String>();
                    int correctIndex = loadOptions(questionId, optionIds, choices);

                    quiz.addQuestion(Question.fromDatabase(String.valueOf(questionId),
                            result.getString("Question_text"),
                            result.getString("Question_type"),
                            result.getInt("Marks"),
                            optionIds, choices, correctIndex));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /** Fills the choices of one question and returns the position of the right option. */
    private static int loadOptions(int questionId, List<Integer> optionIds, List<String> choices) {
        String sql = "SELECT Option_id, Option_text, Is_correct FROM Options "
                + "WHERE Question_id = ? ORDER BY Option_id";
        int correctIndex = -1;

        try (PreparedStatement statement = connection().prepareStatement(sql)) {
            statement.setInt(1, questionId);
            try (ResultSet result = statement.executeQuery()) {
                while (result.next()) {
                    optionIds.add(result.getInt("Option_id"));
                    choices.add(result.getString("Option_text"));
                    if (result.getInt("Is_correct") == 1 && correctIndex < 0) {
                        correctIndex = choices.size() - 1;
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return correctIndex;
    }

    /** Writes the result and the answer of every question in Results and StudentAnswers. */
    static void saveResult(QuizAttempt attempt, QuizResult result) {
        Student student = attempt.getStudent();
        Quiz quiz = attempt.getQuiz();
        if (student == null || quiz == null || student.getStudentIdNumber() <= 0) {
            return;
        }

        Connection connection = connection();
        boolean autoCommit = true;
        try {
            autoCommit = connection.getAutoCommit();
            connection.setAutoCommit(false);

            int resultId = insertResult(connection, student, quiz, result);
            if (resultId > 0) {
                insertAnswers(connection, resultId, quiz, attempt.getAnswers());
            }

            connection.commit();
        } catch (SQLException e) {
            e.printStackTrace();
            try {
                connection.rollback();
            } catch (SQLException ignored) {
                // nothing more to do
            }
        } finally {
            try {
                connection.setAutoCommit(autoCommit);
            } catch (SQLException ignored) {
                // nothing more to do
            }
        }
    }

    private static int insertResult(Connection connection, Student student, Quiz quiz,
                                    QuizResult result) throws SQLException {
        String sql = "INSERT INTO Results (Student_id, Quiz_id, Score, Submission_date) VALUES (?, ?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            statement.setInt(1, student.getStudentIdNumber());
            statement.setInt(2, Integer.parseInt(quiz.getId()));
            statement.setDouble(3, result.getScore());
            statement.setString(4, new SimpleDateFormat(DATE_FORMAT, Locale.ENGLISH).format(result.getFinishedAt()));
            statement.executeUpdate();

            try (ResultSet keys = statement.getGeneratedKeys()) {
                if (keys.next()) {
                    return keys.getInt(1);
                }
            }
        }
        return -1;
    }

    /** One row per question: the chosen Option_id, or the written answer, or both empty. */
    private static void insertAnswers(Connection connection, int resultId, Quiz quiz,
                                      Map<String, String> answers) throws SQLException {
        String sql = "INSERT INTO StudentAnswers (Result_id, Question_id, Selected_option_id, Answer_text) "
                + "VALUES (?, ?, ?, ?)";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            for (Question question : quiz.getQuestions()) {
                String answer = answers.get(question.getId());
                Integer optionId = question.getOptionIdForAnswer(answer);

                statement.setInt(1, resultId);
                statement.setInt(2, Integer.parseInt(question.getId()));
                if (optionId != null) {
                    statement.setInt(3, optionId);
                    statement.setNull(4, Types.VARCHAR);
                } else if (answer != null && !answer.trim().isEmpty()) {
                    statement.setNull(3, Types.INTEGER);
                    statement.setString(4, answer.trim());
                } else {
                    statement.setNull(3, Types.INTEGER);
                    statement.setNull(4, Types.VARCHAR);
                }
                statement.addBatch();
            }
            statement.executeBatch();
        }
    }

    /** Every result of every student that is in the database, newest first. */
    static List<QuizResult> loadResults() {
        List<QuizResult> results = new ArrayList<QuizResult>();

        String sql = "SELECT r.Result_id, r.Score, r.Submission_date, r.Student_id, u.Name, "
                + "q.Quiz_id, q.Title, q.Duration, c.Course_name, "
                + "(SELECT COUNT(*) FROM Questions WHERE Quiz_id = q.Quiz_id) AS Question_count, "
                + "(SELECT IFNULL(SUM(Marks), 0) FROM Questions WHERE Quiz_id = q.Quiz_id) AS Total_marks "
                + "FROM Results r "
                + "JOIN Users u ON u.User_id = r.Student_id "
                + "JOIN Quizzes q ON q.Quiz_id = r.Quiz_id "
                + "LEFT JOIN Courses c ON c.Course_id = q.Course_id "
                + "ORDER BY r.Submission_date DESC, r.Result_id DESC";

        try (PreparedStatement statement = connection().prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {
            while (result.next()) {
                int resultId = result.getInt("Result_id");
                Student student = new Student(String.valueOf(result.getInt("Student_id")),
                        result.getString("Name"));
                Quiz quiz = new Quiz(String.valueOf(result.getInt("Quiz_id")),
                        result.getString("Title"),
                        result.getString("Course_name"),
                        result.getInt("Duration"),
                        result.getInt("Question_count"));

                results.add(new QuizResult(quiz, student, loadRecords(resultId),
                        (int) Math.round(result.getDouble("Score")),
                        result.getInt("Total_marks"),
                        readDate(result.getString("Submission_date"))));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return results;
    }

    /** The answers of one result, read back from StudentAnswers. */
    private static List<AnswerRecord> loadRecords(int resultId) {
        List<AnswerRecord> records = new ArrayList<AnswerRecord>();

        String sql = "SELECT q.Question_text, q.Marks, "
                + "(SELECT o.Option_text FROM Options o WHERE o.Option_id = sa.Selected_option_id) AS Given_option, "
                + "sa.Answer_text, "
                + "(SELECT o.Option_id FROM Options o WHERE o.Question_id = q.Question_id "
                + " AND o.Is_correct = 1 ORDER BY o.Option_id LIMIT 1) AS Correct_option_id, "
                + "(SELECT o.Option_text FROM Options o WHERE o.Question_id = q.Question_id "
                + " AND o.Is_correct = 1 ORDER BY o.Option_id LIMIT 1) AS Correct_option "
                + "FROM StudentAnswers sa "
                + "JOIN Questions q ON q.Question_id = sa.Question_id "
                + "WHERE sa.Result_id = ? ORDER BY q.Question_id";

        try (PreparedStatement statement = connection().prepareStatement(sql)) {
            statement.setInt(1, resultId);
            try (ResultSet result = statement.executeQuery()) {
                while (result.next()) {
                    String written = result.getString("Answer_text");
                    String chosen = result.getString("Given_option");
                    boolean choiceQuestion = (chosen != null) || result.getObject("Correct_option_id") != null;

                    if (choiceQuestion) {
                        boolean correct = chosen != null && result.getString("Correct_option") != null
                                && chosen.equalsIgnoreCase(result.getString("Correct_option"));
                        records.add(new AnswerRecord(result.getString("Question_text"), chosen,
                                result.getString("Correct_option"), result.getInt("Marks"), correct, true));
                    } else {
                        records.add(new AnswerRecord(result.getString("Question_text"), written,
                                "", result.getInt("Marks"), false, false));
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return records;
    }

    private static Date readDate(String text) {
        if (text != null) {
            try {
                return new SimpleDateFormat(DATE_FORMAT, Locale.ENGLISH).parse(text);
            } catch (ParseException e) {
                // fall through to the current time
            }
        }
        return new Date();
    }
}
