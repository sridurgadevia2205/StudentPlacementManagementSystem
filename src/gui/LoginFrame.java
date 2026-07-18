package gui;

import javax.swing.*;
import java.awt.*;
import dao.Login;

public class LoginFrame extends JFrame {

    private JTextField emailField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JButton registerButton;
    private JButton adminButton;

    public LoginFrame() {

        setTitle("Student Placement Management System");
        setSize(550, 500);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        getContentPane().setBackground(Theme.BACKGROUND);
        setLayout(null);

        // Title
        JLabel title = new JLabel("Student Placement Management System");
        title.setBounds(40, 30, 480, 35);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 24));
        title.setForeground(Theme.PRIMARY_DARK);

        // Subtitle
        JLabel subtitle = new JLabel("Student Login");
        subtitle.setBounds(40, 70, 480, 25);
        subtitle.setHorizontalAlignment(SwingConstants.CENTER);
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        subtitle.setForeground(Color.GRAY);

        // Email
        JLabel emailLabel = new JLabel("Email");
        emailLabel.setBounds(80, 140, 120, 25);

        emailField = new JTextField();
        emailField.setBounds(200, 140, 240, 35);

        // Password
        JLabel passwordLabel = new JLabel("Password");
        passwordLabel.setBounds(80, 200, 120, 25);

        passwordField = new JPasswordField();
        passwordField.setBounds(200, 200, 240, 35);

        // Apply Theme
        Theme.styleLabel(emailLabel);
        Theme.styleLabel(passwordLabel);

        Theme.styleTextField(emailField);
        Theme.styleTextField(passwordField);

        // Buttons
        loginButton = new JButton("Student Login");
        loginButton.setBounds(175, 280, 180, 40);

        registerButton = new JButton("Register");
        registerButton.setBounds(80, 350, 150, 40);

        adminButton = new JButton("Admin Login");
        adminButton.setBounds(300, 350, 150, 40);

        Theme.styleButton(loginButton);
        Theme.styleButton(registerButton);
        Theme.styleButton(adminButton);

        // Add Components
        add(title);
        add(subtitle);

        add(emailLabel);
        add(emailField);

        add(passwordLabel);
        add(passwordField);

        add(loginButton);
        add(registerButton);
        add(adminButton);

        // Student Login
        loginButton.addActionListener(e -> {

            String email = emailField.getText().trim();
            String password = new String(passwordField.getPassword());

            Login login = new Login();

            int studentId = login.studentLogin(email, password);

            if (studentId != -1) {

                JOptionPane.showMessageDialog(this,
                        "Login Successful!");

                dispose();

                new StudentDashboardFrame(studentId);

            } else {

                JOptionPane.showMessageDialog(this,
                        "Invalid Email or Password");

            }

        });

        // Admin Login
        adminButton.addActionListener(e -> {

            dispose();

            new AdminLoginFrame();

        });

        // Register
        registerButton.addActionListener(e -> {

    JOptionPane.showMessageDialog(this,
            "Register Screen Coming Soon!");

});

        setVisible(true);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(LoginFrame::new);

    }
}