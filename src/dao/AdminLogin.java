package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import db.DBConnection;
import java.sql.*;

public class AdminLogin
{
    public int adminLogin(String username, String password)
    {
        Connection con = DBConnection.getConnection();

        try
        {
            String query =
            "SELECT admin_id FROM Admin WHERE username=? AND password=?";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if(rs.next())
            {
                System.out.println("\nAdmin Login Successful!");

                return rs.getInt("admin_id");
            }
            else
            {
                System.out.println("\nInvalid Username or Password!");

                return -1;
            }
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }

        return -1;
    }
}