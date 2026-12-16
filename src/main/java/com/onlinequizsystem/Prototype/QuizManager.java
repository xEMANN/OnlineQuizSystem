
package com.onlinequizsystem.Prototype;

public class QuizManager {

    private Quiz prototype;

    public QuizManager(Quiz prototype) {
        this.prototype = prototype;
    }

    public QuizTemplate createQuiz() {
        return (QuizTemplate) prototype.clone();
    }
}
