package dao;

import java.util.ArrayList;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import db.DBConnection;
import java.sql.*;

public class ApplicationDAO
{
    public void applyJob(int studentId, int jobId)
    {
        Connection con = DBConnection.getConnection();

        try
        {
            // Step 0 : Check Duplicate Application
            String checkQuery = "SELECT * FROM Application WHERE student_id = ? AND job_id = ?";

            PreparedStatement psCheck = con.prepareStatement(checkQuery);

            psCheck.setInt(1, studentId);
            psCheck.setInt(2, jobId);

            ResultSet rsCheck = psCheck.executeQuery();

            if (rsCheck.next())
            {
                System.out.println("You have already applied for this job.");
                return;
            }

            // Step 1 : Get Student CGPA
            String studentQuery = "SELECT cgpa FROM Student WHERE student_id = ?";

            PreparedStatement psStudent = con.prepareStatement(studentQuery);

            psStudent.setInt(1, studentId);

            ResultSet rsStudent = psStudent.executeQuery();

            if (!rsStudent.next())
            {
                System.out.println("Student not found!");
                return;
            }

            double studentCgpa = rsStudent.getDouble("cgpa");

            // Step 2 : Get Job Minimum CGPA
            String jobQuery = "SELECT min_cgpa FROM Job WHERE job_id = ?";

            PreparedStatement psJob = con.prepareStatement(jobQuery);

            psJob.setInt(1, jobId);

            ResultSet rsJob = psJob.executeQuery();

            if (!rsJob.next())
            {
                System.out.println("Job not found!");
                return;
            }

            double minCgpa = rsJob.getDouble("min_cgpa");

            // Step 3 : Eligibility Check
            if (studentCgpa < minCgpa)
            {
                System.out.println("You are not eligible for this job.");
                return;
            }

            // Step 4 : Insert Application
            String insertQuery = "INSERT INTO Application(student_id, job_id, application_date, status) VALUES (?, ?, CURDATE(), ?)";

            PreparedStatement psInsert = con.prepareStatement(insertQuery);

            psInsert.setInt(1, studentId);
            psInsert.setInt(2, jobId);
            psInsert.setString(3, "Applied");

            int rows = psInsert.executeUpdate();

            if (rows > 0)
            {
                System.out.println("Application submitted successfully!");
            }
            else
            {
                System.out.println("Application failed.");
            }

        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }

    public void viewMyApplications(int studentId)
    {
        Connection con = DBConnection.getConnection();

        try
        {
            String query =
                    "SELECT j.job_role, c.company_name, a.status " +
                    "FROM Application a " +
                    "JOIN Job j ON a.job_id = j.job_id " +
                    "JOIN Company c ON j.company_id = c.company_id " +
                    "WHERE a.student_id = ?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, studentId);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n========== MY APPLICATIONS ==========");

            System.out.printf("%-25s %-20s %-15s%n",
                    "Job Role",
                    "Company",
                    "Status");

            System.out.println("---------------------------------------------------------------");

            boolean found = false;

            while (rs.next())
            {
                found = true;

                System.out.printf("%-25s %-20s %-15s%n",
                        rs.getString("job_role"),
                        rs.getString("company_name"),
                        rs.getString("status"));
            }

            if (!found)
            {
                System.out.println("No applications found.");
            }
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }
    public void updateApplicationStatus(int applicationId, String status) {

    String query = "UPDATE Application SET status = ? WHERE application_id = ?";

    try (
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(query);
    ) {

        ps.setString(1, status);
        ps.setInt(2, applicationId);

        int rows = ps.executeUpdate();

        if (rows > 0) {
            System.out.println("Application status updated successfully.");
        } else {
            System.out.println("Application ID not found.");
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}
    public void placementStatistics() {

    String totalStudentsQuery = "SELECT COUNT(*) FROM Student";
    String totalCompaniesQuery = "SELECT COUNT(*) FROM Company";
    String totalJobsQuery = "SELECT COUNT(*) FROM Job";
    String totalApplicationsQuery = "SELECT COUNT(*) FROM Application";
    String shortlistedQuery = "SELECT COUNT(*) FROM Application WHERE status='Shortlisted'";

    try (Connection con = DBConnection.getConnection()) {

        Statement stmt = con.createStatement();

        ResultSet rs;

        System.out.println("\n========== PLACEMENT STATISTICS ==========");

        rs = stmt.executeQuery(totalStudentsQuery);
        if (rs.next())
            System.out.println("Total Students       : " + rs.getInt(1));

        rs = stmt.executeQuery(totalCompaniesQuery);
        if (rs.next())
            System.out.println("Total Companies      : " + rs.getInt(1));

        rs = stmt.executeQuery(totalJobsQuery);
        if (rs.next())
            System.out.println("Total Jobs           : " + rs.getInt(1));

        rs = stmt.executeQuery(totalApplicationsQuery);
        if (rs.next())
            System.out.println("Total Applications   : " + rs.getInt(1));

        rs = stmt.executeQuery(shortlistedQuery);
        if (rs.next())
            System.out.println("Shortlisted Students : " + rs.getInt(1));

        System.out.println("==========================================");

    } catch (Exception e) {
        e.printStackTrace();
    }
}
public String applyJobGUI(int studentId, int jobId)
{
    Connection con = DBConnection.getConnection();

    try
    {
        String checkQuery = "SELECT * FROM Application WHERE student_id = ? AND job_id = ?";

        PreparedStatement psCheck = con.prepareStatement(checkQuery);

        psCheck.setInt(1, studentId);
        psCheck.setInt(2, jobId);

        ResultSet rsCheck = psCheck.executeQuery();

        if(rsCheck.next())
            return "You have already applied for this job.";

        String studentQuery = "SELECT cgpa FROM Student WHERE student_id = ?";

        PreparedStatement psStudent = con.prepareStatement(studentQuery);

        psStudent.setInt(1, studentId);

        ResultSet rsStudent = psStudent.executeQuery();

        if(!rsStudent.next())
            return "Student not found.";

        double studentCgpa = rsStudent.getDouble("cgpa");

        String jobQuery = "SELECT min_cgpa FROM Job WHERE job_id = ?";

        PreparedStatement psJob = con.prepareStatement(jobQuery);

        psJob.setInt(1, jobId);

        ResultSet rsJob = psJob.executeQuery();

        if(!rsJob.next())
            return "Job not found.";

        double minCgpa = rsJob.getDouble("min_cgpa");

        if(studentCgpa < minCgpa)
            return "You are not eligible for this job.";

        String insertQuery =
                "INSERT INTO Application(student_id, job_id, application_date, status) VALUES(?,?,CURDATE(),?)";

        PreparedStatement psInsert = con.prepareStatement(insertQuery);

        psInsert.setInt(1, studentId);
        psInsert.setInt(2, jobId);
        psInsert.setString(3, "Applied");

        int rows = psInsert.executeUpdate();

        if(rows > 0)
            return "Application submitted successfully.";

        return "Application failed.";

    }
    catch(Exception e)
    {
        e.printStackTrace();
        return "Database Error";
    }
}
public ArrayList<String[]> getMyApplications(int studentId)
{
    ArrayList<String[]> applications = new ArrayList<>();

    try
    {
        Connection con = DBConnection.getConnection();

        String query =
            "SELECT j.job_role, c.company_name, a.status " +
            "FROM Application a " +
            "JOIN Job j ON a.job_id = j.job_id " +
            "JOIN Company c ON j.company_id = c.company_id " +
            "WHERE a.student_id = ?";

        PreparedStatement ps = con.prepareStatement(query);

        ps.setInt(1, studentId);

        ResultSet rs = ps.executeQuery();

        while(rs.next())
        {
            String[] row = {
                rs.getString("job_role"),
                rs.getString("company_name"),
                rs.getString("status")
            };

            applications.add(row);
        }

        rs.close();
        ps.close();
        con.close();
    }
    catch(Exception e)
    {
        e.printStackTrace();
    }

    return applications;
}
public String getPlacementStatistics()
{
    StringBuilder sb = new StringBuilder();

    String totalStudentsQuery = "SELECT COUNT(*) FROM Student";
    String totalCompaniesQuery = "SELECT COUNT(*) FROM Company";
    String totalJobsQuery = "SELECT COUNT(*) FROM Job";
    String totalApplicationsQuery = "SELECT COUNT(*) FROM Application";
    String shortlistedQuery =
            "SELECT COUNT(*) FROM Application WHERE status='Shortlisted'";

    try(Connection con = DBConnection.getConnection())
    {
        Statement stmt = con.createStatement();

        ResultSet rs;

        rs = stmt.executeQuery(totalStudentsQuery);
        if(rs.next())
            sb.append("Total Students : ")
              .append(rs.getInt(1)).append("\n");

        rs = stmt.executeQuery(totalCompaniesQuery);
        if(rs.next())
            sb.append("Total Companies : ")
              .append(rs.getInt(1)).append("\n");

        rs = stmt.executeQuery(totalJobsQuery);
        if(rs.next())
            sb.append("Total Jobs : ")
              .append(rs.getInt(1)).append("\n");

        rs = stmt.executeQuery(totalApplicationsQuery);
        if(rs.next())
            sb.append("Total Applications : ")
              .append(rs.getInt(1)).append("\n");

        rs = stmt.executeQuery(shortlistedQuery);
        if(rs.next())
            sb.append("Shortlisted Students : ")
              .append(rs.getInt(1));

    }
    catch(Exception e)
    {
        e.printStackTrace();
    }

    return sb.toString();
}
}