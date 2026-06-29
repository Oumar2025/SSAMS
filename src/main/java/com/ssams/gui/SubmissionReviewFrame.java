package com.ssams.gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import com.ssams.service.SubmissionService;

import java.awt.*;
import java.io.File;

public class SubmissionReviewFrame extends JFrame {

    private JTable table;
    private SubmissionService service = new SubmissionService();
    private DefaultTableModel model;

    private JButton btnOpen;
    private JButton btnSave;
    private JButton btnRefresh;

    private JTextField txtGrade;
    private JTextArea txtFeedback;

    public SubmissionReviewFrame() {

        setTitle("Lecturer Submission Review");

        setSize(1100, 650);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout(10, 10));

        // ==========================
        // TABLE
        // ==========================

        model = new DefaultTableModel();

        model.setColumnIdentifiers(new String[] {

                "Submission ID",
                "Student",
                "Assignment",
                "File",
                "Status",
                "Grade"

        });

        table = new JTable(model);

        table.setRowHeight(28);

        table.getTableHeader().setFont(
                new Font("Segoe UI", Font.BOLD, 14));

        JScrollPane scroll = new JScrollPane(table);

        add(scroll, BorderLayout.CENTER);

        // ==========================
        // RIGHT PANEL
        // ==========================

        JPanel rightPanel = new JPanel(new BorderLayout(10, 10));

        JPanel form = new JPanel(new GridLayout(4, 1, 5, 5));

        form.add(new JLabel("Grade"));

        txtGrade = new JTextField();

        form.add(txtGrade);

        form.add(new JLabel("Feedback"));

        txtFeedback = new JTextArea(6, 20);

        rightPanel.add(form, BorderLayout.NORTH);

        rightPanel.add(
                new JScrollPane(txtFeedback),
                BorderLayout.CENTER);

        // ==========================
        // BUTTONS
        // ==========================

        JPanel bottom = new JPanel();

        btnOpen = new JButton("Open File");

        btnSave = new JButton("Save Review");

        btnRefresh = new JButton("Refresh");

        bottom.add(btnOpen);
        bottom.add(btnSave);
        bottom.add(btnRefresh);
        btnOpen.addActionListener(e -> openSelectedFile());

        btnRefresh.addActionListener(e -> loadSubmissions());
        btnSave.addActionListener(e -> saveReview());

        rightPanel.add(bottom,
                BorderLayout.SOUTH);

        add(rightPanel,
                BorderLayout.EAST);

        table.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {

                int row = table.getSelectedRow();

                if (row != -1) {

                    Object grade = table.getValueAt(row, 5);

                    Object feedback = table.getValueAt(row, 6);

                    txtGrade.setText(
                            grade == null ? "" : grade.toString());

                    txtFeedback.setText(
                            feedback == null ? "" : feedback.toString());

                }

            }

        });

        loadSubmissions();

    }

    private void loadSubmissions() {

        table.setModel(service.getAllSubmissions());

        table.getColumnModel().getColumn(7).setMinWidth(0);
        table.getColumnModel().getColumn(7).setMaxWidth(0);
        table.getColumnModel().getColumn(7).setWidth(0);

    }

    private void openSelectedFile() {

        int row = table.getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a submission first.");

            return;
        }

        try {

            String path = table.getValueAt(row, 7).toString();

            File file = new File(path);

            if (!file.exists()) {

                JOptionPane.showMessageDialog(
                        this,
                        "File not found.");

                return;
            }

            Desktop.getDesktop().open(file);

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to open file.\n" + ex.getMessage());

        }

    }

    private void saveReview() {

        int row = table.getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a submission.");

            return;

        }

        String grade = txtGrade.getText().trim();

        String feedback = txtFeedback.getText().trim();

        if (grade.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a grade.");

            txtGrade.requestFocus();

            return;

        }

        int submissionId = Integer.parseInt(
                table.getValueAt(row, 0).toString());

        boolean success = service.reviewSubmission(
                submissionId,
                grade,
                feedback);

        if (success) {

            JOptionPane.showMessageDialog(
                    this,
                    "Review saved successfully.");

            loadSubmissions();

            txtGrade.setText("");

            txtFeedback.setText("");

        }

        else {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to save review.");

        }

    }

}