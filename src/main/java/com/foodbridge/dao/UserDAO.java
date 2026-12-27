
package com.foodbridge.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.foodbridge.model.User;
import com.foodbridge.util.DBConnection;

public class UserDAO {

    // Register a new user
    public boolean registerUser(User user) {

        String sql = "INSERT INTO USERS "
                + "(FULL_NAME, EMAIL, PASSWORD_HASH, PHONE, "
                + "ROLE, ORGANIZATION_NAME, ADDRESS, CITY) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (
            Connection connection = DBConnection.getConnection();
            PreparedStatement statement =
                    connection.prepareStatement(sql)
        ) {

            statement.setString(1, user.getFullName());
            statement.setString(2, user.getEmail());
            statement.setString(3, user.getPasswordHash());
            statement.setString(4, user.getPhone());
            statement.setString(5, user.getRole());
            statement.setString(6, user.getOrganizationName());
            statement.setString(7, user.getAddress());
            statement.setString(8, user.getCity());

            int rows = statement.executeUpdate();

            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Find user by email
    public User getUserByEmail(String email) {

        String sql = "SELECT * FROM USERS WHERE EMAIL = ?";

        try (
            Connection connection = DBConnection.getConnection();
            PreparedStatement statement =
                    connection.prepareStatement(sql)
        ) {

            statement.setString(1, email);

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {

                    User user = new User();

                    user.setUserId(result.getInt("USER_ID"));
                    user.setFullName(result.getString("FULL_NAME"));
                    user.setEmail(result.getString("EMAIL"));
                    user.setPasswordHash(
                            result.getString("PASSWORD_HASH"));
                    user.setPhone(result.getString("PHONE"));
                    user.setRole(result.getString("ROLE"));
                    user.setOrganizationName(
                            result.getString("ORGANIZATION_NAME"));
                    user.setAddress(result.getString("ADDRESS"));
                    user.setCity(result.getString("CITY"));
                    user.setAccountStatus(
                            result.getString("ACCOUNT_STATUS"));

                    return user;
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
}
