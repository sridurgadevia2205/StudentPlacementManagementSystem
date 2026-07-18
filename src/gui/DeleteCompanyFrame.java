package gui;

import dao.CompanyDAO;

import javax.swing.*;

public class DeleteCompanyFrame extends JFrame {

    private JTextField companyIdField;

    public DeleteCompanyFrame() {

        setTitle("Delete Company");
        setSize(350,220);
        setLayout(null);
        setLocationRelativeTo(null);

        JLabel label = new JLabel("Company ID");
        label.setBounds(30,40,100,25);

        companyIdField = new JTextField();
        companyIdField.setBounds(130,40,150,25);

        JButton deleteButton = new JButton("Delete");
        deleteButton.setBounds(50,110,100,30);

        JButton backButton = new JButton("Back");
        backButton.setBounds(170,110,100,30);

        add(label);
        add(companyIdField);
        add(deleteButton);
        add(backButton);

        deleteButton.addActionListener(e -> {

            try {

                int companyId =
                        Integer.parseInt(companyIdField.getText());

                CompanyDAO dao = new CompanyDAO();

                dao.deleteCompany(companyId);

                JOptionPane.showMessageDialog(this,
                        "Company Deleted Successfully!");

                companyIdField.setText("");

            }
            catch(Exception ex)
            {
                JOptionPane.showMessageDialog(this,
                        "Enter a valid Company ID.");
            }

        });

        backButton.addActionListener(e -> dispose());

        setVisible(true);
    }
}