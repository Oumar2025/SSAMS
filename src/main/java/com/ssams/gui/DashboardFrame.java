package com.ssams.gui;

import javax.swing.*;
import java.awt.*;

public class DashboardFrame extends JFrame {
    private String userName;
    private String role;

    public DashboardFrame(String userName, String role) {

        this.userName = userName;
        this.role = role;

        setTitle("SSAMS Dashboard");

        setSize(900, 650);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setResizable(false);

        getContentPane().setBackground(new Color(245, 247, 250));

        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());

        JLabel title = new JLabel(
                "SMART STUDENT ASSIGNMENT SUBMISSION MANAGEMENT SYSTEM",
                SwingConstants.CENTER);

        title.setFont(new Font("Segoe UI", Font.BOLD, 26));

        title.setForeground(new Color(25, 55, 109));

        title.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        JPanel topPanel = new JPanel(new BorderLayout());

        topPanel.setBackground(new Color(245, 247, 250));

        topPanel.add(title, BorderLayout.NORTH);

        JLabel lblUser = new JLabel(

                "Logged in as : " + userName +
                        "    |    Role : " + role,

                SwingConstants.CENTER);

        lblUser.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        lblUser.setBorder(BorderFactory.createEmptyBorder(5, 0, 10, 0));

        topPanel.add(lblUser, BorderLayout.SOUTH);

        panel.add(topPanel, BorderLayout.NORTH);

        lblUser.setFont(new Font("Segoe UI", Font.PLAIN, 15));

        lblUser.setForeground(new Color(90, 90, 90));

        panel.add(lblUser, BorderLayout.BEFORE_FIRST_LINE);

        JButton studentButton = createMenuButton("Students");
        studentButton.addActionListener(e -> {

            new StudentManagementFrame().setVisible(true);

        });

        JButton courseButton = createMenuButton("Courses");
        courseButton.addActionListener(e -> {
            new CourseManagementFrame().setVisible(true);
        });
        JButton assignmentButton = createMenuButton("Assignments");
        assignmentButton.addActionListener(e -> {
            new AssignmentManagementFrame().setVisible(true);
        });
        JButton reportButton = createMenuButton("Reports");
        reportButton.addActionListener(e -> {
            new ReportFrame().setVisible(true);
        });
        JButton logoutButton = createMenuButton("Logout");

        // ======================================
        // Role Permissions
        // ======================================

        if (role.equalsIgnoreCase("Lecturer")) {

            studentButton.setEnabled(false);

            studentButton.setToolTipText(
                    "Only administrators can manage students.");

            courseButton.setToolTipText(
                    "Only administrators can manage courses.");

            assignmentButton.setToolTipText(
                    "Only administrators and lecturers can manage assignments.");

            courseButton.setEnabled(false);
            studentButton.setToolTipText(
                    "Only administrators can manage students.");

            courseButton.setToolTipText(
                    "Only administrators can manage courses.");

            assignmentButton.setToolTipText(
                    "Only administrators and lecturers can manage assignments.");

        }

        if (role.equalsIgnoreCase("Student")) {

            studentButton.setEnabled(false);
            studentButton.setToolTipText(
                    "Only administrators can manage students.");

            courseButton.setToolTipText(
                    "Only administrators can manage courses.");

            assignmentButton.setToolTipText(
                    "Only administrators and lecturers can manage assignments.");
            courseButton.setEnabled(false);
            studentButton.setToolTipText(
                    "Only administrators can manage students.");

            courseButton.setToolTipText(
                    "Only administrators can manage courses.");

            assignmentButton.setToolTipText(
                    "Only administrators and lecturers can manage assignments.");
            assignmentButton.setEnabled(false);
            studentButton.setToolTipText(
                    "Only administrators can manage students.");

            courseButton.setToolTipText(
                    "Only administrators can manage courses.");

            assignmentButton.setToolTipText(
                    "Only administrators and lecturers can manage assignments.");

        }

        JPanel centerPanel = new JPanel(new GridLayout(2, 2, 25, 25));

        centerPanel.setBorder(
                BorderFactory.createEmptyBorder(20, 20, 20, 20));

        centerPanel.setBackground(new Color(245, 247, 250));

        centerPanel.add(studentButton);
        centerPanel.add(courseButton);
        centerPanel.add(assignmentButton);
        centerPanel.add(reportButton);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));

        bottomPanel.setBackground(new Color(245, 247, 250));

        bottomPanel.add(logoutButton);

        panel.add(centerPanel, BorderLayout.CENTER);
        panel.add(bottomPanel, BorderLayout.SOUTH);

        add(panel);

        logoutButton.addActionListener(e -> {

            new LoginFrame().setVisible(true);

            dispose();

        });

    }

    private JButton createMenuButton(String text) {

        JButton button = new JButton(text);

        button.setFont(new Font("Segoe UI", Font.BOLD, 18));

        button.setFocusPainted(false);

        button.setBackground(new Color(52, 152, 219));

        button.setForeground(Color.WHITE);

        button.setPreferredSize(new Dimension(200, 100));

        button.setBorder(BorderFactory.createLineBorder(
                new Color(41, 128, 185),
                2));

        return button;

    }

}