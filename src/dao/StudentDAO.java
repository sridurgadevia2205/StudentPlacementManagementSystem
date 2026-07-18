package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import db.DBConnection;
import model.Student;

public class StudentDAO {

    public void registerStudent(Student student) {

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO Student(name,email,password,phone,department,cgpa,graduation_year,resume_path) VALUES(?,?,?,?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, student.getName());
            ps.setString(2, student.getEmail());
            ps.setString(3, student.getPassword());
            ps.setString(4, student.getPhone());
            ps.setString(5, student.getDepartment());
            ps.setDouble(6, student.getCgpa());
            ps.setInt(7, student.getGraduationYear());
            ps.setString(8, student.getResumePath());

            int rows = ps.executeUpdate();

            if(rows > 0) {
                System.out.println("\nStudent Registered Successfully!");
            }
            else {
                System.out.println("\nRegistration Failed!");
            }

            ps.close();
            con.close();

        }
        catch(Exception e) {
            e.printStackTrace();
        }

    }

}