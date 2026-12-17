package com.onlinequizsystem.Prototype;

import java.util.ArrayList;
import java.util.List;

public class PrototypeTest {

    public static void main(String[] args) {

        List<QuizQuestion> questions = new ArrayList<>();

        questions.add(new QuizQuestion(
            "What is Java?",
            "Short Answer",
            "", "", "", "",
            "Programming Language",
            "Programming Language"
        ));

        questions.add(new QuizQuestion(
            "Is Java Object Oriented?",
            "True / False",
            "True", "False", "", "",
            "True",
            ""
        ));

        QuizTemplate prototype = new QuizTemplate(
            "Java Basics",
            "Programming",
            1,
            30,
            questions
        );

        QuizManager manager = new QuizManager(prototype);

        QuizTemplate quiz1 = manager.createQuiz();
        quiz1.setTitle("Java Basics - Version 2");

        QuizTemplate quiz2 = manager.createQuiz();
        quiz2.setTitle("Java Basics - Practice");

        System.out.println("First Copy:");
        quiz1.displayQuiz();

        System.out.println("\nSecond Copy:");
        quiz2.displayQuiz();

        System.out.println("\nOriginal Prototype:");
        prototype.displayQuiz();
    }
}