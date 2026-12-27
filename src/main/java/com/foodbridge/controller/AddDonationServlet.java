
package com.foodbridge.controller;

import java.io.IOException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.foodbridge.dao.DonationDAO;
import com.foodbridge.model.Donation;

@WebServlet("/add-donation")
public class AddDonationServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final DonationDAO donationDAO = new DonationDAO();

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null
                || session.getAttribute("userId") == null
                || !"DONOR".equals(session.getAttribute("userRole"))) {

            response.sendRedirect(
                    request.getContextPath() + "/login");
            return;
        }

        request.getRequestDispatcher(
                "/WEB-INF/views/add-donation.jsp").forward(request, response);
    }

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession(false);

        if (session == null
                || session.getAttribute("userId") == null
                || !"DONOR".equals(session.getAttribute("userRole"))) {

            response.sendRedirect(
                    request.getContextPath() + "/login");
            return;
        }

        try {
            int donorId = (Integer) session.getAttribute("userId");

            String foodName = request.getParameter("foodName");
            String category = request.getParameter("foodCategory");
            String foodType = request.getParameter("foodType");
            String unit = request.getParameter("unit");
            String quantityText = request.getParameter("quantity");
            String preparedText = request.getParameter("preparedAt");
            String expiryText = request.getParameter("expiryTime");
            String address = request.getParameter("pickupAddress");
            String city = request.getParameter("city");
            String description = request.getParameter("description");
            String allergens = request.getParameter("allergenInfo");

            if (foodName == null || foodName.trim().isEmpty()
                    || category == null || category.trim().isEmpty()
                    || foodType == null
                    || unit == null
                    || quantityText == null
                    || preparedText == null
                    || expiryText == null
                    || address == null || address.trim().isEmpty()
                    || city == null || city.trim().isEmpty()) {

                throw new IllegalArgumentException("Please complete all required fields.");
            }

            foodName = foodName.trim();
            category = category.trim();
            address = address.trim();
            city = city.trim();

            if (foodName.length() > 150
                    || category.length() > 50
                    || address.length() > 300
                    || city.length() > 100
                    || (description != null && description.length() > 500)
                    || (allergens != null && allergens.length() > 300)) {

                throw new IllegalArgumentException("One or more fields exceed the allowed length.");
            }

            if (!foodType.equals("VEG") && !foodType.equals("NON_VEG")) {
                throw new IllegalArgumentException("Invalid food type.");
            }

            if (!unit.equals("KG") && !unit.equals("PLATES")
                    && !unit.equals("PACKETS") && !unit.equals("LITRES")) {
                throw new IllegalArgumentException("Invalid quantity unit.");
            }

            double quantity = Double.parseDouble(quantityText);

            if (!Double.isFinite(quantity)
                    || quantity <= 0 || quantity > 1000000) {
                throw new IllegalArgumentException("Enter a valid quantity.");
            }

            LocalDateTime preparedDate = LocalDateTime.parse(preparedText);
            LocalDateTime expiryDate = LocalDateTime.parse(expiryText);
            LocalDateTime now = LocalDateTime.now();

            if (preparedDate.isAfter(now)
                    || !expiryDate.isAfter(preparedDate)
                    || !expiryDate.isAfter(now)) {
                throw new IllegalArgumentException(
                        "Check the preparation and collection deadline.");
            }

            Donation donation = new Donation();

            donation.setDonorId(donorId);
            donation.setFoodName(foodName);
            donation.setFoodCategory(category);
            donation.setFoodType(foodType);
            donation.setQuantity(quantity);
            donation.setUnit(unit);

            donation.setPreparedAt(
                    Timestamp.valueOf(preparedDate));
            donation.setExpiryTime(
                    Timestamp.valueOf(expiryDate));

            donation.setPickupAddress(address);
            donation.setCity(city);
            donation.setDescription(description);
            donation.setAllergenInfo(allergens);

            boolean saved = donationDAO.addDonation(donation);

            if (saved) {
                response.sendRedirect(
                        request.getContextPath()
                                + "/my-donations?success=true");
            } else {
                throw new IllegalArgumentException(
                        "Unable to publish donation. Please try again.");
            }

        } catch (IllegalArgumentException | DateTimeParseException e) {

            request.setAttribute("error", e.getMessage());

            request.getRequestDispatcher(
                    "/WEB-INF/views/add-donation.jsp")
                    .forward(request, response);
        }
    }
}
