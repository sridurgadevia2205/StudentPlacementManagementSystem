package gui;

import dao.JobDAO;
import model.Job;

import javax.swing.*;

public class AddJobFrame extends JFrame {

    private JTextField companyIdField;
    private JTextField roleField;
    private JTextField cgpaField;
    private JTextField vacanciesField;
    private JTextField lastDateField;

    public AddJobFrame() {

        setTitle("Add Job");
        setSize(450,420);
        setLayout(null);
        setLocationRelativeTo(null);

        JLabel title = new JLabel("ADD JOB");
        title.setBounds(180,20,100,30);

        JLabel companyIdLabel = new JLabel("Company ID");
        companyIdLabel.setBounds(30,70,120,25);

        companyIdField = new JTextField();
        companyIdField.setBounds(170,70,200,25);

        JLabel roleLabel = new JLabel("Job Role");
        roleLabel.setBounds(30,110,120,25);

        roleField = new JTextField();
        roleField.setBounds(170,110,200,25);

        JLabel cgpaLabel = new JLabel("Minimum CGPA");
        cgpaLabel.setBounds(30,150,120,25);

        cgpaField = new JTextField();
        cgpaField.setBounds(170,150,200,25);

        JLabel vacanciesLabel = new JLabel("Vacancies");
        vacanciesLabel.setBounds(30,190,120,25);

        vacanciesField = new JTextField();
        vacanciesField.setBounds(170,190,200,25);

        JLabel dateLabel = new JLabel("Last Date");
        dateLabel.setBounds(30,230,120,25);

        lastDateField = new JTextField();
        lastDateField.setBounds(170,230,200,25);

        JLabel formatLabel = new JLabel("(YYYY-MM-DD)");
        formatLabel.setBounds(170,255,150,20);

        JButton addButton = new JButton("Add");
        addButton.setBounds(80,310,100,30);

        JButton backButton = new JButton("Back");
        backButton.setBounds(230,310,100,30);

        add(title);
        add(companyIdLabel);
        add(companyIdField);
        add(roleLabel);
        add(roleField);
        add(cgpaLabel);
        add(cgpaField);
        add(vacanciesLabel);
        add(vacanciesField);
        add(dateLabel);
        add(lastDateField);
        add(formatLabel);
        add(addButton);
        add(backButton);

        addButton.addActionListener(e -> {

            try {

                int companyId = Integer.parseInt(companyIdField.getText());
                String jobRole = roleField.getText();
                double minCgpa = Double.parseDouble(cgpaField.getText());
                int vacancies = Integer.parseInt(vacanciesField.getText());
                String lastDate = lastDateField.getText();

                Job job = new Job(
                        companyId,
                        jobRole,
                        minCgpa,
                        vacancies,
                        lastDate
                );

                JobDAO dao = new JobDAO();
                dao.addJob(job);

                JOptionPane.showMessageDialog(this,
                        "Job Added Successfully!");

                companyIdField.setText("");
                roleField.setText("");
                cgpaField.setText("");
                vacanciesField.setText("");
                lastDateField.setText("");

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