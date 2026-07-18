package gui;

import javax.swing.*;
import java.awt.*;

public class StudentDashboardFrame extends JFrame {

    private int studentId;

    public StudentDashboardFrame(int studentId) {

        this.studentId = studentId;

        setTitle("Student Dashboard");
        setSize(650, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        getContentPane().setBackground(Theme.BACKGROUND);
        setLayout(null);

        JLabel title = new JLabel("Student Dashboard");
        title.setBounds(0, 25, 650, 35);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(Theme.PRIMARY_DARK);
        add(title);

        JLabel welcome = new JLabel("Welcome!");
        welcome.setBounds(0, 65, 650, 25);
        welcome.setHorizontalAlignment(SwingConstants.CENTER);
        welcome.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        add(welcome);

        JButton companyBtn = new JButton("View Companies");
        JButton jobBtn = new JButton("View Jobs");
        JButton applyBtn = new JButton("Apply Job");
        JButton applicationBtn = new JButton("My Applications");
        JButton logoutBtn = new JButton("Logout");

        companyBtn.setBounds(80, 130, 210, 50);
        jobBtn.setBounds(350, 130, 210, 50);

        applyBtn.setBounds(80, 220, 210, 50);
        applicationBtn.setBounds(350, 220, 210, 50);

        logoutBtn.setBounds(210, 330, 210, 50);

        Theme.styleButton(companyBtn);
        Theme.styleButton(jobBtn);
        Theme.styleButton(applyBtn);
        Theme.styleButton(applicationBtn);
        Theme.styleButton(logoutBtn);

        add(companyBtn);
        add(jobBtn);
        add(applyBtn);
        add(applicationBtn);
        add(logoutBtn);

        companyBtn.addActionListener(e ->
                new CompanyFrame());

        jobBtn.addActionListener(e ->
                new JobFrame());

        applyBtn.addActionListener(e ->
                new ApplyJobFrame(studentId));

        applicationBtn.addActionListener(e ->
                new MyApplicationsFrame(studentId));

        logoutBtn.addActionListener(e -> {
            dispose();
            new LoginFrame();
        });

        setVisible(true);
    }
}