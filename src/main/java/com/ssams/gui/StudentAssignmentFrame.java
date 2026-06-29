package com.ssams.gui;

import com.ssams.Session;
import com.ssams.service.StudentAssignmentService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class StudentAssignmentFrame extends JFrame {

    private JTable table;

    private DefaultTableModel model;

    private JButton btnRefresh;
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

        btnClose = new JButton("Close");

        bottom.add(btnRefresh);

        bottom.add(btnClose);

        add(bottom, BorderLayout.SOUTH);

        btnRefresh.addActionListener(e -> loadAssignments());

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

}