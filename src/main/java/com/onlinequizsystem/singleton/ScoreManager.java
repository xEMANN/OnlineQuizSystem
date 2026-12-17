
package com.onlinequizsystem.singleton;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ScoreManager {

    // Singleton instance
    private static final ScoreManager instance = new ScoreManager();

    // Private constructor
    private ScoreManager() {
    }

    // Get the only instance
    public static ScoreManager getInstance() {
        return instance;
    }

    // Calculate and update student's quiz score
    public double calculateAndUpdateScore(
        Connection con, int resultId) throws SQLException {
        if (con == null || con.isClosed()) {
    throw new SQLException("Database connection is not available.");
}

if (resultId <= 0) {
    throw new SQLException("Invalid result ID.");
}

    String scoreSql =
            "SELECT IFNULL(SUM("
            + "CASE "
            + "WHEN sa.Selected_option_id IS NOT NULL "
            + "AND o.Is_correct = 1 THEN q.Marks "
            + "WHEN sa.Answer_text IS NOT NULL "
+ "AND TRIM(sa.Answer_text) <> '' "
+ "AND LOWER(TRIM(sa.Answer_text)) = "
            + "LOWER(TRIM(q.Correct_answer)) "
            + "THEN q.Marks "
            + "ELSE 0 "
            + "END"
            + "), 0) AS Total "
            + "FROM StudentAnswers sa "
            + "JOIN Questions q "
            + "ON q.Question_id = sa.Question_id "
            + "LEFT JOIN Options o "
            + "ON o.Option_id = sa.Selected_option_id "
            + "WHERE sa.Result_id = ?";

    double score = 0;

    try (PreparedStatement st = con.prepareStatement(scoreSql)) {

        st.setInt(1, resultId);

        try (ResultSet rs = st.executeQuery()) {

            if (rs.next()) {
                score = rs.getDouble("Total");
            }
        }
    }

    String updateSql =
            "UPDATE Results SET Score = ? WHERE Result_id = ?";

    try (PreparedStatement st = con.prepareStatement(updateSql)) {

        st.setDouble(1, score);
        st.setInt(2, resultId);

        st.executeUpdate();
    }

    return score;
}
}
