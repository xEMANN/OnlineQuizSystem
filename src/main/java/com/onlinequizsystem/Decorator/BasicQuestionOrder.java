package com.onlinequizsystem.Decorator;

import java.util.ArrayList;
import java.util.List;

public class BasicQuestionOrder implements QuestionOrder {

    @Override
    public List<Integer> arrange(List<Integer> questionIds) {
        return new ArrayList<>(questionIds);
    }
}