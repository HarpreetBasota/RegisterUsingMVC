package com.learn.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.learn.bean.RegisterBean;

public class RegisterDAO {

    private static final String INSERT_USER_SQL =
        "INSERT INTO users (username, password, first_name, last_name) VALUES (?, ?, ?, ?)";

    private static final String CHECK_USER_SQL =
        "SELECT 1 FROM users WHERE username = ?";

    private static final String VALIDATE_USER_SQL =
        "SELECT username, first_name, last_name FROM users WHERE username = ? AND password = ?";

    // getting connection from the DB
    private Connection getConnection() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/bank",
            "root",
            "Hsbford9!#"   
        );
    }
    //1. Checking for dublicate username
    //2. Opens connection
    //3. Runs SELECT 1 FROM users WHERE username = ?
    //4. id any row comes back-> username already exists
    
    public boolean userExists(String username) {
        boolean exists = false;

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(CHECK_USER_SQL)) {

            ps.setString(1, username);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    exists = true;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return exists;
    }
    
    // 1. insert new user
     
    public boolean registerUser(RegisterBean user) {
        boolean isInserted = false;

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(INSERT_USER_SQL)) {

            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPassword());
            ps.setString(3, user.getFirstName());
            ps.setString(4, user.getLastName());

            int rows = ps.executeUpdate();
            isInserted = rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return isInserted;
    }

    	// validating user 
    public RegisterBean validateUser(String username, String password) {
        RegisterBean user = null;

        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(VALIDATE_USER_SQL)) {

            ps.setString(1, username);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    user = new RegisterBean();
                    user.setUsername(rs.getString("username"));
                    user.setFirstName(rs.getString("first_name"));
                    user.setLastName(rs.getString("last_name"));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return user;
    }
}
