
package com.foodbridge.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.foodbridge.model.Donation;
import com.foodbridge.util.DBConnection;

public class DonationDAO {

    // 1. Publish a new donation
    public boolean addDonation(Donation donation) {

        String sql = "INSERT INTO DONATIONS ("
                + "DONOR_ID, FOOD_NAME, FOOD_CATEGORY, FOOD_TYPE, "
                + "QUANTITY, UNIT, PREPARED_AT, EXPIRY_TIME, "
                + "PICKUP_ADDRESS, CITY, DESCRIPTION, ALLERGEN_INFO, "
                + "STATUS, ALLOCATED_QUANTITY"
                + ") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, donation.getDonorId());
            statement.setString(2, donation.getFoodName());
            statement.setString(3, donation.getFoodCategory());
            statement.setString(4, donation.getFoodType());
            statement.setDouble(5, donation.getQuantity());
            statement.setString(6, donation.getUnit());

            statement.setTimestamp(7, donation.getPreparedAt());
            statement.setTimestamp(8, donation.getExpiryTime());

            statement.setString(9, donation.getPickupAddress());
            statement.setString(10, donation.getCity());
            statement.setString(11, donation.getDescription());
            statement.setString(12, donation.getAllergenInfo());

            statement.setString(13, "AVAILABLE");
            statement.setDouble(14, 0);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // 2. Get all donations published by a donor
    public List<Donation> getDonationsByDonor(int donorId) {

        List<Donation> donations = new ArrayList<>();

        String sql = "SELECT * FROM DONATIONS "
                + "WHERE DONOR_ID = ? "
                + "ORDER BY CREATED_AT DESC";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, donorId);

            try (ResultSet rs = statement.executeQuery()) {

                while (rs.next()) {
                    donations.add(mapDonation(rs));
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return donations;
    }

 // 3. Get donations available for NGOs
    public List<Donation> getAvailableDonations() {

        List<Donation> donations = new ArrayList<>();

        String sql =
            "SELECT * FROM DONATIONS " +
            "WHERE STATUS IN ('AVAILABLE', 'REQUESTED', 'APPROVED') " +
            "AND EXPIRY_TIME > SYSDATE " +
            "AND QUANTITY > ALLOCATED_QUANTITY " +
            "ORDER BY EXPIRY_TIME ASC";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet rs = statement.executeQuery()) {

            while (rs.next()) {
                donations.add(mapDonation(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return donations;
    }
    
    // 4. Update donation status
    public boolean updateDonationStatus(
            int donationId, String status) {

        String sql = "UPDATE DONATIONS "
                + "SET STATUS = ? "
                + "WHERE DONATION_ID = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, status);
            statement.setInt(2, donationId);

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    
    // Convert database row into Donation object
    private Donation mapDonation(ResultSet rs)
            throws SQLException {

        Donation donation = new Donation();

        donation.setDonationId(rs.getInt("DONATION_ID"));
        donation.setDonorId(rs.getInt("DONOR_ID"));

        donation.setFoodName(rs.getString("FOOD_NAME"));
        donation.setFoodCategory(rs.getString("FOOD_CATEGORY"));
        donation.setFoodType(rs.getString("FOOD_TYPE"));

        donation.setQuantity(rs.getDouble("QUANTITY"));
        donation.setAllocatedQuantity(
                rs.getDouble("ALLOCATED_QUANTITY"));

        donation.setUnit(rs.getString("UNIT"));

        Timestamp preparedAt = rs.getTimestamp("PREPARED_AT");
        Timestamp expiryTime = rs.getTimestamp("EXPIRY_TIME");
        Timestamp createdAt = rs.getTimestamp("CREATED_AT");

        donation.setPreparedAt(preparedAt);
        donation.setExpiryTime(expiryTime);
        donation.setCreatedAt(createdAt);

        donation.setPickupAddress(rs.getString("PICKUP_ADDRESS"));
        donation.setCity(rs.getString("CITY"));

        donation.setDescription(rs.getString("DESCRIPTION"));
        donation.setAllergenInfo(rs.getString("ALLERGEN_INFO"));
        donation.setStatus(rs.getString("STATUS"));

        return donation;
    }
}
