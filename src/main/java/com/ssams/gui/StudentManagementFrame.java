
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

        setTitle("Student Management");
        setSize(900,600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel formPanel = new JPanel(new GridLayout(5,2,10,10));

        formPanel.setBorder(BorderFactory.createTitledBorder("Student Information"));

        formPanel.add(new JLabel("Student Number"));
        txtStudentNumber = new JTextField();
        formPanel.add(txtStudentNumber);

        formPanel.add(new JLabel("Name"));
        txtName = new JTextField();
        formPanel.add(txtName);

        formPanel.add(new JLabel("Email"));
        txtEmail = new JTextField();
        formPanel.add(txtEmail);

        formPanel.add(new JLabel("Course"));
        cmbCourse = new JComboBox<>();
        formPanel.add(cmbCourse);

        JPanel buttonPanel = new JPanel();

        btnAdd = new JButton("Add");
        btnUpdate = new JButton("Update");
        btnDelete = new JButton("Delete");
        btnClear = new JButton("Clear");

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

        JScrollPane scrollPane = new JScrollPane(studentTable);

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

                    selectedStudentId =
                            Integer.parseInt(model.getValueAt(row,0).toString());

                    txtStudentNumber.setText(
                            model.getValueAt(row,1).toString());

                    txtName.setText(
                            model.getValueAt(row,2).toString());

                    txtEmail.setText(
                            model.getValueAt(row,3).toString());

                    int courseId =
                            Integer.parseInt(model.getValueAt(row,4).toString());

                    for(String courseName : courseMap.keySet()){

                        if(courseMap.get(courseName)==courseId){

                            cmbCourse.setSelectedItem(courseName);
                            break;

                        }

                    }

                }

            }

        });



        loadCourses();
        loadStudents();

        setVisible(true);


    }
    private void addStudent() {

        Student student = new Student();

        student.setStudentNumber(txtStudentNumber.getText());
        student.setName(txtName.getText());
        student.setEmail(txtEmail.getText());
        String selectedCourse =
            (String)cmbCourse.getSelectedItem();

        student.setCourseId(
                courseMap.get(selectedCourse));

        StudentService service = new StudentService();

        boolean success = service.addStudent(student);

        if(success){

            JOptionPane.showMessageDialog(this,"Student Added Successfully");
            loadStudents();
            clearFields();

        }else{

            JOptionPane.showMessageDialog(this,"Failed to Add Student");

        }

    }

    private void updateStudent() {

        if (selectedStudentId == -1) {

            JOptionPane.showMessageDialog(this,
                    "Please select a student first.");

            return;
        }

        Student student = new Student();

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

        String sql =
                "SELECT student_id, student_number, name, email, course_id FROM students";

        try(
                Connection conn = DatabaseManager.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)
        ){

            while(rs.next()){

                model.addRow(new Object[]{
                        rs.getInt("student_id"),
                        rs.getString("student_number"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getInt("course_id")
                });

            }

        }catch(Exception e){

            e.printStackTrace();

        }

    }

    private void deleteStudent() {

        JOptionPane.showMessageDialog(this,
                "Delete function coming next.");

    }

    private void loadCourses() {

        cmbCourse.removeAllItems();
        courseMap.clear();

        String sql = "SELECT course_id, course_name FROM courses";

        try(
            Connection conn = DatabaseManager.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql)
        ){

            while(rs.next()){

                int id = rs.getInt("course_id");
                String name = rs.getString("course_name");

                courseMap.put(name, id);

                cmbCourse.addItem(name);

            }

        }catch(Exception e){

            e.printStackTrace();

        }

    }
}




