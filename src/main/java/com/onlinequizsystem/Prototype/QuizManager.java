
package com.onlinequizsystem.Prototype;

public class QuizManager {

    private Quiz prototype;

    // Receives the original quiz prototype.
    public QuizManager(Quiz prototype) {
        this.prototype = prototype;
    }

    // Creates a new quiz by cloning the prototype.
    public Quiz createQuiz() {
        return prototype.clone();
    }
}
