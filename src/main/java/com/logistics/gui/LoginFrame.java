
package com.logistics.gui;

import com.logistics.service.ParcelManager;
import com.logistics.model.Admin;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private ParcelManager manager;

    public LoginFrame(ParcelManager manager) {

        this.manager = manager;

        setTitle("Admin Login");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(true);

        JLabel heading = new JLabel(
                "ADMIN LOGIN", SwingConstants.CENTER
        );

        usernameField = new JTextField(15);
        passwordField = new JPasswordField(15);

        JButton loginButton = new JButton("Login");

        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));

        panel.setBorder(
                BorderFactory.createEmptyBorder(20, 30, 20, 30)
        );

        panel.add(new JLabel("Username:"));
        panel.add(usernameField);

        panel.add(new JLabel("Password:"));
        panel.add(passwordField);

        panel.add(new JLabel(""));
        panel.add(loginButton);

        add(heading, BorderLayout.NORTH);
        add(panel, BorderLayout.CENTER);

        Admin admin = new Admin("admin", "1234");

        loginButton.addActionListener(e -> {

            String username = usernameField.getText();
            String password = new String(
                    passwordField.getPassword()
            );

            if (admin.login(username, password)) {

                JOptionPane.showMessageDialog(
                        this, "Login Successful!"
                );

                dispose();
                new DashboardFrame(manager);

            } else {

                JOptionPane.showMessageDialog(
                        this, "Invalid Username or Password!"
                );
            }
        });

        setVisible(true);
    }
}
