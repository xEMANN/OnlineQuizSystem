package com.onlinequizsystem.model;

public class TeacherItem {

    private int teacherId;
    private String teacherName;

    public TeacherItem(int teacherId, String teacherName) {
        this.teacherId = teacherId;
        this.teacherName = teacherName;
    }

    public int getTeacherId() {
        return teacherId;
    }

    @Override
    public String toString() {
        return teacherName;
    }
}