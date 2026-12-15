
package com.onlinequizsystem.Proxy;

public class StudentResult {

    private String studentName;
    private double score;
    private double percentage;
    private String date;
    private String status;

    public StudentResult(String studentName, double score,
                         double percentage, String date, String status) {
        this.studentName = studentName;
        this.score = score;
        this.percentage = percentage;
        this.date = date;
        this.status = status;
    }

    public String getStudentName() {
        return studentName;
    }

    public double getScore() {
        return score;
    }

    public double getPercentage() {
        return percentage;
    }

    public String getDate() {
        return date;
    }

    public String getStatus() {
        return status;
    }
}
