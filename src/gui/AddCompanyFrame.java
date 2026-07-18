package gui;

import dao.CompanyDAO;
import model.Company;

import javax.swing.*;

public class AddCompanyFrame extends JFrame {

    private JTextField nameField;
    private JTextField locationField;
    private JTextField packageField;

    public AddCompanyFrame() {

        setTitle("Add Company");
        setSize(400,350);
        setLayout(null);
        setLocationRelativeTo(null);

        JLabel title = new JLabel("ADD COMPANY");
        title.setBounds(140,20,150,30);

        JLabel nameLabel = new JLabel("Company Name");
        nameLabel.setBounds(30,70,120,25);

        nameField = new JTextField();
        nameField.setBounds(160,70,180,25);

        JLabel locationLabel = new JLabel("Location");
        locationLabel.setBounds(30,120,120,25);

        locationField = new JTextField();
        locationField.setBounds(160,120,180,25);

        JLabel packageLabel = new JLabel("Package");
        packageLabel.setBounds(30,170,120,25);

        packageField = new JTextField();
        packageField.setBounds(160,170,180,25);

        JButton addButton = new JButton("Add");
        addButton.setBounds(80,240,100,30);

        JButton backButton = new JButton("Back");
        backButton.setBounds(210,240,100,30);

        add(title);
        add(nameLabel);
        add(nameField);
        add(locationLabel);
        add(locationField);
        add(packageLabel);
        add(packageField);
        add(addButton);
        add(backButton);

        addButton.addActionListener(e -> {

            try {

                String companyName = nameField.getText();
                String location = locationField.getText();
                double packageOffered =
                        Double.parseDouble(packageField.getText());

                Company company =
                        new Company(companyName, location, packageOffered);

                CompanyDAO dao = new CompanyDAO();

                dao.addCompany(company);

                JOptionPane.showMessageDialog(this,
                        "Company Added Successfully!");

                nameField.setText("");
                locationField.setText("");
                packageField.setText("");

            }
            catch(Exception ex)
            {
                JOptionPane.showMessageDialog(this,
                        "Please enter valid details.");
            }

        });

        backButton.addActionListener(e -> dispose());

        setVisible(true);
    }
}