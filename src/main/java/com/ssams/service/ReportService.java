package com.ssams.service;

import com.ssams.database.DatabaseManager;

import javax.swing.table.DefaultTableModel;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class ReportService {

    //=========================================
    // Student Report
    //=========================================

    public DefaultTableModel getStudentReport() {

        DefaultTableModel model = new DefaultTableModel();

        model.setColumnIdentifiers(new String[]{
                "ID",
                "Student Number",
                "Name",
                "Email",
                "Course"
        });

        String sql =
                "SELECT s.student_id, s.student_number, s.name, s.email, c.course_name " +
                "FROM students s " +
                "JOIN courses c ON s.course_id = c.course_id";

        try (

                Connection conn = DatabaseManager.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)

        ) {

            while (rs.next()) {

                model.addRow(new Object[]{

                        rs.getInt("student_id"),
                        rs.getString("student_number"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("course_name")

                });

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return model;

    }

    //=========================================
    // Course Report
    //=========================================

    public DefaultTableModel getCourseReport() {

        DefaultTableModel model = new DefaultTableModel();

        model.setColumnIdentifiers(new String[]{
                "Course ID",
                "Course Name"
        });

        String sql =
                "SELECT * FROM courses";

        try (

                Connection conn = DatabaseManager.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)

        ) {

            while (rs.next()) {

                model.addRow(new Object[]{

                        rs.getInt("course_id"),
                        rs.getString("course_name")

                });

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return model;

    }

    //=========================================
    // Assignment Report
    //=========================================

    public DefaultTableModel getAssignmentReport() {

        DefaultTableModel model = new DefaultTableModel();

        model.setColumnIdentifiers(new String[]{
                "Assignment ID",
                "Title",
                "Deadline",
                "Status",
                "Course"
        });

        String sql =
                "SELECT a.assignment_id, a.title, a.deadline, a.status, c.course_name " +
                "FROM assignments a " +
                "JOIN courses c ON a.course_id = c.course_id";

        try (

                Connection conn = DatabaseManager.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)

        ) {

            while (rs.next()) {

                model.addRow(new Object[]{

                        rs.getInt("assignment_id"),
                        rs.getString("title"),
                        rs.getString("deadline"),
                        rs.getString("status"),
                        rs.getString("course_name")

                });

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return model;

    }

}