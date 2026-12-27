
package com.foodbridge.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        // Prevent browser caching after logout
        response.setHeader("Cache-Control",
                "no-cache, no-store, must-revalidate");
        response.setHeader("Pragma", "no-cache");
        response.setDateHeader("Expires", 0);

        // Check whether a session exists
        HttpSession session = request.getSession(false);

        // Redirect users who are not logged in
        if (session == null ||
                session.getAttribute("userId") == null) {

            response.sendRedirect(
                    request.getContextPath() + "/login");
            return;
        }

        // Get logged-in user's role
        String role = (String) session.getAttribute("userRole");

        if (role == null) {
            session.invalidate();

            response.sendRedirect(
                    request.getContextPath() + "/login");
            return;
        }

        // Display dashboard according to user role
        switch (role) {

            case "DONOR":
                request.setAttribute(
                        "dashboardTitle", "Donor Dashboard");
                break;

            case "NGO":
                request.setAttribute(
                        "dashboardTitle", "NGO Dashboard");
                break;

            case "ADMIN":
                request.setAttribute(
                        "dashboardTitle", "Admin Dashboard");
                break;

            default:
                session.invalidate();

                response.sendRedirect(
                        request.getContextPath() + "/login");
                return;
        }

        // Forward request to dashboard JSP
        request.getRequestDispatcher(
                "/WEB-INF/views/dashboard.jsp")
                .forward(request, response);
    }
}
