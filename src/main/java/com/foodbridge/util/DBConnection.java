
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

        if (URL == null || USERNAME == null || PASSWORD == null) {
            throw new SQLException(
                "Database environment variables are missing. " +
                "Check DB_URL, DB_USERNAME and DB_PASSWORD."
            );
        }

        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException(
                "PostgreSQL JDBC driver was not found.", e
            );
        }

        return DriverManager.getConnection(
                URL,
                USERNAME,
                PASSWORD
        );
    }

    public static void main(String[] args) {

        String sql =
            "SELECT user_id, full_name, email, role FROM users";

        try (
            Connection connection = getConnection();
            PreparedStatement statement =
                    connection.prepareStatement(sql);
            ResultSet result = statement.executeQuery()
        ) {

            System.out.println(
                "PostgreSQL database connected successfully!"
            );

            System.out.println("--------------------------------");

            while (result.next()) {
                System.out.println(
                    "User ID: " + result.getLong("user_id")
                );
                System.out.println(
                    "Name: " + result.getString("full_name")
                );
                System.out.println(
                    "Email: " + result.getString("email")
                );
                System.out.println(
                    "Role: " + result.getString("role")
                );

                System.out.println("--------------------------------");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
