
package com.ssams.gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;

import com.ssams.database.DatabaseManager;
import com.ssams.model.Student;
import com.ssams.service.StudentService;

import java.util.HashMap;
import java.util.Map;

import com.ssams.Session;

public class StudentManagementFrame extends JFrame {

    private JTextField txtStudentNumber;
    private JTextField txtName;
    private JTextField txtEmail;
    private JComboBox<String> cmbCourse;

    private Map<String, Integer> courseMap = new HashMap<>();

    private JButton btnAdd;
    private JButton btnUpdate;
    private JButton btnDelete;
    private JButton btnClear;

    private JTable studentTable;
    private DefaultTableModel model;

    private int selectedStudentId = -1;

    public StudentManagementFrame() {
        // ======================================
        // Role Security
        // ======================================

        if (!Session.getCurrentUser().getRole().equalsIgnoreCase("Admin")) {

            JOptionPane.showMessageDialog(
                    this,
                    "Access Denied!\nOnly Administrators can manage students.");

            dispose();
            return;
        }

        setTitle("Student Management");

        setSize(950, 650);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        getContentPane().setBackground(new Color(245, 247, 250));

        JPanel formPanel = new JPanel(new GridLayout(4, 2, 15, 15));

        formPanel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createTitledBorder(
                                BorderFactory.createLineBorder(new Color(52, 152, 219), 2),
                                "Student Information"),
                        BorderFactory.createEmptyBorder(15, 15, 15, 15)));

        formPanel.setBackground(Color.WHITE);
        JLabel lblStudentNumber = new JLabel("Student Number");
        lblStudentNumber.setFont(new Font("Segoe UI", Font.BOLD, 14));
        formPanel.add(lblStudentNumber);

        txtStudentNumber = new JTextField();

        txtStudentNumber.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        txtStudentNumber.setPreferredSize(new Dimension(220, 30));

        formPanel.add(txtStudentNumber);
        formPanel.add(txtStudentNumber);

        JLabel lblName = new JLabel("Name");
        lblName.setFont(new Font("Segoe UI", Font.BOLD, 14));
        formPanel.add(lblName);

        txtName = new JTextField();

        txtName.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        txtName.setPreferredSize(new Dimension(220, 30));

        formPanel.add(txtName);
        formPanel.add(txtName);

        JLabel lblEmail = new JLabel("Email");
        lblEmail.setFont(new Font("Segoe UI", Font.BOLD, 14));
        formPanel.add(lblEmail);

        txtEmail = new JTextField();

        txtEmail.setFont(new Font("Segoe UI", Font.PLAIN, 14));

        txtEmail.setPreferredSize(new Dimension(220, 30));

        formPanel.add(txtEmail);
        formPanel.add(txtEmail);

        JLabel lblCourse = new JLabel("Course");
        lblCourse.setFont(new Font("Segoe UI", Font.BOLD, 14));
        formPanel.add(lblCourse);

        cmbCourse = new JComboBox<>();
        formPanel.add(cmbCourse);

        JPanel buttonPanel = new JPanel();

        buttonPanel.setBackground(new Color(245, 247, 250));

        buttonPanel.setBorder(
                BorderFactory.createEmptyBorder(10, 10, 15, 10));

        btnAdd = new JButton("Add");
        btnUpdate = new JButton("Update");
        btnDelete = new JButton("Delete");
        btnClear = new JButton("Clear");

        styleButton(btnAdd);
        styleButton(btnUpdate);
        styleButton(btnDelete);
        styleButton(btnClear);

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnClear);

        model = new DefaultTableModel();

        model.addColumn("ID");
        model.addColumn("Student Number");
        model.addColumn("Name");
        model.addColumn("Email");
        model.addColumn("Course ID");

        studentTable = new JTable(model);
        studentTable = new JTable(model);

        studentTable.setRowHeight(30);

        studentTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));

        studentTable.getTableHeader().setFont(
                new Font("Segoe UI", Font.BOLD, 14));

        studentTable.getTableHeader().setBackground(
                new Color(52, 152, 219));

        studentTable.getTableHeader().setForeground(Color.WHITE);

        studentTable.setSelectionBackground(
                new Color(184, 207, 229));

        studentTable.setGridColor(Color.LIGHT_GRAY);

        studentTable.setShowGrid(true);

        JScrollPane scrollPane = new JScrollPane(studentTable);
        scrollPane.setBorder(
                BorderFactory.createLineBorder(Color.LIGHT_GRAY));

        add(formPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        btnAdd.addActionListener(e -> addStudent());
        btnUpdate.addActionListener(e -> updateStudent());
        btnDelete.addActionListener(e -> deleteStudent());
        btnClear.addActionListener(e -> clearFields());

        studentTable.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {

                int row = studentTable.getSelectedRow();

                if (row != -1) {

                    selectedStudentId = Integer.parseInt(model.getValueAt(row, 0).toString());

                    txtStudentNumber.setText(
                            model.getValueAt(row, 1).toString());

                    txtName.setText(
                            model.getValueAt(row, 2).toString());

                    txtEmail.setText(
                            model.getValueAt(row, 3).toString());

                    int courseId = Integer.parseInt(model.getValueAt(row, 4).toString());

                    for (String courseName : courseMap.keySet()) {

                        if (courseMap.get(courseName) == courseId) {

                            cmbCourse.setSelectedItem(courseName);
                            break;

                        }

                    }

                }

            }

        });

        loadCourses();
        loadStudents();
        applyPermissions();

        setVisible(true);

    }

    private void addStudent() {
        if (txtStudentNumber.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Student Number is required.");

            txtStudentNumber.requestFocus();

            return;
        }

        if (txtName.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Student Name is required.");

            txtName.requestFocus();

            return;
        }

        if (txtEmail.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Email is required.");

            txtEmail.requestFocus();

            return;
        }

        if (!txtEmail.getText().contains("@")) {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid Email Address.");

            txtEmail.requestFocus();

            return;
        }

        if (cmbCourse.getSelectedIndex() == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a course.");

            return;
        }

        Student student = new Student();
        // ================================
        // Validation
        // ================================

        if (txtStudentNumber.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Student Number is required.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE);

            txtStudentNumber.requestFocus();

            return;
        }

        if (txtName.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Student Name is required.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE);

            txtName.requestFocus();

            return;
        }

        String email = txtEmail.getText().trim();

        if (email.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Email is required.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE);

            txtEmail.requestFocus();

            return;
        }

        if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid email address.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE);

            txtEmail.requestFocus();

            return;
        }

        if (cmbCourse.getSelectedItem() == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a course.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE);

            cmbCourse.requestFocus();

            return;
        }

        student.setStudentNumber(txtStudentNumber.getText());
        student.setName(txtName.getText());
        student.setEmail(txtEmail.getText());
        String selectedCourse = (String) cmbCourse.getSelectedItem();

        student.setCourseId(
                courseMap.get(selectedCourse));

        StudentService service = new StudentService();
        if (service.studentNumberExists(
                txtStudentNumber.getText().trim())) {

            JOptionPane.showMessageDialog(

                    this,

                    "Student Number already exists.",

                    "Duplicate Record",

                    JOptionPane.WARNING_MESSAGE);

            txtStudentNumber.requestFocus();

            return;

        }

        boolean success = service.addStudent(student);

        if (success) {

            JOptionPane.showMessageDialog(this, "Student Added Successfully");
            loadStudents();
            clearFields();

        } else {

            JOptionPane.showMessageDialog(this, "Failed to Add Student");

        }

    }

    private void updateStudent() {

        if (selectedStudentId == -1) {

            JOptionPane.showMessageDialog(this,
                    "Please select a student first.");

            return;
        }

        Student student = new Student();
        // ================================
        // Validation
        // ================================

        if (txtStudentNumber.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Student Number is required.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE);

            txtStudentNumber.requestFocus();

            return;
        }
        if (txtName.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Student Name is required.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE);

            txtName.requestFocus();

            return;
        }
        String email = txtEmail.getText().trim();

        if (email.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Email is required.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE);

            txtEmail.requestFocus();

            return;
        }

        if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid email address.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE);

            txtEmail.requestFocus();

            return;
        }
        if (cmbCourse.getSelectedItem() == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a course.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE);

            cmbCourse.requestFocus();

            return;
        }
        student.setStudentId(selectedStudentId);
        student.setStudentNumber(txtStudentNumber.getText());
        student.setName(txtName.getText());
        student.setEmail(txtEmail.getText());

        String courseName = (String) cmbCourse.getSelectedItem();
        student.setCourseId(courseMap.get(courseName));

        StudentService service = new StudentService();

        if (service.updateStudent(student)) {

            JOptionPane.showMessageDialog(this,
                    "Student Updated Successfully");

            loadStudents();
            clearFields();

        } else {

            JOptionPane.showMessageDialog(this,
                    "Update Failed");

        }

    }

    private void clearFields() {

        txtStudentNumber.setText("");
        txtName.setText("");
        txtEmail.setText("");
        cmbCourse.setSelectedIndex(-1);

        selectedStudentId = -1;

        studentTable.clearSelection();
    }

    private void loadStudents() {

        model.setRowCount(0);

        String sql = "SELECT student_id, student_number, name, email, course_id FROM students";

        try (
                Connection conn = DatabaseManager.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {

                model.addRow(new Object[] {
                        rs.getInt("student_id"),
                        rs.getString("student_number"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getInt("course_id")
                });

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

    private void deleteStudent() {

        if (selectedStudentId == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a student first.");

            return;
        }

        int option = JOptionPane.showConfirmDialog(

                this,
                "Are you sure you want to delete this student?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION

        );

        if (option == JOptionPane.YES_OPTION) {

            StudentService service = new StudentService();

            if (service.deleteStudent(selectedStudentId)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Student deleted successfully.");

                loadStudents();
                clearFields();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Delete failed.");

            }

        }

    }

    private void loadCourses() {

        cmbCourse.removeAllItems();
        courseMap.clear();

        String sql = "SELECT course_id, course_name FROM courses";

        try (
                Connection conn = DatabaseManager.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {

                int id = rs.getInt("course_id");
                String name = rs.getString("course_name");

                courseMap.put(name, id);

                cmbCourse.addItem(name);

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

    private void styleButton(JButton button) {

        button.setFont(new Font("Segoe UI", Font.BOLD, 13));

        button.setBackground(new Color(52, 152, 219));

        button.setForeground(Color.WHITE);

        button.setFocusPainted(false);

        button.setPreferredSize(new Dimension(100, 35));

    }

    private void applyPermissions() {

        String role = com.ssams.Session
                .getCurrentUser()
                .getRole();

        if (role.equalsIgnoreCase("Student")) {

            btnAdd.setEnabled(false);
            btnUpdate.setEnabled(false);
            btnDelete.setEnabled(false);

            txtStudentNumber.setEditable(false);
            txtName.setEditable(false);
            txtEmail.setEditable(false);
            cmbCourse.setEnabled(false);

        }

        if (role.equalsIgnoreCase("Lecturer")) {

            btnDelete.setEnabled(false);

        }

    }

}
