package com.ssams.gui;

import com.ssams.Session;
import com.ssams.service.StudentAssignmentService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

import com.ssams.model.Submission;
import com.ssams.service.SubmissionService;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

import javax.swing.filechooser.FileNameExtensionFilter;

public class StudentAssignmentFrame extends JFrame {

    private JTable table;

    private DefaultTableModel model;

    private JButton btnRefresh;
    private JButton btnUpload;
    private JButton btnClose;

    public StudentAssignmentFrame() {

        setTitle("My Assignments");

        setSize(850, 550);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout(10, 10));

        JLabel title = new JLabel(
                "My Assignments",
                SwingConstants.CENTER);

        title.setFont(new Font("Segoe UI", Font.BOLD, 22));

        add(title, BorderLayout.NORTH);

        model = new DefaultTableModel();

        table = new JTable(model);

        table.setRowHeight(28);

        JScrollPane scrollPane = new JScrollPane(table);

        add(scrollPane, BorderLayout.CENTER);

        JPanel bottom = new JPanel();

        btnRefresh = new JButton("Refresh");

        btnUpload = new JButton("Upload Assignment");

        btnClose = new JButton("Close");

        bottom.add(btnRefresh);

        bottom.add(btnUpload);

        bottom.add(btnClose);

        add(bottom, BorderLayout.SOUTH);

        btnRefresh.addActionListener(e -> loadAssignments());

        btnUpload.addActionListener(e -> uploadAssignment());

        btnClose.addActionListener(e -> dispose());

        loadAssignments();

        setVisible(true);

    }

    private void loadAssignments() {

        StudentAssignmentService service = new StudentAssignmentService();

        table.setModel(
                service.getAssignments(
                        Session.getCurrentUser().getEmail()));

    }

    private void uploadAssignment() {

        int row = table.getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select an assignment.");

            return;
        }

        JFileChooser chooser = new JFileChooser();

        chooser.setFileFilter(

                new FileNameExtensionFilter(

                        "PDF & Word Files",

                        "pdf",

                        "doc",

                        "docx"));

        int option = chooser.showOpenDialog(this);

        if (option != JFileChooser.APPROVE_OPTION) {

            return;

        }

        try {

            File selectedFile = chooser.getSelectedFile();

            File uploadFolder = new File("uploads");

            if (!uploadFolder.exists()) {

                uploadFolder.mkdirs();

            }

            File destination = new File(

                    uploadFolder,

                    selectedFile.getName());

            Files.copy(

                    selectedFile.toPath(),

                    destination.toPath(),

                    StandardCopyOption.REPLACE_EXISTING);

            Submission submission = new Submission();

            // Temporary values until we connect to the logged-in student
            submission.setStudentId(1);

            submission.setAssignmentId(row + 1);

            submission.setFileName(selectedFile.getName());

            submission.setFilePath(destination.getAbsolutePath());

            submission.setStatus("Submitted");

            submission.setGrade("");

            submission.setFeedback("");

            SubmissionService service = new SubmissionService();

            if (service.submitAssignment(submission)) {

                JOptionPane.showMessageDialog(

                        this,

                        "Assignment submitted successfully!");

            } else {

                JOptionPane.showMessageDialog(

                        this,

                        "Submission failed.");

            }

        } catch (Exception ex) {

            ex.printStackTrace();

            JOptionPane.showMessageDialog(

                    this,

                    ex.getMessage());

        }

    }

}