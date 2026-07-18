package gui;

import javax.swing.*;
import java.awt.*;

public class AdminDashboardFrame extends JFrame {

    public AdminDashboardFrame() {

        setTitle("Admin Dashboard");
        setSize(700, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        getContentPane().setBackground(Theme.BACKGROUND);
        setLayout(null);

        JLabel title = new JLabel("Administrator Dashboard");
        title.setBounds(0, 25, 700, 40);
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 28));
        title.setForeground(Theme.PRIMARY_DARK);
        add(title);

        JLabel subtitle = new JLabel("Placement Management System");
        subtitle.setBounds(0, 65, 700, 25);
        subtitle.setHorizontalAlignment(SwingConstants.CENTER);
        subtitle.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        subtitle.setForeground(Color.GRAY);
        add(subtitle);

        JButton addCompanyBtn = new JButton("Add Company");
        JButton viewCompanyBtn = new JButton("View Companies");

        JButton deleteCompanyBtn = new JButton("Delete Company");
        JButton addJobBtn = new JButton("Add Job");

        JButton updateStatusBtn = new JButton("Update Status");
        JButton statisticsBtn = new JButton("Placement Statistics");

        JButton logoutBtn = new JButton("Logout");

        addCompanyBtn.setBounds(70,130,240,50);
        viewCompanyBtn.setBounds(380,130,240,50);

        deleteCompanyBtn.setBounds(70,220,240,50);
        addJobBtn.setBounds(380,220,240,50);

        updateStatusBtn.setBounds(70,310,240,50);
        statisticsBtn.setBounds(380,310,240,50);

        logoutBtn.setBounds(225,410,240,50);

        Theme.styleButton(addCompanyBtn);
        Theme.styleButton(viewCompanyBtn);
        Theme.styleButton(deleteCompanyBtn);
        Theme.styleButton(addJobBtn);
        Theme.styleButton(updateStatusBtn);
        Theme.styleButton(statisticsBtn);
        Theme.styleButton(logoutBtn);

        add(addCompanyBtn);
        add(viewCompanyBtn);
        add(deleteCompanyBtn);
        add(addJobBtn);
        add(updateStatusBtn);
        add(statisticsBtn);
        add(logoutBtn);

        addCompanyBtn.addActionListener(e -> new AddCompanyFrame());

        viewCompanyBtn.addActionListener(e -> new CompanyFrame());

        deleteCompanyBtn.addActionListener(e -> new DeleteCompanyFrame());

        addJobBtn.addActionListener(e -> new AddJobFrame());

        updateStatusBtn.addActionListener(e -> new UpdateStatusFrame());

        statisticsBtn.addActionListener(e -> {
            try {
                dao.ApplicationDAO dao = new dao.ApplicationDAO();
                JOptionPane.showMessageDialog(
                        this,
                        dao.getPlacementStatistics(),
                        "Placement Statistics",
                        JOptionPane.INFORMATION_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        ex.getMessage());
            }
        });

        logoutBtn.addActionListener(e -> {
            dispose();
            new LoginFrame();
        });

        setVisible(true);
    }
}