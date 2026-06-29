package com.ssams.model;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.ssams.database.DatabaseManager;

public class Submission {

    private int submissionId;
    private int studentId;
    private int assignmentId;

    private String fileName;
    private String filePath;

    private String submitDate;

    private String status;

    private String grade;

    private String feedback;

    public int getSubmissionId() {
        return submissionId;
    }

    public void setSubmissionId(int submissionId) {
        this.submissionId = submissionId;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public int getAssignmentId() {
        return assignmentId;
    }

    public void setAssignmentId(int assignmentId) {
        this.assignmentId = assignmentId;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public String getSubmitDate() {
        return submitDate;
    }

    public void setSubmitDate(String submitDate) {
        this.submitDate = submitDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public String getFeedback() {
        return feedback;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    public boolean reviewSubmission(int submissionId,
            String grade,
            String feedback) {

        String sql = "UPDATE submissions " +
                "SET grade=?, feedback=?, status='Reviewed' " +
                "WHERE submission_id=?";

        try (

                Connection conn = DatabaseManager.getConnection();

                PreparedStatement ps = conn.prepareStatement(sql)

        ) {

            ps.setString(1, grade);

            ps.setString(2, feedback);

            ps.setInt(3, submissionId);

            return ps.executeUpdate() > 0;

        }

        catch (Exception e) {

            e.printStackTrace();

        }

        return false;

    }

}