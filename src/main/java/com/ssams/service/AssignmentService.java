package com.ssams.service;

import com.ssams.database.DatabaseManager;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class AssignmentService {

    public boolean addAssignment(String title,
                                 String deadline,
                                 String status,
                                 int courseId) {

        String sql =
                "INSERT INTO assignments(title, deadline, status, course_id) VALUES(?,?,?,?)";

        try (
                Connection conn = DatabaseManager.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)
        ) {

            ps.setString(1, title);
            ps.setString(2, deadline);
            ps.setString(3, status);
            ps.setInt(4, courseId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();

        }

        return false;
    }

}