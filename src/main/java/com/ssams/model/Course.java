package com.ssams.model;

public class Course {

    private int courseId;
    private String courseName;
    private String lecturer;

    public Course() {
    }

    public Course(int courseId, String courseName, String lecturer) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.lecturer = lecturer;
    }

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getLecturer() {
        return lecturer;
    }

    public void setLecturer(String lecturer) {
        this.lecturer = lecturer;
    }
}




