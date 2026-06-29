package com.ssams.gui;

import com.ssams.model.User;
import com.ssams.service.UserService;

import com.ssams.Session;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private JTextField emailField;
    private JPasswordField passwordField;
    private JButton loginButton;

    public LoginFrame() {

        setTitle("SSAMS Login");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(4, 2, 10, 10));

        JLabel emailLabel = new JLabel("Email:");
        JLabel passwordLabel = new JLabel("Password:");

        emailField = new JTextField();
        passwordField = new JPasswordField();

        loginButton = new JButton("Login");

        add(emailLabel);
        add(emailField);

        add(passwordLabel);
        add(passwordField);

        add(new JLabel());
        add(loginButton);

        loginButton.addActionListener(e -> login());

    }

    private void login() {

        String email = emailField.getText();
        String password = String.valueOf(passwordField.getPassword());

        UserService service = new UserService();

        User user = service.login(email, password);

        if (user != null) {

            Session.setCurrentUser(user);

            JOptionPane.showMessageDialog(
                    this,
                    "Welcome " + user.getName()
                            + "\nRole : " + user.getRole()
                            + "\nLogin Time : "
                            + java.time.LocalDate.now());

            new DashboardFrame().setVisible(true);

            dispose();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid Email or Password.");

        }

    }

}