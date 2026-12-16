package com.onlinequizsystem.Factory;

public class MCQQuestion implements Question {

    private String questionText;
    private String[] options;
    private String correctAnswer;

    public MCQQuestion(String questionText,
                       String[] options,
                       String correctAnswer) {
        this.questionText = questionText;
        this.options = options.clone();
        this.correctAnswer = correctAnswer;
    }

    @Override
    public String getQuestionText() {
        return questionText;
    }

    @Override
    public String getQuestionType() {
        return "Multiple Choice";
    }

    @Override
    public String getCorrectAnswer() {
        return correctAnswer;
    }

    @Override
    public String getOptionA() { return options[0]; }
    @Override
    public String getOptionB() { return options[1]; }
    @Override
    public String getOptionC() { return options[2]; }
    @Override
    public String getOptionD() { return options[3]; }

    @Override
    public String getModelAnswer() {
        return "";
    }
}