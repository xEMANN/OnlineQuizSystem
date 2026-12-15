
package com.onlinequizsystem.Prototype;

import java.util.Arrays;

public class PrototypeTest {

    public static void main(String[] args) {

        // 1. Create the original quiz.
        QuizTemplate prototype = new QuizTemplate(
            "Java Basics",
            "Programming",
            30,
            Arrays.asList(
                "What is Java?",
                "What is OOP?",
                "What is a Class?"
            )
        );

        // 2. Pass the original quiz to QuizManager.
        QuizManager manager = new QuizManager(prototype);

        // 3. Clone the original and change its title.
        QuizTemplate quiz1 =
            (QuizTemplate) manager.createQuiz();

        quiz1.setTitle("Java Basics - Version 2");

        // 4. Clone again and change its title.
        QuizTemplate quiz2 =
            (QuizTemplate) manager.createQuiz();

        quiz2.setTitle("Java Basics - Practice");

        // 5. Display both copies.
        System.out.println("First Copy:");
        quiz1.displayQuiz();

        System.out.println("\nSecond Copy:");
        quiz2.displayQuiz();

        // 6. Display the original to prove it did not change.
        System.out.println("\nOriginal Prototype:");
        prototype.displayQuiz();
    }
}
