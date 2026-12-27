
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.foodbridge.util.HtmlUtil" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Dashboard | FoodBridge</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body>

    <header class="dashboard-header">
        <a href="${pageContext.request.contextPath}/dashboard"
           class="brand">FoodBridge</a>

        <nav>
            <span>
                Welcome,
                <%= HtmlUtil.escape(
                    (String) session.getAttribute("userName")) %>
            </span>

            <a href="${pageContext.request.contextPath}/logout"
               class="logout-link">Logout</a>
        </nav>
    </header>

    <main class="dashboard-container">

        <h1>${dashboardTitle}</h1>

        <p class="dashboard-welcome">
            Welcome to your FoodBridge workspace.
        </p>

        <% String role = (String) session.getAttribute("userRole"); %>

        <% if ("DONOR".equals(role)) { %>

            <section class="dashboard-grid">
                <div class="dashboard-card">
                    <h2>Publish Donation</h2>
                    <p>Share surplus food with nearby NGOs.</p>
                    <a href="${pageContext.request.contextPath}/add-donation"
                     class="dashboard-link">
                       Add Donation
                      </a>
                </div>

                <div class="dashboard-card">
                    <h2>My Donations</h2>
                    <p>View and manage your food donations.</p>
                    <a href="${pageContext.request.contextPath}/my-donations" class="dashboard-link">
                        View Donations
                    </a>
                </div>

                <div class="dashboard-card">
                    <h2>Requests</h2>
                    <p>Review requests received from NGOs.</p>
                    <a href="#" class="dashboard-link">
                        Manage Requests
                    </a>
                </div>
            </section>

        <% } else if ("NGO".equals(role)) { %>

            <section class="dashboard-grid">
                <div class="dashboard-card">
                    <h2>Browse Donations</h2>
                    <p>Find available surplus food donations.</p>
                    <a href="${pageContext.request.contextPath}/browse-donations" class="dashboard-link">
                        Browse Food
                    </a>
                </div>

                <div class="dashboard-card">
                    <h2>My Requests</h2>
                    <p>Track your donation requests.</p>
                    <a href="#" class="dashboard-link">
                        View Requests
                    </a>
                </div>

                <div class="dashboard-card">
                    <h2>Distribution</h2>
                    <p>Track collected and distributed food.</p>
                    <a href="#" class="dashboard-link">
                        View Distribution
                    </a>
                </div>
            </section>

        <% } else if ("ADMIN".equals(role)) { %>

            <section class="dashboard-grid">
                <div class="dashboard-card">
                    <h2>Manage Users</h2>
                    <p>View and manage donor and NGO accounts.</p>
                </div>

                <div class="dashboard-card">
                    <h2>Manage Donations</h2>
                    <p>Monitor donations on the platform.</p>
                </div>

                <div class="dashboard-card">
                    <h2>Reports</h2>
                    <p>Review platform activity and impact.</p>
                </div>
            </section>

        <% } %>

    </main>

</body>
</html>
