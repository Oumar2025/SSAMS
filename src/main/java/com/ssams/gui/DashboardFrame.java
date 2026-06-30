package com.ssams.gui;

import javax.swing.*;
import java.awt.*;
import com.ssams.Session;

public class DashboardFrame extends JFrame {
        private String userName;
        private String role;

        public DashboardFrame() {

                this.userName = Session.getCurrentUser().getName();
                this.role = Session.getCurrentUser().getRole();

                setTitle("SSAMS Dashboard");

                setSize(1100, 700);

                setLocationRelativeTo(null);

                setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

                setResizable(false);

                getContentPane().setBackground(new Color(245, 247, 250));

                JPanel panel = new JPanel();
                panel.setLayout(new BorderLayout());

                JLabel title = new JLabel(
                                "SMART STUDENT ASSIGNMENT SUBMISSION SYSTEM",
                                SwingConstants.CENTER);

                title.setFont(new Font("Segoe UI", Font.BOLD, 30));

                title.setForeground(new Color(30, 60, 120));

                JLabel welcome = new JLabel(
                                "<html><center>"
                                                + "<h2>Welcome, "
                                                + Session.getCurrentUser().getName()
                                                + " 👋</h2>"
                                                + "<p>"
                                                + Session.getCurrentUser().getRole().toUpperCase()
                                                + " PORTAL</p>"
                                                + "</center></html>",
                                SwingConstants.CENTER);

                welcome.setHorizontalAlignment(SwingConstants.CENTER);

                welcome.setFont(new Font("Segoe UI", Font.PLAIN, 16));

                welcome.setForeground(new Color(90, 90, 90));

                title.setFont(new Font("Segoe UI", Font.BOLD, 26));

                title.setForeground(new Color(25, 55, 109));

                title.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

                JPanel topPanel = new JPanel(new BorderLayout());

                topPanel.setBackground(new Color(245, 247, 250));

                JPanel header = new JPanel(new BorderLayout());

                header.add(title, BorderLayout.CENTER);

                header.add(welcome, BorderLayout.SOUTH);

                panel.add(header, BorderLayout.NORTH);

                JButton studentButton = createMenuButton("👥 Students");
                studentButton.addActionListener(e -> {

                        new StudentManagementFrame().setVisible(true);

                });

                JButton courseButton = createMenuButton("📚 Courses");
                courseButton.addActionListener(e -> {
                        new CourseManagementFrame().setVisible(true);
                });
                JButton assignmentButton = createMenuButton("📝 Assignments");
                assignmentButton.addActionListener(e -> {
                        new AssignmentManagementFrame().setVisible(true);
                });
                JButton reportButton = createMenuButton("📊 Reports");
                JButton reviewButton = createMenuButton("🔍 Review");
                reportButton.addActionListener(e -> {
                        new ReportFrame().setVisible(true);

                });
                reviewButton.addActionListener(e -> {

                        new SubmissionReviewFrame().setVisible(true);

                });
                JButton logoutButton = createMenuButton("🚪 Logout");

                JButton resultButton = createMenuButton("🎓 My Results");

                resultButton.addActionListener(e -> {

                        new StudentResultFrame();

                });

                // ======================================
                // Role Permissions
                // ======================================

                if (Session.getCurrentUser().getRole().equalsIgnoreCase("Student")) {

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

                JPanel centerPanel = new JPanel();

                centerPanel.setLayout(
                                new GridLayout(
                                                2,
                                                3,
                                                35,
                                                35));

                centerPanel.setBorder(
                                BorderFactory.createEmptyBorder(20, 20, 20, 20));

                centerPanel.setBackground(new Color(245, 247, 250));

                // ===============================
                // Role-Based Dashboard
                // ===============================

                if (role.equalsIgnoreCase("Admin")) {

                        centerPanel.add(studentButton);

                        centerPanel.add(courseButton);

                        centerPanel.add(assignmentButton);

                        centerPanel.add(reportButton);

                        centerPanel.add(reviewButton);

                }

                else if (role.equalsIgnoreCase("Lecturer")) {

                        centerPanel.add(assignmentButton);

                        centerPanel.add(reportButton);

                        centerPanel.add(reviewButton);

                } else if (role.equalsIgnoreCase("Student")) {

                        JButton myAssignmentsButton = createMenuButton("My Assignments");

                        myAssignmentsButton.addActionListener(e -> {

                                new StudentAssignmentFrame().setVisible(true);

                        });

                        centerPanel.add(myAssignmentsButton);

                        centerPanel.add(resultButton);

                }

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

                button.setFont(new Font("Segoe UI", Font.BOLD, 20));

                button.setPreferredSize(new Dimension(230, 130));

                button.setBackground(new Color(52, 152, 219));

                button.setForeground(Color.WHITE);

                button.setFocusPainted(false);

                button.setCursor(new Cursor(Cursor.HAND_CURSOR));

                button.setBorder(BorderFactory.createCompoundBorder(

                                BorderFactory.createLineBorder(
                                                new Color(41, 128, 185),
                                                2),

                                BorderFactory.createEmptyBorder(
                                                20,
                                                20,
                                                20,
                                                20)));

                return button;
        }

}