
package com.foodbridge.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DBConnection {


private static final String URL =
        System.getenv("DB_URL");

private static final String USERNAME =
        System.getenv("DB_USERNAME");

private static final String PASSWORD =
        System.getenv("DB_PASSWORD");


    public static Connection getConnection()
            throws SQLException {

        try {
            Class.forName("oracle.jdbc.OracleDriver");
        } catch (ClassNotFoundException e) {
            throw new SQLException(
                "Oracle JDBC driver class was not found.", e
            );
        }

        return DriverManager.getConnection(
                URL,
                USERNAME,
                PASSWORD
        );
    }

    public static void main(String[] args) {

        String sql = "SELECT USER_ID, FULL_NAME, EMAIL, ROLE FROM USERS";

        try (
            Connection connection = getConnection();
            PreparedStatement statement =
                    connection.prepareStatement(sql);
            ResultSet result = statement.executeQuery()
        ) {

            System.out.println("Database connected successfully!");
            System.out.println("--------------------------------");

            while (result.next()) {
                System.out.println("User ID: " + result.getInt("USER_ID"));
                System.out.println("Name: " + result.getString("FULL_NAME"));
                System.out.println("Email: " + result.getString("EMAIL"));
                System.out.println("Role: " + result.getString("ROLE"));
                System.out.println("--------------------------------");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
