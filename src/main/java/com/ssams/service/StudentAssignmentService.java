package com.ssams.service;

import com.ssams.database.DatabaseManager;

import javax.swing.table.DefaultTableModel;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class StudentAssignmentService {

    public DefaultTableModel getAssignments(String email) {

        DefaultTableModel model = new DefaultTableModel();

        model.setColumnIdentifiers(new String[] {

                "Assignment",
                "Course",
                "Deadline",
                "Status"

        });

        String sql =

                "SELECT a.title, c.course_name, a.deadline, a.status " +

                        "FROM assignments a " +

                        "JOIN courses c ON a.course_id=c.course_id";

        try (

                Connection conn = DatabaseManager.getConnection();

                Statement stmt = conn.createStatement();

                ResultSet rs = stmt.executeQuery(sql)

        ) {

            while (rs.next()) {

                model.addRow(new Object[] {

                        rs.getString("title"),

                        rs.getString("course_name"),

                        rs.getString("deadline"),

                        rs.getString("status")

                });

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return model;

    }

}