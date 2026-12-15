package com.onlinequizsystem.Factory;

public class ShortAnswerQuestion implements Question {

    private String questionText;
    private String modelAnswer;

    public ShortAnswerQuestion(String questionText,
                               String modelAnswer) {
        this.questionText = questionText;
        this.modelAnswer = modelAnswer;
    }

    public String getQuestionText() {
        return questionText;
    }

    public String getQuestionType() {
        return "Short Answer";
    }

    public String getCorrectAnswer() {
        return modelAnswer;
    }

    public String getOptionA() { return ""; }
    public String getOptionB() { return ""; }
    public String getOptionC() { return ""; }
    public String getOptionD() { return ""; }

    public String getModelAnswer() {
        return modelAnswer;
    }
}