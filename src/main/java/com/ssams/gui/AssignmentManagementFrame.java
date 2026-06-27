package com.ssams.gui;

import com.ssams.service.AssignmentService;

import javax.swing.*;
import java.awt.*;

public class AssignmentManagementFrame extends JFrame {

    private JTextField txtTitle;
    private JTextField txtDeadline;
    private JTextField txtStatus;
    private JTextField txtCourseId;

    private JButton btnAdd;

    public AssignmentManagementFrame() {

        setTitle("Assignment Management");

        setSize(450,300);

        setLocationRelativeTo(null);

        setLayout(new GridLayout(5,2,10,10));

        add(new JLabel("Assignment Title"));

        txtTitle = new JTextField();
        add(txtTitle);

        add(new JLabel("Deadline (YYYY-MM-DD)"));

        txtDeadline = new JTextField();
        add(txtDeadline);

        add(new JLabel("Status"));

        txtStatus = new JTextField();
        add(txtStatus);

        add(new JLabel("Course ID"));

        txtCourseId = new JTextField();
        add(txtCourseId);

        btnAdd = new JButton("Add Assignment");

        add(btnAdd);

        btnAdd.addActionListener(e -> addAssignment());

        setVisible(true);

    }

    private void addAssignment() {

        AssignmentService service = new AssignmentService();

        boolean success =
                service.addAssignment(
                        txtTitle.getText(),
                        txtDeadline.getText(),
                        txtStatus.getText(),
                        Integer.parseInt(txtCourseId.getText())
                );

        if(success){

            JOptionPane.showMessageDialog(this,
                    "Assignment Added Successfully");

            txtTitle.setText("");
            txtDeadline.setText("");
            txtStatus.setText("");
            txtCourseId.setText("");

        }else{

            JOptionPane.showMessageDialog(this,
                    "Failed to Add Assignment");

        }

    }

}