package gui;

import dao.CompanyDAO;
import model.Company;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.util.ArrayList;

public class CompanyFrame extends JFrame {

    private JTable table;
    private DefaultTableModel model;

    public CompanyFrame() {

        setTitle("Companies");
        setSize(850, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        getContentPane().setBackground(Theme.BACKGROUND);
        setLayout(new BorderLayout(15,15));

        // ---------- Title ----------
        JLabel title = new JLabel("Registered Companies");
        title.setHorizontalAlignment(SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(Theme.PRIMARY_DARK);
        title.setBorder(BorderFactory.createEmptyBorder(15,10,10,10));

        add(title, BorderLayout.NORTH);

        // ---------- Table ----------
        String columns[] = {
                "Company ID",
                "Company Name",
                "Location",
                "Package (LPA)"
        };

        model = new DefaultTableModel(columns,0){
            @Override
            public boolean isCellEditable(int row,int column){
                return false;
            }
        };

        table = new JTable(model);

        table.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        table.setRowHeight(32);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setGridColor(new Color(220,220,220));
        table.setShowGrid(true);

        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD,16));
        header.setBackground(Theme.PRIMARY);
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(header.getWidth(),40));

        DefaultTableCellRenderer center =
                new DefaultTableCellRenderer();
        center.setHorizontalAlignment(SwingConstants.CENTER);

        for(int i=0;i<table.getColumnCount();i++){
            table.getColumnModel().getColumn(i)
                    .setCellRenderer(center);
        }

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(
                BorderFactory.createEmptyBorder(10,20,20,20));

        add(scrollPane, BorderLayout.CENTER);

        // ---------- Load Data ----------
        CompanyDAO dao = new CompanyDAO();

        ArrayList<Company> companies = dao.getAllCompanies();

        for(Company company : companies){

            model.addRow(new Object[]{
                    company.getCompanyId(),
                    company.getCompanyName(),
                    company.getLocation(),
                    company.getPackageOffered()
            });
        }

        setVisible(true);
    }
}