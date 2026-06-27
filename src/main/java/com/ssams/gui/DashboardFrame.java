package com.ssams.gui;

import javax.swing.*;
import java.awt.*;

public class DashboardFrame extends JFrame {

    public DashboardFrame() {

        setTitle("SSAMS Dashboard");
        setSize(700,500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());

        JLabel title = new JLabel(
                "Student Assignment Submission Management System",
                SwingConstants.CENTER);

        title.setFont(new Font("Arial", Font.BOLD, 20));

        panel.add(title, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(3,2,20,20));

        JButton studentButton = new JButton("Students");
        studentButton.addActionListener(e -> {

    new StudentManagementFrame().setVisible(true);

});

        
        JButton courseButton = new JButton("Courses");
        courseButton.addActionListener(e -> {
            new CourseManagementFrame().setVisible(true);
        });
        JButton assignmentButton = new JButton("Assignments");
        assignmentButton.addActionListener(e -> {
            new AssignmentManagementFrame().setVisible(true);
        });
        JButton reportButton = new JButton("Reports");
        JButton logoutButton = new JButton("Logout");
        

        buttonPanel.add(studentButton);
        buttonPanel.add(courseButton);
        buttonPanel.add(assignmentButton);
        buttonPanel.add(reportButton);
        buttonPanel.add(logoutButton);
       
        

        panel.add(buttonPanel, BorderLayout.CENTER);

        add(panel);

        logoutButton.addActionListener(e -> {

            new LoginFrame().setVisible(true);

            dispose();

       

        });

    }

}