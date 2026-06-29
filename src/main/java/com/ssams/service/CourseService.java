package com.ssams.service;

import com.ssams.database.DatabaseManager;
import com.ssams.model.Course;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.sql.ResultSet;

public class CourseService {

    // Add Course
    public boolean addCourse(String courseName) {

        String sql = "INSERT INTO courses(course_name) VALUES(?)";

        try (
                Connection conn = DatabaseManager.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, courseName);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();

        }

        return false;
    }

    public boolean courseExists(String courseName) {

        String sql = "SELECT course_id FROM courses WHERE course_name=?";

        try (

                Connection conn = DatabaseManager.getConnection();

                PreparedStatement ps = conn.prepareStatement(sql)

        ) {

            ps.setString(1, courseName);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        }

        catch (Exception e) {

            e.printStackTrace();

        }

        return false;

    }

    // Get All Courses
    public List<Course> getAllCourses() {

        List<Course> list = new ArrayList<>();

        String sql = "SELECT * FROM courses";

        try (
                Connection conn = DatabaseManager.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {

                Course c = new Course();

                c.setCourseId(rs.getInt("course_id"));
                c.setCourseName(rs.getString("course_name"));

                list.add(c);

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return list;
    }

    // Update Course
    public boolean updateCourse(Course course) {

        String sql = "UPDATE courses SET course_name=? WHERE course_id=?";

        try (
                Connection conn = DatabaseManager.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, course.getCourseName());
            ps.setInt(2, course.getCourseId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();

        }

        return false;
    }

    // Delete Course
    public boolean deleteCourse(int id) {

        String sql = "DELETE FROM courses WHERE course_id=?";

        try (
                Connection conn = DatabaseManager.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {

            e.printStackTrace();

        }

        return false;
    }

}