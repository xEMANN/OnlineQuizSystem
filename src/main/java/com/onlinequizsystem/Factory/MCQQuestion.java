package com.onlinequizsystem.Factory;

public class MCQQuestion implements Question {

    private String questionText;
    private String[] options;
    private String correctAnswer;

    public MCQQuestion(String questionText,
                       String[] options,
                       String correctAnswer) {
        this.questionText = questionText;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }

    public String getQuestionText() {
        return questionText;
    }

    public String getQuestionType() {
        return "Multiple Choice";
    }

    public String getCorrectAnswer() {
        return correctAnswer;
    }

    public String getOptionA() { return options[0]; }
    public String getOptionB() { return options[1]; }
    public String getOptionC() { return options[2]; }
    public String getOptionD() { return options[3]; }

    public String getModelAnswer() {
        return "";
    }
}