
package com.foodbridge.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.foodbridge.dao.UserDAO;
import com.foodbridge.model.User;
import com.foodbridge.util.PasswordUtil;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final UserDAO userDAO = new UserDAO();
    
    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher(
                "/WEB-INF/views/register.jsp")
                .forward(request, response);
    }

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String fullName = request.getParameter("fullName");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirmPassword");
        String phone = request.getParameter("phone");
        String role = request.getParameter("role");
        String organizationName =
                request.getParameter("organizationName");
        String address = request.getParameter("address");
        String city = request.getParameter("city");

        // Validate required fields
        if (isBlank(fullName) || isBlank(email)
                || isBlank(password) || isBlank(confirmPassword)
                || isBlank(phone) || isBlank(role)
                || isBlank(address) || isBlank(city)) {

            request.setAttribute("error", "Please fill in all required fields.");
            request.getRequestDispatcher(
                    "/WEB-INF/views/register.jsp").forward(request, response);
            return;
        }

        // Validate email
        if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            request.setAttribute("error", "Enter a valid email address.");
            request.getRequestDispatcher(
                    "/WEB-INF/views/register.jsp").forward(request, response);
            return;
        }

        // Validate password
        if (password.length() < 12 || password.length() > 128) {
            request.setAttribute("error",
                    "Password must contain 12 to 128 characters.");
            request.getRequestDispatcher(
                    "/WEB-INF/views/register.jsp").forward(request, response);
            return;
        }

        if (!password.equals(confirmPassword)) {
            request.setAttribute("error", "Passwords do not match.");
            request.getRequestDispatcher(
                    "/WEB-INF/views/register.jsp").forward(request, response);
            return;
        }

        // Validate role
        if (!"DONOR".equals(role) && !"NGO".equals(role)) {
            request.setAttribute("error", "Invalid account type.");
            request.getRequestDispatcher(
                    "/WEB-INF/views/register.jsp").forward(request, response);
            return;
        }

        if (fullName.length() > 100 || email.length() > 150
                || phone.length() > 15 || address.length() > 300
                || city.length() > 100
                || (!isBlank(organizationName)
                    && organizationName.length() > 150)) {

            request.setAttribute("error", "One or more fields exceed the allowed length.");
            request.getRequestDispatcher(
                    "/WEB-INF/views/register.jsp").forward(request, response);
            return;
        }

        if (!phone.matches("[0-9]{10,15}")) {
            request.setAttribute("error", "Enter a valid phone number.");
            request.getRequestDispatcher(
                    "/WEB-INF/views/register.jsp").forward(request, response);
            return;
        }

        if ("NGO".equals(role) && isBlank(organizationName)) {
            request.setAttribute("error",
                    "Organization name is required for NGO accounts.");
            request.getRequestDispatcher(
                    "/WEB-INF/views/register.jsp").forward(request, response);
            return;
        }

        if (organizationName != null
                && organizationName.length() > 150) {
            request.setAttribute("error",
                    "Organization name is too long.");
            request.getRequestDispatcher(
                    "/WEB-INF/views/register.jsp").forward(request, response);
            return;
        }

        // Check whether email already exists
        if (userDAO.getUserByEmail(email.trim()) != null) {
            request.setAttribute("error",
                    "An account with this email already exists.");
            request.getRequestDispatcher(
                    "/WEB-INF/views/register.jsp").forward(request, response);
            return;
        }

        // Hash password before storing it
        String passwordHash = PasswordUtil.hashPassword(password);

        User user = new User(
                fullName.trim(),
                email.trim().toLowerCase(),
                passwordHash,
                phone.trim(),
                role,
                organizationName,
                address.trim(),
                city.trim()
        );

        boolean registered = userDAO.registerUser(user);

        if (registered) {
            response.sendRedirect(
                    request.getContextPath() + "/login?registered=true");
        } else {
            request.setAttribute("error",
                    "Registration failed. Please try again.");
            request.getRequestDispatcher(
                    "/WEB-INF/views/register.jsp").forward(request, response);
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
