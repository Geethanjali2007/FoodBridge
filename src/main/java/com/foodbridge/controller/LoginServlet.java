
package com.foodbridge.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.foodbridge.dao.UserDAO;
import com.foodbridge.model.User;
import com.foodbridge.util.PasswordUtil;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

    	if ("true".equals(request.getParameter("registered"))) {

    	    request.setAttribute("success",
    	            "Registration successful. Please log in.");

    	} else if ("true".equals(request.getParameter("loggedOut"))) {

    	    request.setAttribute("success",
    	            "You have logged out successfully.");
    	}

        request.getRequestDispatcher(
                "/WEB-INF/views/login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        if (email == null || email.trim().isEmpty()
                || password == null || password.isEmpty()) {

            request.setAttribute("error",
                    "Email and password are required.");

            request.getRequestDispatcher(
                    "/WEB-INF/views/login.jsp").forward(request, response);
            return;
        }

        User user = userDAO.getUserByEmail(
                email.trim().toLowerCase());

        if (user == null
                || !"ACTIVE".equals(user.getAccountStatus())
                || !PasswordUtil.verifyPassword(
                        password, user.getPasswordHash())) {

            request.setAttribute("error",
                    "Invalid email or password.");

            request.getRequestDispatcher(
                    "/WEB-INF/views/login.jsp").forward(request, response);
            return;
        }

        HttpSession oldSession = request.getSession(false);

        if (oldSession != null) {
            oldSession.invalidate();
        }

        HttpSession session = request.getSession(true);
        request.changeSessionId();

        session.setAttribute("userId", user.getUserId());
        session.setAttribute("userName", user.getFullName());
        session.setAttribute("userRole", user.getRole());

        response.sendRedirect(
                request.getContextPath() + "/dashboard");
    }
}
