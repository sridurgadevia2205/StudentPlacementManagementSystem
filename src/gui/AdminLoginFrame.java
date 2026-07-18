package gui;

import dao.AdminLogin;
import javax.swing.*;
import java.awt.*;

public class AdminLoginFrame extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;

    public AdminLoginFrame() {

        setTitle("Admin Login");
        setSize(550, 450);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        getContentPane().setBackground(Theme.BACKGROUND);
        setLayout(null);

        // Title
        JLabel title = new JLabel("Administrator Login");
        title.setBounds(40, 30, 470, 35);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(Theme.PRIMARY_DARK);

        // Subtitle
        JLabel subtitle = new JLabel("Placement Management System");
        subtitle.setBounds(40, 70, 470, 25);
        subtitle.setHorizontalAlignment(SwingConstants.CENTER);
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        subtitle.setForeground(Color.GRAY);

        // Username
        JLabel userLabel = new JLabel("Username");
        userLabel.setBounds(80, 140, 120, 25);

        usernameField = new JTextField();
        usernameField.setBounds(200, 140, 240, 35);

        // Password
        JLabel passLabel = new JLabel("Password");
        passLabel.setBounds(80, 200, 120, 25);

        passwordField = new JPasswordField();
        passwordField.setBounds(200, 200, 240, 35);

        // Button
        JButton loginButton = new JButton("Admin Login");
        loginButton.setBounds(180, 290, 180, 40);

        // Apply Theme
        Theme.styleLabel(userLabel);
        Theme.styleLabel(passLabel);

        Theme.styleTextField(usernameField);
        Theme.styleTextField(passwordField);

        Theme.styleButton(loginButton);

        // Add Components
        add(title);
        add(subtitle);

        add(userLabel);
        add(usernameField);

        add(passLabel);
        add(passwordField);

        add(loginButton);

        // Login Action
        loginButton.addActionListener(e -> {

            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword());

            AdminLogin admin = new AdminLogin();

            int adminId = admin.adminLogin(username, password);

            if (adminId != -1) {

                JOptionPane.showMessageDialog(
                        this,
                        "Admin Login Successful!");

                dispose();

                new AdminDashboardFrame();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Invalid Username or Password");

            }

        });

        setVisible(true);
    }
}