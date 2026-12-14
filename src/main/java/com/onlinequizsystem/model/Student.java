
package com.onlinequizsystem.model;

public class Student {

    private int studentId;
    private String firstName;
    private String email;

    public Student(int studentId, String firstName, String email) {
        this.studentId = studentId;
        this.firstName = firstName;
        this.email = email;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getEmail() {
        return email;
    }
}
