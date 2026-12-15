package com.onlinequizsystem.Factory;

public class TrueFalseQuestion implements Question {

    private String questionText;
    private String correctAnswer;

    public TrueFalseQuestion(String questionText,
                             String correctAnswer) {
        this.questionText = questionText;
        this.correctAnswer = correctAnswer;
    }

    public String getQuestionText() {
        return questionText;
    }

    public String getQuestionType() {
        return "True / False";
    }

    public String getCorrectAnswer() {
        return correctAnswer;
    }

    public String getOptionA() { return "True"; }
    public String getOptionB() { return "False"; }
    public String getOptionC() { return ""; }
    public String getOptionD() { return ""; }

    public String getModelAnswer() {
        return "";
    }
}