
package com.onlinequizsystem.Prototype;

import java.util.ArrayList;
import java.util.List;

public class QuizTemplate implements Quiz {

    private String title;
    private String courseName;
    private int duration;
    private List<String> questions;

    // Creates the original quiz.
    public QuizTemplate(String title, String courseName,
                        int duration, List<String> questions) {

        this.title = title;
        this.courseName = courseName;
        this.duration = duration;

        // Creates an independent list of questions.
        this.questions = new ArrayList<>(questions);
    }

    // Copy Constructor:
    // Copies the original quiz data into a new object.
    private QuizTemplate(QuizTemplate original) {

        this.title = original.title;
        this.courseName = original.courseName;
        this.duration = original.duration;

        // Deep copy of the questions list.
        this.questions = new ArrayList<>(original.questions);
    }

    // Prototype Pattern:
    // Returns a new copy of the existing quiz.
    @Override
    public Quiz clone() {
        return new QuizTemplate(this);
    }

    // Displays quiz information.
    @Override
    public void displayQuiz() {

        System.out.println("Quiz Title: " + title);
        System.out.println("Course: " + courseName);
        System.out.println("Duration: " + duration + " minutes");

        System.out.println("Questions:");

        for (String question : questions) {
            System.out.println("- " + question);
        }
    }

    // Changes the title of the copied quiz.
    public void setTitle(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public String getCourseName() {
        return courseName;
    }

    public int getDuration() {
        return duration;
    }

    public List<String> getQuestions() {
        return new ArrayList<>(questions);
    }
}
