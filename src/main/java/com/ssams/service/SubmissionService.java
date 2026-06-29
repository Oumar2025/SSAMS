package com.ssams.service;

import com.ssams.database.DatabaseManager;
import com.ssams.model.Submission;

import java.sql.Connection;
import java.sql.PreparedStatement;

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

}
