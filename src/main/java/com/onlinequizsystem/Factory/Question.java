package com.onlinequizsystem.Factory;

public interface Question {

    String getQuestionText();

    String getQuestionType();

    String getCorrectAnswer();

    String getOptionA();

    String getOptionB();

    String getOptionC();

    String getOptionD();

    String getModelAnswer();
}