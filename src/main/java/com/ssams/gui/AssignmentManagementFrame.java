package com.ssams.gui;

import com.ssams.database.DatabaseManager;
import com.ssams.model.Assignment;
import com.ssams.service.AssignmentService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import com.ssams.Session;

public class AssignmentManagementFrame extends JFrame {

    private JTextField txtTitle;
    private JTextField txtDeadline;
    private JTextField txtStatus;

    private JComboBox<String> cmbCourse;

    private JTable table;
    private DefaultTableModel model;

    private JButton btnAdd;
    private JButton btnUpdate;
    private JButton btnDelete;
    private JButton btnClear;

    private AssignmentService service = new AssignmentService();

    private int selectedAssignmentId = -1;
    private int selectedCourseId = -1;

    public AssignmentManagementFrame() {
        String role = Session.getCurrentUser().getRole();

        if (!(role.equalsIgnoreCase("Admin")
                || role.equalsIgnoreCase("Lecturer"))) {

            JOptionPane.showMessageDialog(
                    this,
                    "Access Denied!\nOnly Administrators and Lecturers can manage assignments.");

            dispose();
            return;
        }

        setTitle("Assignment Management");

        setSize(900, 550);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout(10, 10));

        // -----------------------------------
        // Form Panel
        // -----------------------------------

        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));

        formPanel.add(new JLabel("Assignment Title"));

        txtTitle = new JTextField();

        formPanel.add(txtTitle);

        formPanel.add(new JLabel("Deadline (YYYY-MM-DD)"));

        txtDeadline = new JTextField();

        formPanel.add(txtDeadline);

        formPanel.add(new JLabel("Status"));

        txtStatus = new JTextField();

        formPanel.add(txtStatus);

        formPanel.add(new JLabel("Course"));

        cmbCourse = new JComboBox<>();

        cmbCourse.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        cmbCourse.setPreferredSize(new Dimension(220, 30));

        formPanel.add(cmbCourse);

        // -----------------------------------
        // Buttons
        // -----------------------------------

        JPanel buttonPanel = new JPanel();

        btnAdd = new JButton("Add");
        btnUpdate = new JButton("Update");
        btnDelete = new JButton("Delete");
        btnClear = new JButton("Clear");

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnClear);

        // -----------------------------------
        // Table
        // -----------------------------------

        model = new DefaultTableModel(

                new String[] {
                        "ID",
                        "Title",
                        "Deadline",
                        "Status",
                        "Course ID"
                }, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {

                return false;

            }

        };

        table = new JTable(model);

        JScrollPane scrollPane = new JScrollPane(table);

        // -----------------------------------
        // Layout
        // -----------------------------------

        JPanel north = new JPanel(new BorderLayout());

        north.add(formPanel, BorderLayout.CENTER);

        north.add(buttonPanel, BorderLayout.SOUTH);

        add(north, BorderLayout.NORTH);

        add(scrollPane, BorderLayout.CENTER);

        // -----------------------------------
        // Load Data
        // -----------------------------------

        loadCourses();

        loadAssignments();

        // -----------------------------------
        // Events
        // -----------------------------------

        btnAdd.addActionListener(e -> addAssignment());

        btnUpdate.addActionListener(e -> updateAssignment());

        btnDelete.addActionListener(e -> deleteAssignment());

        btnClear.addActionListener(e -> clearFields());

        table.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {

                int row = table.getSelectedRow();

                if (row != -1) {

                    selectedAssignmentId = Integer.parseInt(model.getValueAt(row, 0).toString());

                    txtTitle.setText(
                            model.getValueAt(row, 1).toString());

                    txtDeadline.setText(
                            model.getValueAt(row, 2).toString());

                    txtStatus.setText(
                            model.getValueAt(row, 3).toString());

                    selectedCourseId = Integer.parseInt(model.getValueAt(row, 4).toString());

                    cmbCourse.setSelectedItem(String.valueOf(selectedCourseId));

                }

            }

        });

        setVisible(true);

    }

    // ======================================
    // Load Courses into ComboBox
    // ======================================

    private void loadCourses() {

        cmbCourse.removeAllItems();

        try (
                Connection conn = DatabaseManager.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(
                        "SELECT course_id, course_name FROM courses")) {

            while (rs.next()) {

                cmbCourse.addItem(
                        rs.getInt("course_id") + " - " +
                                rs.getString("course_name"));

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

    // ======================================
    // Load Assignments
    // ======================================

    private void loadAssignments() {

        model.setRowCount(0);

        for (Assignment assignment : service.getAllAssignments()) {

            model.addRow(new Object[] {

                    assignment.getAssignmentId(),
                    assignment.getTitle(),
                    assignment.getDeadline(),
                    assignment.getStatus(),
                    assignment.getCourseId()

            });

        }

    }

    // ======================================
    // Add Assignment
    // ======================================

    private void addAssignment() {

        String title = txtTitle.getText().trim();

        String deadline = txtDeadline.getText().trim();

        String status = txtStatus.getText().trim();
        if (service.assignmentExists(
                txtTitle.getText().trim())) {

            JOptionPane.showMessageDialog(

                    this,

                    "Assignment already exists.",

                    "Duplicate Record",

                    JOptionPane.WARNING_MESSAGE);

            txtTitle.requestFocus();

            return;

        }

        if (title.isEmpty()
                || deadline.isEmpty()
                || status.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please fill in all fields.");

            return;
        }

        String selectedCourse = cmbCourse.getSelectedItem().toString();

        int courseId = Integer.parseInt(selectedCourse.split(" - ")[0]);

        boolean success = service.addAssignment(
                title,
                deadline,
                status,
                courseId);

        if (success) {

            JOptionPane.showMessageDialog(
                    this,
                    "Assignment Added Successfully.");

            clearFields();

            loadAssignments();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Failed to Add Assignment.");

        }

    }

    // ======================================
    // Update Assignment
    // ======================================

    private void updateAssignment() {

        if (selectedAssignmentId == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select an assignment first.");

            return;
        }

        String title = txtTitle.getText().trim();
        String deadline = txtDeadline.getText().trim();
        String status = txtStatus.getText().trim();

        if (title.isEmpty() || deadline.isEmpty() || status.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please fill in all fields.");

            return;
        }

        String selectedCourse = cmbCourse.getSelectedItem().toString();

        int courseId = Integer.parseInt(selectedCourse.split(" - ")[0]);

        Assignment assignment = new Assignment();

        assignment.setAssignmentId(selectedAssignmentId);
        assignment.setTitle(title);
        assignment.setDeadline(deadline);
        assignment.setStatus(status);
        assignment.setCourseId(courseId);

        if (service.updateAssignment(assignment)) {

            JOptionPane.showMessageDialog(
                    this,
                    "Assignment updated successfully.");

            clearFields();

            loadAssignments();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Update failed.");

        }

    }

    // ======================================
    // Delete Assignment
    // ======================================

    private void deleteAssignment() {

        if (selectedAssignmentId == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select an assignment first.");

            return;
        }

        int option = JOptionPane.showConfirmDialog(

                this,
                "Are you sure you want to delete this assignment?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION

        );

        if (option == JOptionPane.YES_OPTION) {

            if (service.deleteAssignment(selectedAssignmentId)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Assignment deleted successfully.");

                clearFields();

                loadAssignments();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Delete failed.");

            }

        }

    }

    // ======================================
    // Clear Fields
    // ======================================

    private void clearFields() {

        txtTitle.setText("");

        txtDeadline.setText("");

        txtStatus.setText("");

        if (cmbCourse.getItemCount() > 0) {

            cmbCourse.setSelectedIndex(0);

        }

        selectedAssignmentId = -1;

        selectedCourseId = -1;

        table.clearSelection();

    }

}
