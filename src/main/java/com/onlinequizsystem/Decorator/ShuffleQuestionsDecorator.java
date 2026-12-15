package com.onlinequizsystem.Decorator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ShuffleQuestionsDecorator implements QuestionOrder {

    private QuestionOrder questionOrder;

    public ShuffleQuestionsDecorator(QuestionOrder questionOrder) {
        this.questionOrder = questionOrder;
    }

    @Override
    public List<Integer> arrange(List<Integer> questionIds) {

        List<Integer> shuffledIds = questionOrder.arrange(questionIds);

        Collections.shuffle(shuffledIds);

        return shuffledIds;
    }
}