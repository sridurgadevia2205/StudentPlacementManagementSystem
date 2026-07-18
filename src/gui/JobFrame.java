package gui;

import dao.JobDAO;
import model.Job;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.util.ArrayList;

public class JobFrame extends JFrame {

    private JTable table;
    private DefaultTableModel model;

    public JobFrame() {

        setTitle("Available Jobs");
        setSize(950, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        getContentPane().setBackground(Theme.BACKGROUND);
        setLayout(new BorderLayout(15, 15));

        // ---------- Title ----------
        JLabel title = new JLabel("Available Job Openings");
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(Theme.PRIMARY_DARK);
        title.setBorder(BorderFactory.createEmptyBorder(15, 10, 10, 10));

        add(title, BorderLayout.NORTH);

        // ---------- Table ----------
        String[] columns = {
                "Job ID",
                "Company ID",
                "Job Role",
                "Min CGPA",
                "Vacancies",
                "Last Date"
        };

        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);

        table.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        table.setRowHeight(32);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setGridColor(new Color(220, 220, 220));
        table.setShowGrid(true);

        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 16));
        header.setBackground(Theme.PRIMARY);
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(header.getWidth(), 40));

        DefaultTableCellRenderer center = new DefaultTableCellRenderer();
        center.setHorizontalAlignment(SwingConstants.CENTER);

        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(center);
        }

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));

        add(scrollPane, BorderLayout.CENTER);

        // ---------- Load Data ----------
        JobDAO dao = new JobDAO();
        ArrayList<Job> jobs = dao.getAllJobs();

        for (Job job : jobs) {

            model.addRow(new Object[]{
                    job.getJobId(),
                    job.getCompanyId(),
                    job.getJobRole(),
                    job.getMinCgpa(),
                    job.getVacancies(),
                    job.getLastDate()
            });
        }

        // ---------- Footer ----------
        JLabel footer = new JLabel("Total Jobs : " + jobs.size());
        footer.setFont(new Font("Segoe UI", Font.BOLD, 14));
        footer.setBorder(BorderFactory.createEmptyBorder(5, 20, 10, 20));

        add(footer, BorderLayout.SOUTH);

        setVisible(true);
    }
}