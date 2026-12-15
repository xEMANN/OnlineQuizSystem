package com.onlinequizsystem.Factory;

public class QuestionFactory {

    public static Question createQuestion(
            String type,
            String questionText,
            String[] options,
            String correctAnswer,
            String modelAnswer) {

        switch (type) {

            case "Multiple Choice":
                return new MCQQuestion(
                    questionText, options, correctAnswer
                );

            case "True / False":
                return new TrueFalseQuestion(
                    questionText, correctAnswer
                );

            case "Short Answer":
                return new ShortAnswerQuestion(
                    questionText, modelAnswer
                );

            default:
                throw new IllegalArgumentException(
                    "Invalid Question Type"
                );
        }
    }
}