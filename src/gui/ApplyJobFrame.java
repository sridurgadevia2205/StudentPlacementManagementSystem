package gui;

import dao.ApplicationDAO;

import javax.swing.*;

public class ApplyJobFrame extends JFrame {

    private int studentId;

    public ApplyJobFrame(int studentId) {

        this.studentId = studentId;

        setTitle("Apply Job");
        setSize(400,250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);

        JLabel label = new JLabel("Enter Job ID");

        label.setBounds(50,50,100,25);

        JTextField jobIdField = new JTextField();

        jobIdField.setBounds(150,50,150,25);

        JButton applyButton = new JButton("Apply");

        applyButton.setBounds(80,120,100,30);

        JButton backButton = new JButton("Back");

        backButton.setBounds(200,120,100,30);

        add(label);
        add(jobIdField);
        add(applyButton);
        add(backButton);

        applyButton.addActionListener(e -> {

            try {

                int jobId = Integer.parseInt(jobIdField.getText());

                ApplicationDAO dao = new ApplicationDAO();

                String result = dao.applyJobGUI(studentId, jobId);

                JOptionPane.showMessageDialog(this, result);

            } catch(NumberFormatException ex) {

                JOptionPane.showMessageDialog(this, "Enter a valid Job ID");

            }

        });

        backButton.addActionListener(e -> dispose());

        setVisible(true);
    }
}