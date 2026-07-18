package dao;

import java.util.ArrayList;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import db.DBConnection;
import model.Job;

public class JobDAO {

    public void viewJobs() {

        try {

            Connection con = DBConnection.getConnection();

            String sql =
            "SELECT job_id, job_role, min_cgpa, vacancies FROM Job";

            PreparedStatement ps =
            con.prepareStatement(sql);

            ResultSet rs =
            ps.executeQuery();

            System.out.println("\n==============================================================");
            System.out.printf("%-5s %-25s %-15s %-10s\n",
                    "ID",
                    "Job Role",
                    "Min CGPA",
                    "Vacancies");

            System.out.println("==============================================================");

            while(rs.next()) {

                System.out.printf("%-5d %-25s %-15.2f %-10d\n",

                        rs.getInt("job_id"),
                        rs.getString("job_role"),
                        rs.getDouble("min_cgpa"),
                        rs.getInt("vacancies"));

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
    public void addJob(Job job)
{
    try
    {
        Connection con = DBConnection.getConnection();

        // Check whether company exists
        String checkQuery = "SELECT * FROM Company WHERE company_id = ?";

        PreparedStatement psCheck = con.prepareStatement(checkQuery);

        psCheck.setInt(1, job.getCompanyId());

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

        String sql = "INSERT INTO Job(company_id, job_role, min_cgpa, vacancies, last_date) VALUES(?,?,?,?,?)";

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, job.getCompanyId());
        ps.setString(2, job.getJobRole());
        ps.setDouble(3, job.getMinCgpa());
        ps.setInt(4, job.getVacancies());
        ps.setString(5, job.getLastDate());

        int rows = ps.executeUpdate();

        if(rows > 0)
        {
            System.out.println("\nJob Added Successfully!");
        }
        else
        {
            System.out.println("\nFailed to Add Job!");
        }

        ps.close();
        con.close();
    }
    catch(Exception e)
    {
        e.printStackTrace();
    }
}
public ArrayList<Job> getAllJobs() {

    ArrayList<Job> jobs = new ArrayList<>();

    try {

        Connection con = DBConnection.getConnection();

        String sql = "SELECT * FROM Job";

        PreparedStatement ps = con.prepareStatement(sql);

        ResultSet rs = ps.executeQuery();

        while (rs.next()) {

            Job job = new Job(
                    rs.getInt("job_id"),
                    rs.getInt("company_id"),
                    rs.getString("job_role"),
                    rs.getDouble("min_cgpa"),
                    rs.getInt("vacancies"),
                    rs.getString("last_date"));

            jobs.add(job);
        }

        rs.close();
        ps.close();
        con.close();

    } catch (Exception e) {
        e.printStackTrace();
    }

    return jobs;
}

}