package com.onlinequizsystem.Proxy;

import java.sql.SQLException;
import java.util.List;

public interface ResultsAccess {

    List<StudentResult> getResults(
            int teacherId, int quizId, int studentId
    ) throws SQLException;
}