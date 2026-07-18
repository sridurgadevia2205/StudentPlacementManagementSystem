package dao;

import java.util.ArrayList;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import db.DBConnection;
import model.Company;

public class CompanyDAO {

    public void viewCompanies() {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM Company";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n==============================================================");
            System.out.printf("%-5s %-20s %-15s %-10s\n",
                    "ID", "Company", "Location", "Package");
            System.out.println("==============================================================");

            while(rs.next()) {

                System.out.printf("%-5d %-20s %-15s %-10.2f\n",
                        rs.getInt("company_id"),
                        rs.getString("company_name"),
                        rs.getString("location"),
                        rs.getDouble("package"));

            }

            System.out.println("==============================================================");

            rs.close();
            ps.close();
            con.close();

        }
        catch(Exception e) {
            e.printStackTrace();
        }

    }
    public void addCompany(Company company)
{
    try
    {
        Connection con = DBConnection.getConnection();

        String sql = "INSERT INTO Company(company_name, location, package) VALUES(?, ?, ?)";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, company.getCompanyName());
        ps.setString(2, company.getLocation());
        ps.setDouble(3, company.getPackageOffered());

        int rows = ps.executeUpdate();

        if(rows > 0)
        {
            System.out.println("\nCompany Added Successfully!");
        }
        else
        {
            System.out.println("\nFailed to Add Company!");
        }

        ps.close();
        con.close();
    }
    catch(Exception e)
    {
        e.printStackTrace();
    }
}
public void deleteCompany(int companyId)
{
    try
    {
        Connection con = DBConnection.getConnection();

        // Check whether the company exists
        String checkQuery = "SELECT * FROM Company WHERE company_id = ?";

        PreparedStatement psCheck = con.prepareStatement(checkQuery);

        psCheck.setInt(1, companyId);

        ResultSet rs = psCheck.executeQuery();

        if(!rs.next())
        {
            System.out.println("\nCompany ID not found!");
            rs.close();
            psCheck.close();
            con.close();
            return;
        }

        rs.close();
        psCheck.close();

        // Delete the company
        String deleteQuery = "DELETE FROM Company WHERE company_id = ?";

        PreparedStatement psDelete = con.prepareStatement(deleteQuery);

        psDelete.setInt(1, companyId);

        int rows = psDelete.executeUpdate();

        if(rows > 0)
        {
            System.out.println("\nCompany Deleted Successfully!");
        }
        else
        {
            System.out.println("\nFailed to Delete Company!");
        }

        psDelete.close();
        con.close();
    }
    catch(Exception e)
    {
        e.printStackTrace();
    }
}
public ArrayList<Company> getAllCompanies() {

    ArrayList<Company> companies = new ArrayList<>();

    try {

        Connection con = DBConnection.getConnection();

        String sql = "SELECT * FROM Company";

        PreparedStatement ps = con.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            Company company = new Company(
                    rs.getInt("company_id"),
                    rs.getString("company_name"),
                    rs.getString("location"),
                    rs.getDouble("package"));

            companies.add(company);
        }

        rs.close();
        ps.close();
        con.close();

    } catch (Exception e) {
        e.printStackTrace();
    }

    return companies;
}

}