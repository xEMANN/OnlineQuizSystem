
package com.onlinequizsystem.Prototype;

import java.util.ArrayList;
import java.util.List;

public class QuizTemplate implements Quiz {

    private String title;
    private String courseName;
    private int courseId;
    private int duration;

    private List<QuizQuestion> questions;

    public QuizTemplate(
            String title,
            String courseName,
            int courseId,
            int duration,
            List<QuizQuestion> questions) {

        this.title = title;
        this.courseName = courseName;
        this.courseId = courseId;
        this.duration = duration;

        this.questions = new ArrayList<>();

        for (QuizQuestion question : questions) {
            this.questions.add(new QuizQuestion(question));
        }
    }

    // Copy Constructor
    private QuizTemplate(QuizTemplate original) {

        this.title = original.title;
        this.courseName = original.courseName;
        this.courseId = original.courseId;
        this.duration = original.duration;

        this.questions = new ArrayList<>();

        for (QuizQuestion question : original.questions) {
            this.questions.add(new QuizQuestion(question));
        }
    }

    @Override
    public QuizTemplate clone() {
        return new QuizTemplate(this);
    }

    @Override
    public void displayQuiz() {

        System.out.println("Quiz Title: " + title);
        System.out.println("Course: " + courseName);
        System.out.println("Duration: " + duration);

        for (QuizQuestion question : questions) {
            System.out.println(question.getQuestionText());
        }
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCourseName() {
        return courseName;
    }

    public int getCourseId() {
        return courseId;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    
public List<QuizQuestion> getQuestions() {

    List<QuizQuestion> copiedQuestions = new ArrayList<>();

    for (QuizQuestion question : questions) {
        copiedQuestions.add(new QuizQuestion(question));
    }

    return copiedQuestions;
}


    public void setQuestions(List<QuizQuestion> questions) {

        this.questions = new ArrayList<>();

        for (QuizQuestion question : questions) {
            this.questions.add(new QuizQuestion(question));
        }
    }

    public void addQuestion(QuizQuestion question) {
        questions.add(new QuizQuestion(question));
    }

    public void updateQuestion(int index, QuizQuestion question) {
        questions.set(index, new QuizQuestion(question));
    }

    public void removeQuestion(int index) {
        questions.remove(index);
    }
}
