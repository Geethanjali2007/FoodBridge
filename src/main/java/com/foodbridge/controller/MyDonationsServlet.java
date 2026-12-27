
package com.foodbridge.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.foodbridge.dao.DonationDAO;
import com.foodbridge.model.Donation;

@WebServlet("/my-donations")
public class MyDonationsServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final DonationDAO donationDAO = new DonationDAO();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect(
                request.getContextPath() + "/login");
            return;
        }

        String role = (String) session.getAttribute("userRole");

        if (!"DONOR".equals(role)) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }

        int donorId = (Integer) session.getAttribute("userId");

        List<Donation> donations =
                donationDAO.getDonationsByDonor(donorId);

        request.setAttribute("donations", donations);

        request.getRequestDispatcher(
            "/WEB-INF/views/my-donations.jsp"
        ).forward(request, response);
    }
}
