package com.ssams.gui;

import com.ssams.model.Course;
import com.ssams.service.CourseService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.sql.ResultSet;

import com.ssams.Session;

public class CourseManagementFrame extends JFrame {

    private JTextField txtCourseName;

    private JButton btnAdd;
    private JButton btnUpdate;
    private JButton btnDelete;
    private JButton btnClear;

    private JTable table;
    private DefaultTableModel model;

    private final CourseService service = new CourseService();
    private int selectedCourseId = -1;

    public CourseManagementFrame() {
        if (!Session.getCurrentUser().getRole().equalsIgnoreCase("Admin")) {

            JOptionPane.showMessageDialog(
                    this,
                    "Access Denied!\nOnly Administrators can manage courses.");

            dispose();
            return;
        }

        setTitle("Course Management");
        setSize(700, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // ==========================
        // Top Panel
        // ==========================

        JPanel formPanel = new JPanel(new GridLayout(2, 2, 10, 10));

        formPanel.add(new JLabel("Course Name"));

        txtCourseName = new JTextField();
        formPanel.add(txtCourseName);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));

        btnAdd = new JButton("Add");
        btnUpdate = new JButton("Update");
        btnDelete = new JButton("Delete");
        btnClear = new JButton("Clear");

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnClear);

        JPanel northPanel = new JPanel(new BorderLayout());

        northPanel.add(formPanel, BorderLayout.NORTH);
        northPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(northPanel, BorderLayout.NORTH);

        // ==========================
        // Table
        // ==========================

        model = new DefaultTableModel(
                new String[] { "Course ID", "Course Name" }, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);

        add(new JScrollPane(table), BorderLayout.CENTER);

        // ==========================
        // Events
        // ==========================

        btnAdd.addActionListener(e -> addCourse());

        btnUpdate.addActionListener(e -> updateCourse());

        btnDelete.addActionListener(e -> deleteCourse());

        btnClear.addActionListener(e -> clearForm());

        table.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting() && table.getSelectedRow() != -1) {

                int row = table.getSelectedRow();

                selectedCourseId = Integer.parseInt(model.getValueAt(row, 0).toString());

                txtCourseName.setText(
                        model.getValueAt(row, 1).toString());

            }

        });

        loadCourses();

        setVisible(true);
    }

    // ==========================
    // Add Course
    // ==========================

    private void addCourse() {

        String name = txtCourseName.getText().trim();
        if (service.courseExists(txtCourseName.getText().trim())) {

            JOptionPane.showMessageDialog(

                    this,

                    "Course already exists.",

                    "Duplicate Record",

                    JOptionPane.WARNING_MESSAGE);

            txtCourseName.requestFocus();

            return;

        }

        if (name.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "Please enter course name.");

            return;
        }

        if (service.addCourse(name)) {

            JOptionPane.showMessageDialog(this,
                    "Course added successfully.");

            clearForm();
            loadCourses();

        } else {

            JOptionPane.showMessageDialog(this,
                    "Failed to add course.");

        }

    }

    // ==========================
    // Load Courses
    // ==========================

    private void loadCourses() {

        model.setRowCount(0);

        List<Course> courses = service.getAllCourses();

        for (Course c : courses) {

            model.addRow(new Object[] {

                    c.getCourseId(),
                    c.getCourseName()

            });

        }

    }

    // ==========================
    // Update Course
    // ==========================

    private void updateCourse() {

        if (selectedCourseId == -1) {

            JOptionPane.showMessageDialog(this,
                    "Please select a course.");

            return;
        }

        String name = txtCourseName.getText().trim();

        if (name.isEmpty()) {

            JOptionPane.showMessageDialog(this,
                    "Course name cannot be empty.");

            return;
        }

        Course course = new Course();

        course.setCourseId(selectedCourseId);
        course.setCourseName(name);

        if (service.updateCourse(course)) {

            JOptionPane.showMessageDialog(this,
                    "Course updated successfully.");

            clearForm();
            loadCourses();

        } else {

            JOptionPane.showMessageDialog(this,
                    "Update failed.");

        }

    }

    // ==========================
    // Delete Course
    // ==========================

    private void deleteCourse() {

        if (selectedCourseId == -1) {

            JOptionPane.showMessageDialog(this,
                    "Please select a course.");

            return;
        }

        int option = JOptionPane.showConfirmDialog(

                this,
                "Delete selected course?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION

        );

        if (option == JOptionPane.YES_OPTION) {

            if (service.deleteCourse(selectedCourseId)) {

                JOptionPane.showMessageDialog(this,
                        "Course deleted.");

                clearForm();
                loadCourses();

            } else {

                JOptionPane.showMessageDialog(this,
                        "Delete failed.");

            }

        }

    }

    // ==========================
    // Clear Form
    // ==========================

    private void clearForm() {

        txtCourseName.setText("");

        selectedCourseId = -1;

        table.clearSelection();

    }

}