package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import db.DBConnection;

public class Login {

    public int studentLogin(String email, String password) {

        try {

            Connection con = DBConnection.getConnection();

            String sql =
            "SELECT student_id,name FROM Student WHERE email=? AND password=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1,email);
            ps.setString(2,password);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {

                System.out.println("\nLogin Successful!");
                System.out.println("Welcome " + rs.getString("name"));

                int studentId = rs.getInt("student_id");

                rs.close();
                ps.close();
                con.close();

                return studentId;

            }

            rs.close();
            ps.close();
            con.close();

        }

        catch(Exception e) {

            e.printStackTrace();

        }

        System.out.println("\nInvalid Email or Password");

        return -1;

    }

}