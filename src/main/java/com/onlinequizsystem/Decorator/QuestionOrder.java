package com.onlinequizsystem.Decorator;

import java.util.List;

public interface QuestionOrder {
    List<Integer> arrange(List<Integer> questionIds);
}