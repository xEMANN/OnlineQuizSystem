 package com.onlinequizsystem.gui;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.Graphics;
import java.awt.Insets;
import java.awt.LayoutManager;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.Scrollable;
import javax.swing.SwingConstants;
import javax.swing.UIManager;
import javax.swing.border.Border;

/**
 * The data classes the three student pages use (Student, Quiz, QuizManager ...).
 * This is the part that will be replaced by the real database.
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
 * One student account. The admin creates it, the student logs in with it,
 * and the student pages read the name, the id and the initials from it.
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

    /** "Sara Monir" becomes "SM"; used by the small round avatar in the top bar. */
    public String getInitials() {
        if (fullName == null || fullName.trim().isEmpty()) {
            return "?";
        }
        String[] words = fullName.trim().split("\\s+");
        String initials = words[0].substring(0, 1).toUpperCase();
        if (words.length > 1) {
            initials = initials + words[words.length - 1].substring(0, 1).toUpperCase();
        }
        return initials;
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
}

/**
 * One question of a quiz.
 *
 * The answer is stored as text and compared with correctAnswer:
 *   multiple choice : the letter of the choice, "A", "B", ...
 *   true / false    : the word "True" or "False"
 *   short answer    : the text itself, compared without upper / lower case
 */


class Question {

    private final String id;
    private final String text;
    private final QuestionType type;
    private final int points;
    private final List<String> choices;
    private final String correctAnswer;

    public Question(String id, String text, QuestionType type, int points,
                    List<String> choices, String correctAnswer) {
        this.id = id;
        this.text = text;
        this.type = type;
        this.points = points;
        this.choices = (choices == null) ? new ArrayList<String>() : new ArrayList<String>(choices);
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

    /** True when the answer the student gave is the right one. */
    public boolean isCorrect(String answer) {
        if (answer == null || correctAnswer == null) {
            return false;
        }
        return correctAnswer.trim().equalsIgnoreCase(answer.trim());
    }
}

/** A quiz: a title, a description, a time limit and a list of questions. */


class Quiz {

    private final String id;
    private final String title;
    private final String description;
    private final int timeLimitMinutes;
    private final List<Question> questions = new ArrayList<Question>();

    public Quiz(String id, String title, String description, int timeLimitMinutes) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.timeLimitMinutes = timeLimitMinutes;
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
        return questions.size();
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

    public AnswerRecord(String questionText, String givenAnswer, String correctAnswer,
                        int points, boolean correct) {
        this.questionText = questionText;
        this.givenAnswer = (givenAnswer == null) ? "" : givenAnswer;
        this.correctAnswer = correctAnswer;
        this.points = points;
        this.correct = correct;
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

    /** The points of this question if the answer was right, otherwise 0. */
    public int getEarnedPoints() {
        return correct ? points : 0;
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
            records.add(new AnswerRecord(question.getText(), given, question.getCorrectAnswer(),
                    question.getPoints(), question.isCorrect(given)));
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
        this.quiz = quiz;
        this.student = student;
        this.records = new ArrayList<AnswerRecord>(records);
        this.finishedAt = new Date();

        int earned = 0;
        for (AnswerRecord record : this.records) {
            earned += record.getEarnedPoints();
        }
        this.score = earned;
        this.totalPoints = quiz.getTotalPoints();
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
            if (record.isCorrect()) {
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
 * Keeps the results of every quiz the students have finished.
 * Singleton: ScoreManager.getInstance().
 */


class ScoreManager {

    private static ScoreManager instance;

    /** Newest result first. */
    private final List<QuizResult> results = new ArrayList<QuizResult>();

    private ScoreManager() {
    }

    public static ScoreManager getInstance() {
        if (instance == null) {
            instance = new ScoreManager();
        }
        return instance;
    }

    public void addResult(QuizResult result) {
        results.add(0, result);
    }

    /** Every result of one student, newest first. */
    public List<QuizResult> getResultsFor(Student student) {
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
        for (QuizResult result : results) {
            if (isSameStudent(result, student)) {
                return result;
            }
        }
        return null;
    }

    private boolean isSameStudent(QuizResult result, Student student) {
        if (result.getStudent() == null || student == null) {
            return false;
        }
        return result.getStudent().getStudentId().equals(student.getStudentId());
    }
}

/**
 * Holds the quizzes and the quiz the student is solving right now.
 * Singleton: the whole application uses QuizManager.getInstance().
 */


class QuizManager {

    private static QuizManager instance;

    private final List<Quiz> quizzes = new ArrayList<Quiz>();
    private QuizAttempt currentAttempt;

    private QuizManager() {
        loadSampleQuizzes();
    }

    public static QuizManager getInstance() {
        if (instance == null) {
            instance = new QuizManager();
        }
        return instance;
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

    /** For the teacher pages later, when a quiz is created inside the application. */
    public void addQuiz(Quiz quiz) {
        quizzes.add(quiz);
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

    /** Closes the attempt, saves the result in the ScoreManager and returns it. */
    public QuizResult submitCurrentAttempt() {
        if (currentAttempt == null) {
            return null;
        }
        QuizAttempt attempt = currentAttempt;
        currentAttempt = null;

        QuizResult result = new QuizResult(attempt.getQuiz(), attempt.getStudent(), attempt.buildRecords());
        ScoreManager.getInstance().addResult(result);
        return result;
    }

    // ------------------------------------------------------------------
    // sample quizzes, to be replaced by the database in phase 2
    // ------------------------------------------------------------------

    private void loadSampleQuizzes() {
        Quiz javaBasics = new Quiz("1", "Java Basics",
                "Variables, data types and the first rules of the language.", 10);
        javaBasics.addQuestion(Question.multipleChoice("1-1",
                "Which keyword declares a constant in Java?", 3, "B",
                "static", "final", "const", "immutable"));
        javaBasics.addQuestion(Question.trueFalse("1-2",
                "A String in Java is a primitive data type.", 2, false));
        javaBasics.addQuestion(Question.shortAnswer("1-3",
                "How many bits are there in an int in Java?", 2, "32"));
        javaBasics.addQuestion(Question.multipleChoice("1-4",
                "Which of these is not a Java primitive type?", 3, "C",
                "int", "boolean", "String", "char"));
        quizzes.add(javaBasics);

        Quiz oop = new Quiz("2", "Object Oriented Programming",
                "Classes, inheritance and the design patterns of the project.", 12);
        oop.addQuestion(Question.multipleChoice("2-1",
                "Which principle hides the internal details of a class?", 3, "B",
                "Inheritance", "Encapsulation", "Polymorphism", "Abstraction"));
        oop.addQuestion(Question.trueFalse("2-2",
                "A class can extend more than one class in Java.", 2, false));
        oop.addQuestion(Question.shortAnswer("2-3",
                "Which keyword creates an object from a class?", 2, "new"));
        oop.addQuestion(Question.multipleChoice("2-4",
                "Which pattern makes sure that only one object of a class exists?", 3, "B",
                "Factory", "Singleton", "Observer", "Adapter"));
        quizzes.add(oop);

        Quiz structures = new Quiz("3", "Data Structures Quick Check",
                "The collections we use every day.", 8);
        structures.addQuestion(Question.multipleChoice("3-1",
                "Which collection stores elements as key and value pairs?", 4, "B",
                "ArrayList", "HashMap", "LinkedList", "Stack"));
        structures.addQuestion(Question.trueFalse("3-2",
                "A stack works on the first in, first out rule.", 3, false));
        structures.addQuestion(Question.shortAnswer("3-3",
                "What is the index of the first element of an array in Java?", 3, "0"));
        quizzes.add(structures);
    }
}

/** All the colors and fonts of the app in one place. */

