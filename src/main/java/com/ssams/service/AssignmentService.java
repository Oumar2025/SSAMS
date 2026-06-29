package com.ssams.service;

import com.ssams.database.DatabaseManager;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.ssams.model.Assignment;

import java.sql.ResultSet;
import java.sql.Statement;

import java.util.ArrayList;
import java.util.List;

public class AssignmentService {

    public boolean addAssignment(String title,
            String deadline,
            String status,
            int courseId) {

        String sql = "INSERT INTO assignments(title, deadline, status, course_id) VALUES(?,?,?,?)";

        try (
                Connection conn = DatabaseManager.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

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

    public boolean assignmentExists(String title) {

        String sql = "SELECT assignment_id FROM assignments WHERE title=?";

        try (

                Connection conn = DatabaseManager.getConnection();

                PreparedStatement ps = conn.prepareStatement(sql)

        ) {

            ps.setString(1, title);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        }

        catch (Exception e) {

            e.printStackTrace();

        }

        return false;

    }

    public List<Assignment> getAllAssignments() {

        List<Assignment> assignments = new ArrayList<>();

        String sql = "SELECT * FROM assignments";

        try (
                Connection conn = DatabaseManager.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {

                Assignment a = new Assignment();

                a.setAssignmentId(rs.getInt("assignment_id"));
                a.setTitle(rs.getString("title"));
                a.setDeadline(rs.getString("deadline"));
                a.setStatus(rs.getString("status"));
                a.setCourseId(rs.getInt("course_id"));

                assignments.add(a);

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return assignments;

    }

    public boolean updateAssignment(Assignment assignment) {

        String sql = "UPDATE assignments SET title=?, deadline=?, status=?, course_id=? WHERE assignment_id=?";

        try (
                Connection conn = DatabaseManager.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, assignment.getTitle());
            ps.setString(2, assignment.getDeadline());
            ps.setString(3, assignment.getStatus());
            ps.setInt(4, assignment.getCourseId());
            ps.setInt(5, assignment.getAssignmentId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();

        }

        return false;

    }

    public boolean deleteAssignment(int assignmentId) {

        String sql = "DELETE FROM assignments WHERE assignment_id=?";

        try (
                Connection conn = DatabaseManager.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, assignmentId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();

        }

        return false;

    }

}