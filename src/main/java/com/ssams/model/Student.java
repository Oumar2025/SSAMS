package com.ssams.model;

public class Student {

    private int studentId;
    private String studentNumber;
    private String name;
    private String email;
    private int courseId;

    public Student() {
    }

    public Student(int studentId, String studentNumber,
                   String name, String email, int courseId) {

        this.studentId = studentId;
        this.studentNumber = studentNumber;
        this.name = name;
        this.email = email;
        this.courseId = courseId;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getStudentNumber() {
        return studentNumber;
    }

    public void setStudentNumber(String studentNumber) {
        this.studentNumber = studentNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }
}