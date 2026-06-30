package com.ssams.service;

import com.ssams.database.DatabaseManager;
import com.ssams.model.Submission;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.swing.table.DefaultTableModel;
import java.sql.Statement;

public class SubmissionService {

    public boolean submitAssignment(Submission submission) {

        String sql = "INSERT INTO submissions "
                + "(student_id, assignment_id, file_name, file_path, "
                + "submit_date, status, grade, feedback) "
                + "VALUES (?, ?, ?, ?, NOW(), ?, ?, ?)";

        try (

                Connection conn = DatabaseManager.getConnection();

                PreparedStatement ps = conn.prepareStatement(sql)

        ) {

            ps.setInt(1, submission.getStudentId());
            ps.setInt(2, submission.getAssignmentId());

            ps.setString(3, submission.getFileName());
            ps.setString(4, submission.getFilePath());

            ps.setString(5, submission.getStatus());

            ps.setString(6, submission.getGrade());

            ps.setString(7, submission.getFeedback());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();

        }

        return false;

    }

    public DefaultTableModel getAllSubmissions() {

        DefaultTableModel model = new DefaultTableModel();

        model.setColumnIdentifiers(new String[] {
                "ID",
                "Student",
                "Assignment",
                "File",
                "Status",
                "Grade",
                "Feedback",
                "Path"
        });

        String sql = "SELECT s.submission_id, " +
                "st.name AS student_name, " +
                "a.title AS assignment_title, " +
                "s.file_name, " +
                "s.status, " +
                "s.grade, " +
                "s.feedback, " +
                "s.file_path " +
                "FROM submissions s " +
                "JOIN students st ON s.student_id = st.student_id " +
                "JOIN assignments a ON s.assignment_id = a.assignment_id";

        try (

                Connection conn = DatabaseManager.getConnection();

                Statement stmt = conn.createStatement();

                ResultSet rs = stmt.executeQuery(sql)

        ) {

            while (rs.next()) {

                model.addRow(new Object[] {

                        rs.getInt("submission_id"),
                        rs.getString("student_name"),
                        rs.getString("assignment_title"),
                        rs.getString("file_name"),
                        rs.getString("status"),
                        rs.getString("grade"),
                        rs.getString("feedback"),
                        rs.getString("file_path")

                });

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return model;
    }

    // ===================================================
    // Review Submission
    // ===================================================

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

        } catch (Exception e) {

            e.printStackTrace();

        }

        return false;
    }

    // =====================================
    // Student Result
    // =====================================

    public DefaultTableModel getStudentResults(int studentId) {

        DefaultTableModel model = new DefaultTableModel();

        model.setColumnIdentifiers(new String[] {
                "Submission ID",
                "Assignment",
                "Submit Date",
                "Status",
                "Grade",
                "Feedback",
                "File"
        });

        String sql = "SELECT s.submission_id, " +
                "a.title, " +
                "s.submit_date, " +
                "s.status, " +
                "s.grade, " +
                "s.feedback, " +
                "s.file_name " +
                "FROM submissions s " +
                "JOIN assignments a ON s.assignment_id = a.assignment_id " +
                "WHERE s.student_id=? " +
                "ORDER BY s.submit_date DESC";

        try (

                Connection conn = DatabaseManager.getConnection();

                PreparedStatement ps = conn.prepareStatement(sql)

        ) {

            ps.setInt(1, studentId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                model.addRow(new Object[] {

                        rs.getInt("submission_id"),
                        rs.getString("title"),
                        rs.getString("submit_date"),
                        rs.getString("status"),
                        rs.getString("grade"),
                        rs.getString("feedback"),
                        rs.getString("file_name")

                });

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return model;

    }

    public int getSubmittedCount(int studentId) {

        String sql = "SELECT COUNT(*) FROM submissions WHERE student_id=?";

        try (
                Connection conn = DatabaseManager.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, studentId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return rs.getInt(1);

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return 0;

    }

    public int getReviewedCount(int studentId) {

        String sql = "SELECT COUNT(*) FROM submissions WHERE student_id=? AND status='Reviewed'";

        try (
                Connection conn = DatabaseManager.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, studentId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return rs.getInt(1);

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return 0;

    }

    public int getPendingCount(int studentId) {

        String sql = "SELECT COUNT(*) FROM submissions WHERE student_id=? AND status='Submitted'";

        try (
                Connection conn = DatabaseManager.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, studentId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return rs.getInt(1);

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return 0;

    }

    public String getAverageGrade(int studentId) {

        String sql = "SELECT AVG(CASE " +
                "WHEN grade='A' THEN 4 " +
                "WHEN grade='B' THEN 3 " +
                "WHEN grade='C' THEN 2 " +
                "WHEN grade='D' THEN 1 " +
                "WHEN grade='E' THEN 0 " +
                "ELSE NULL END) avgGrade " +
                "FROM submissions WHERE student_id=?";

        try (
                Connection conn = DatabaseManager.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, studentId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                double avg = rs.getDouble("avgGrade");

                return String.format("%.2f", avg);

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return "-";

    }

}
