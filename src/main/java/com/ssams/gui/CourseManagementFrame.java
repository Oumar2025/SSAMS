package com.ssams.gui;

import com.ssams.service.CourseService;

import javax.swing.*;
import java.awt.*;

public class CourseManagementFrame extends JFrame {

    private JTextField txtCourseName;
    private JButton btnAdd;

    public CourseManagementFrame() {

        setTitle("Course Management");
        setSize(400,180);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(2,2,10,10));

        add(new JLabel("Course Name"));

        txtCourseName = new JTextField();
        add(txtCourseName);

        btnAdd = new JButton("Add Course");
        add(btnAdd);

        btnAdd.addActionListener(e -> addCourse());

        setVisible(true);
    }

    private void addCourse(){

        String name = txtCourseName.getText();

        CourseService service = new CourseService();

        if(service.addCourse(name)){

            JOptionPane.showMessageDialog(this,"Course Added");

            txtCourseName.setText("");

        }else{

            JOptionPane.showMessageDialog(this,"Failed");

        }

    }
}