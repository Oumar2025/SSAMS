package com.ssams.model;

public class Assignment {

    private int assignmentId;
    private String title;
    private String deadline;
    private String status;
    private int courseId;

    public Assignment() {
    }

    public Assignment(int assignmentId, String title, String deadline,
                      String status, int courseId) {

        this.assignmentId = assignmentId;
        this.title = title;
        this.deadline = deadline;
        this.status = status;
        this.courseId = courseId;
    }

    public int getAssignmentId() {
        return assignmentId;
    }

    public void setAssignmentId(int assignmentId) {
        this.assignmentId = assignmentId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDeadline() {
        return deadline;
    }

    public void setDeadline(String deadline) {
        this.deadline = deadline;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    

}