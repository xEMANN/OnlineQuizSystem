
package com.onlinequizsystem.Prototype;

public class QuizQuestion {

    private String questionText;
    private String questionType;

    private String optionA;
    private String optionB;
    private String optionC;
    private String optionD;

    private String correctAnswer;
    private String modelAnswer;

    public QuizQuestion(
            String questionText,
            String questionType,
            String optionA,
            String optionB,
            String optionC,
            String optionD,
            String correctAnswer,
            String modelAnswer) {

        this.questionText = questionText;
        this.questionType = questionType;
        this.optionA = optionA;
        this.optionB = optionB;
        this.optionC = optionC;
        this.optionD = optionD;
        this.correctAnswer = correctAnswer;
        this.modelAnswer = modelAnswer;
    }

    // Copy Constructor
    public QuizQuestion(QuizQuestion original) {
        this(
            original.questionText,
            original.questionType,
            original.optionA,
            original.optionB,
            original.optionC,
            original.optionD,
            original.correctAnswer,
            original.modelAnswer
        );
    }

    public String getQuestionText() {
        return questionText;
    }

    public void setQuestionText(String questionText) {
        this.questionText = questionText;
    }

    public String getQuestionType() {
        return questionType;
    }

    public void setQuestionType(String questionType) {
        this.questionType = questionType;
    }

    public String getOptionA() {
        return optionA;
    }

    public String getOptionB() {
        return optionB;
    }

    public String getOptionC() {
        return optionC;
    }

    public String getOptionD() {
        return optionD;
    }

    public void setOptions(
            String optionA,
            String optionB,
            String optionC,
            String optionD) {

        this.optionA = optionA;
        this.optionB = optionB;
        this.optionC = optionC;
        this.optionD = optionD;
    }

    public String getCorrectAnswer() {
        return correctAnswer;
    }

    public void setCorrectAnswer(String correctAnswer) {
        this.correctAnswer = correctAnswer;
    }

    public String getModelAnswer() {
        return modelAnswer;
    }

    public void setModelAnswer(String modelAnswer) {
        this.modelAnswer = modelAnswer;
    }
}
