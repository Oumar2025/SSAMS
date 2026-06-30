package com.ssams.service;

import com.ssams.database.DatabaseManager;
import com.ssams.model.Student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class StudentService {

    public boolean addStudent(Student student) {

        String sql = "INSERT INTO students(student_number,name,email,course_id) VALUES(?,?,?,?)";

        try {

            Connection connection = DatabaseManager.getConnection();

            PreparedStatement statement = connection.prepareStatement(sql);

            statement.setString(1, student.getStudentNumber());
            statement.setString(2, student.getName());
            statement.setString(3, student.getEmail());
            statement.setInt(4, student.getCourseId());

            int rows = statement.executeUpdate();

            statement.close();
            DatabaseManager.closeConnection(connection);

            return rows > 0;

        } catch (Exception e) {

            e.printStackTrace();

        }

        return false;
    }

    public boolean studentNumberExists(String studentNumber) {

        String sql = "SELECT student_id FROM students WHERE student_number=?";

        try (

                Connection conn = DatabaseManager.getConnection();

                PreparedStatement ps = conn.prepareStatement(sql)

        ) {

            ps.setString(1, studentNumber);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        }

        catch (Exception e) {

            e.printStackTrace();

        }

        return false;

    }

    public boolean updateStudent(Student student) {

        String sql = "UPDATE students SET " +
                "student_number=?, " +
                "name=?, " +
                "email=?, " +
                "course_id=? " +
                "WHERE student_id=?";

        try (
                Connection conn = DatabaseManager.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, student.getStudentNumber());
            pstmt.setString(2, student.getName());
            pstmt.setString(3, student.getEmail());
            pstmt.setInt(4, student.getCourseId());
            pstmt.setInt(5, student.getStudentId());

            return pstmt.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();

        }

        return false;
    }

    public boolean deleteStudent(int studentId) {

        String sql = "DELETE FROM students WHERE student_id=?";

        try (
                Connection conn = DatabaseManager.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, studentId);

            return pstmt.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();

        }

        return false;
    }

    public int getStudentIdByUserId(int userId) {

        String sql = "SELECT student_id FROM students WHERE user_id=?";

        try (

                Connection conn = DatabaseManager.getConnection();

                PreparedStatement ps = conn.prepareStatement(sql)

        ) {

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return rs.getInt("student_id");

            }

        }

        catch (Exception e) {

            e.printStackTrace();

        }

        return -1;

    }

}