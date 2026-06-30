package com.ssams.gui;

import com.ssams.Session;
import com.ssams.service.StudentService;
import com.ssams.service.SubmissionService;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class StudentResultFrame extends JFrame {

    private JTable table;

    private JLabel lblSubmitted;

    private JLabel lblReviewed;

    private JLabel lblPending;

    private JLabel lblAverage;

    private JButton btnOpen;
    private JButton btnRefresh;
    private JButton btnClose;

    private SubmissionService service = new SubmissionService();
    private StudentService studentService = new StudentService();

    public StudentResultFrame() {

        setTitle("My Results");

        setSize(900, 500);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout());

        JLabel title = new JLabel(
                "My Assignment Results",
                SwingConstants.CENTER);

        title.setFont(
                new Font("Segoe UI", Font.BOLD, 22));

        add(title, BorderLayout.NORTH);

        table = new JTable();

        JScrollPane scroll = new JScrollPane(table);

        add(scroll, BorderLayout.CENTER);

        JPanel bottom = new JPanel();

        btnOpen = new JButton("Open File");

        btnRefresh = new JButton("Refresh");

        btnClose = new JButton("Close");

        bottom.add(btnOpen);

        bottom.add(btnRefresh);

        bottom.add(btnClose);

        // ==============================
        // Top Panel
        // ==============================

        JPanel topPanel = new JPanel(new BorderLayout());

        topPanel.setBackground(Color.WHITE);

        topPanel.add(title, BorderLayout.NORTH);

        JPanel statsPanel = new JPanel(new GridLayout(1, 4, 15, 15));

        statsPanel.setBorder(
                BorderFactory.createEmptyBorder(
                        15,
                        15,
                        15,
                        15));

        lblSubmitted = createStatLabel("Submitted : 0");

        lblReviewed = createStatLabel("Reviewed : 0");

        lblPending = createStatLabel("Pending : 0");

        lblAverage = createStatLabel("Average : -");

        statsPanel.add(lblSubmitted);

        statsPanel.add(lblReviewed);

        statsPanel.add(lblPending);

        statsPanel.add(lblAverage);

        topPanel.add(statsPanel, BorderLayout.CENTER);

        add(topPanel, BorderLayout.NORTH);

        btnOpen.addActionListener(e -> openFile());

        btnRefresh.addActionListener(e -> loadResults());

        btnClose.addActionListener(e -> dispose());

        loadResults();

        setVisible(true);

    }

    private void loadResults() {

        int studentId = studentService.getStudentIdByUserId(

                Session.getCurrentUser().getId()

        );

        table.setModel(

                service.getStudentResults(studentId)

        );

        lblSubmitted.setText(
                "Submitted : "
                        + service.getSubmittedCount(studentId));

        lblReviewed.setText(
                "Reviewed : "
                        + service.getReviewedCount(studentId));

        lblPending.setText(
                "Pending : "
                        + service.getPendingCount(studentId));

        lblAverage.setText(
                "Average : "
                        + service.getAverageGrade(studentId));

        table.setRowHeight(30);

        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        table.getTableHeader().setFont(
                new Font("Segoe UI", Font.BOLD, 14));

        table.getTableHeader().setBackground(
                new Color(52, 152, 219));

        table.getTableHeader().setForeground(Color.WHITE);

        table.setSelectionBackground(
                new Color(184, 207, 229));

    }

    private void openFile() {

        int row = table.getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a submission.");

            return;
        }

        try {

            String fileName = table.getValueAt(row, 6).toString();

            File file = new File("uploads", fileName);

            if (!file.exists()) {

                JOptionPane.showMessageDialog(
                        this,
                        "File not found.");

                return;

            }

            Desktop.getDesktop().open(file);

        }

        catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to open file.");

        }

    }

    private JLabel createStatLabel(String text) {

        JLabel label = new JLabel(text);

        label.setHorizontalAlignment(SwingConstants.CENTER);

        label.setFont(
                new Font("Segoe UI",
                        Font.BOLD,
                        18));

        label.setOpaque(true);

        label.setBackground(new Color(52, 152, 219));

        label.setForeground(Color.WHITE);

        label.setBorder(
                BorderFactory.createEmptyBorder(
                        20,
                        20,
                        20,
                        20));

        return label;

    }
}