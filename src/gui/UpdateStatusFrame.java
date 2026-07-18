package gui;

import dao.ApplicationDAO;

import javax.swing.*;

public class UpdateStatusFrame extends JFrame {

    private JTextField applicationIdField;
    private JComboBox<String> statusBox;

    public UpdateStatusFrame() {

        setTitle("Update Application Status");
        setSize(400,300);
        setLayout(null);
        setLocationRelativeTo(null);

        JLabel idLabel = new JLabel("Application ID");
        idLabel.setBounds(30,50,120,25);

        applicationIdField = new JTextField();
        applicationIdField.setBounds(170,50,150,25);

        JLabel statusLabel = new JLabel("Status");
        statusLabel.setBounds(30,100,120,25);

        String[] status = {
                "Applied",
                "Shortlisted",
                "Rejected",
                "Selected"
        };

        statusBox = new JComboBox<>(status);
        statusBox.setBounds(170,100,150,25);

        JButton updateButton = new JButton("Update");
        updateButton.setBounds(70,180,100,30);

        JButton backButton = new JButton("Back");
        backButton.setBounds(210,180,100,30);

        add(idLabel);
        add(applicationIdField);
        add(statusLabel);
        add(statusBox);
        add(updateButton);
        add(backButton);

        updateButton.addActionListener(e -> {

            try {

                int applicationId =
                        Integer.parseInt(applicationIdField.getText());

                String selectedStatus =
                        statusBox.getSelectedItem().toString();

                ApplicationDAO dao = new ApplicationDAO();

                dao.updateApplicationStatus(
                        applicationId,
                        selectedStatus);

                JOptionPane.showMessageDialog(this,
                        "Status Updated Successfully!");

                applicationIdField.setText("");

            }
            catch(Exception ex)
            {
                JOptionPane.showMessageDialog(this,
                        "Enter valid Application ID.");
            }

        });

        backButton.addActionListener(e -> dispose());

        setVisible(true);
    }
}