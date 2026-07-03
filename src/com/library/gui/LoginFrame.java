package com.library.gui;

import com.library.dao.UserDAO;
import com.library.model.User;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private final JTextField usernameField;
    private final JPasswordField passwordField;
    private final UserDAO userDAO;

    public LoginFrame() {

        userDAO = new UserDAO();

        setTitle("Library Management System - Login");
        setSize(450, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titleLabel =
                new JLabel("LIBRARY MANAGEMENT SYSTEM");

        titleLabel.setFont(
                new Font("Arial", Font.BOLD, 20)
        );

        titleLabel.setHorizontalAlignment(
                SwingConstants.CENTER
        );

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;

        mainPanel.add(titleLabel, gbc);

        gbc.gridwidth = 1;

        gbc.gridx = 0;
        gbc.gridy = 1;

        mainPanel.add(
                new JLabel("Username:"),
                gbc
        );

        usernameField = new JTextField(20);

        gbc.gridx = 1;

        mainPanel.add(usernameField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;

        mainPanel.add(
                new JLabel("Password:"),
                gbc
        );

        passwordField = new JPasswordField(20);

        gbc.gridx = 1;

        mainPanel.add(passwordField, gbc);

        JButton loginButton =
                new JButton("Login");

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;

        mainPanel.add(loginButton, gbc);

        loginButton.addActionListener(
                event -> login()
        );

        passwordField.addActionListener(
                event -> login()
        );

        add(mainPanel);
    }

    private void login() {

        String username =
                usernameField
                        .getText()
                        .trim();

        String password =
                new String(
                        passwordField.getPassword()
                );

        if (username.isEmpty()
                || password.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter username and password.",
                    "Validation Error",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        User user =
                userDAO.authenticate(
                        username,
                        password
                );

        if (user != null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Login successful!"
            );

            new MainFrame(user)
                    .setVisible(true);

            dispose();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Invalid username or password.",
                    "Login Failed",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}