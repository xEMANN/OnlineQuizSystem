
package com.onlinequizsystem.Prototype;

public class QuizManager {

    // The original quiz used as a prototype
    private final Quiz prototype;

    public QuizManager(Quiz prototype) {

        if (prototype == null) {
            throw new IllegalArgumentException(
                "Prototype quiz cannot be null."
            );
        }

        this.prototype = prototype;
    }

    // Create an independent copy of the original quiz
    public QuizTemplate createQuiz() {

        Quiz copiedQuiz = prototype.clone();

        if (!(copiedQuiz instanceof QuizTemplate)) {
            throw new IllegalStateException(
                "The prototype must create a QuizTemplate copy."
            );
        }

        return (QuizTemplate) copiedQuiz;
    }
}
