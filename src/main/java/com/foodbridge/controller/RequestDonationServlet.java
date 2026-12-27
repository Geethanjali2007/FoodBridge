
package com.foodbridge.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.foodbridge.dao.DonationRequestDAO;
import com.foodbridge.model.DonationRequest;

@WebServlet("/request-donation")
public class RequestDonationServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final DonationRequestDAO requestDAO =
            new DonationRequestDAO();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
                session.getAttribute("userId") == null) {
            response.sendRedirect(
                    request.getContextPath() + "/login");
            return;
        }

        if (!"NGO".equals(session.getAttribute("userRole"))) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }

        String donationIdValue =
                request.getParameter("donationId");

        try {
            int donationId = Integer.parseInt(donationIdValue);

            if (donationId <= 0) {
                response.sendError(
                        HttpServletResponse.SC_BAD_REQUEST);
                return;
            }

            request.setAttribute("donationId", donationId);

            request.getRequestDispatcher(
                    "/WEB-INF/views/request-donation.jsp")
                    .forward(request, response);

        } catch (NumberFormatException e) {
            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
                session.getAttribute("userId") == null) {
            response.sendRedirect(
                    request.getContextPath() + "/login");
            return;
        }

        if (!"NGO".equals(session.getAttribute("userRole"))) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }

        try {
            int ngoId = (Integer) session.getAttribute("userId");

            int donationId = Integer.parseInt(
                    request.getParameter("donationId"));

            double quantity = Double.parseDouble(
                    request.getParameter("requestedQuantity"));

            String notes = request.getParameter("notes");

            if (donationId <= 0 ||
                    !Double.isFinite(quantity) ||
                    quantity <= 0 ||
                    notes != null && notes.length() > 500) {

                request.setAttribute("error",
                        "Please enter valid request details.");

                request.setAttribute("donationId", donationId);

                request.getRequestDispatcher(
                        "/WEB-INF/views/request-donation.jsp")
                        .forward(request, response);
                return;
            }

            DonationRequest donationRequest =
                    new DonationRequest();

            donationRequest.setDonationId(donationId);
            donationRequest.setNgoId(ngoId);
            donationRequest.setRequestedQuantity(quantity);
            donationRequest.setNotes(notes);

            boolean success =
                    requestDAO.createRequest(donationRequest);

            if (success) {
                response.sendRedirect(
                        request.getContextPath()
                        + "/my-requests?success=true");
            } else {
                request.setAttribute("error",
                        "Unable to submit your request.");

                request.setAttribute("donationId", donationId);

                request.getRequestDispatcher(
                        "/WEB-INF/views/request-donation.jsp")
                        .forward(request, response);
            }

        } catch (NumberFormatException e) {
            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST);
        }
    }
}
