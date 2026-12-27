
package com.foodbridge.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;

import com.foodbridge.model.DonationRequest;
import com.foodbridge.util.DBConnection;

public class DonationRequestDAO {

    public boolean createRequest(DonationRequest request) {

        String sql =
            "INSERT INTO DONATION_REQUESTS " +
            "(DONATION_ID, NGO_ID, REQUESTED_QUANTITY, NOTES, STATUS) " +
            "VALUES (?, ?, ?, ?, 'PENDING')";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, request.getDonationId());
            statement.setInt(2, request.getNgoId());
            statement.setDouble(3, request.getRequestedQuantity());
            statement.setString(4, request.getNotes());

            return statement.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    

    
    public boolean approveRequest(int requestId, int donorId) {

        Connection connection = null;

        try {
            connection = DBConnection.getConnection();
            connection.setAutoCommit(false);

            // 1. Lock and retrieve the donation.
            String donationSql =
                "SELECT D.DONATION_ID, D.QUANTITY, " +
                "D.ALLOCATED_QUANTITY, D.EXPIRY_TIME, D.STATUS " +
                "FROM DONATIONS D " +
                "JOIN DONATION_REQUESTS R " +
                "ON D.DONATION_ID = R.DONATION_ID " +
                "WHERE R.REQUEST_ID = ? " +
                "AND D.DONOR_ID = ? " +
                "FOR UPDATE OF D.ALLOCATED_QUANTITY";

            int donationId;
            double totalQuantity;
            double allocatedQuantity;

            try (PreparedStatement ps =
                    connection.prepareStatement(donationSql)) {

                ps.setInt(1, requestId);
                ps.setInt(2, donorId);

                try (ResultSet rs = ps.executeQuery()) {

                    if (!rs.next()) {
                        connection.rollback();
                        return false;
                    }

                    donationId = rs.getInt("DONATION_ID");
                    totalQuantity = rs.getDouble("QUANTITY");
                    allocatedQuantity =
                        rs.getDouble("ALLOCATED_QUANTITY");

                    java.sql.Timestamp expiry =
                        rs.getTimestamp("EXPIRY_TIME");

                    if (expiry == null ||
                        !expiry.toLocalDateTime().isAfter(
                            java.time.LocalDateTime.now())) {

                        connection.rollback();
                        return false;
                    }
                }
            }

            // 2. Lock and retrieve the pending request.
            String requestSql =
                "SELECT REQUESTED_QUANTITY " +
                "FROM DONATION_REQUESTS " +
                "WHERE REQUEST_ID = ? " +
                "AND DONATION_ID = ? " +
                "AND STATUS = 'PENDING' " +
                "FOR UPDATE";

            double requestedQuantity;

            try (PreparedStatement ps =
                    connection.prepareStatement(requestSql)) {

                ps.setInt(1, requestId);
                ps.setInt(2, donationId);

                try (ResultSet rs = ps.executeQuery()) {

                    if (!rs.next()) {
                        connection.rollback();
                        return false;
                    }

                    requestedQuantity =
                        rs.getDouble("REQUESTED_QUANTITY");
                }
            }

            // 3. Check available quantity.
            double remainingQuantity =
                totalQuantity - allocatedQuantity;

            if (requestedQuantity > remainingQuantity) {
                connection.rollback();
                return false;
            }

            // 4. Allocate the requested quantity.
            String updateDonation =
                "UPDATE DONATIONS " +
                "SET ALLOCATED_QUANTITY = ALLOCATED_QUANTITY + ?, " +
                "STATUS = 'APPROVED' " +
                "WHERE DONATION_ID = ?";

            try (PreparedStatement ps =
                    connection.prepareStatement(updateDonation)) {

                ps.setDouble(1, requestedQuantity);
                ps.setInt(2, donationId);
                ps.executeUpdate();
            }

            // 5. Approve the request.
            String updateRequest =
                "UPDATE DONATION_REQUESTS " +
                "SET STATUS = 'APPROVED' " +
                "WHERE REQUEST_ID = ? " +
                "AND STATUS = 'PENDING'";

            try (PreparedStatement ps =
                    connection.prepareStatement(updateRequest)) {

                ps.setInt(1, requestId);

                if (ps.executeUpdate() != 1) {
                    connection.rollback();
                    return false;
                }
            }

            connection.commit();
            return true;

        } catch (SQLException e) {

            if (connection != null) {
                try {
                    connection.rollback();
                } catch (SQLException rollbackError) {
                    rollbackError.printStackTrace();
                }
            }

            e.printStackTrace();
            return false;

        } finally {

            if (connection != null) {
                try {
                    connection.setAutoCommit(true);
                    connection.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
