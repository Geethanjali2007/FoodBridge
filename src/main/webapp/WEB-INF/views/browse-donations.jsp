
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.foodbridge.model.Donation" %>
<%@ page import="com.foodbridge.util.HtmlUtil" %>

<%
    List<Donation> donations =
        (List<Donation>) request.getAttribute("donations");
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Browse Donations | FoodBridge</title>

    <link rel="stylesheet"
          href="<%= request.getContextPath() %>/assets/css/style.css">
</head>

<body>

<header class="dashboard-header">
    <a href="<%= request.getContextPath() %>/dashboard"
       class="brand">FoodBridge</a>

    <nav>
        <span>NGO Dashboard</span>
        <a href="<%= request.getContextPath() %>/logout"
           class="logout-link">Logout</a>
    </nav>
</header>

<main class="browse-container">

    <div class="browse-header">
        <div>
            <h1>Available Food Donations</h1>
            <p>Discover surplus food shared by donors.</p>
        </div>
    </div>

    <% if (donations == null || donations.isEmpty()) { %>

        <div class="empty-state">
            <h2>No donations available</h2>
            <p>There are currently no matching food donations.</p>
        </div>

    <% } else { %>

        <div class="food-grid">

            <% for (Donation d : donations) { %>

                <article class="food-card">

                    <div class="food-card-header">
                        <span class="food-category">
                            <%= HtmlUtil.escape(d.getFoodCategory()) %>
                        </span>

                        <span class="food-type">
                            <%= HtmlUtil.escape(d.getFoodType()) %>
                        </span>
                    </div>

                    <h2>
                        <%= HtmlUtil.escape(d.getFoodName()) %>
                    </h2>

                    <div class="food-details">

                        <p>
                            <strong>Total quantity:</strong>
                            <%= d.getQuantity() %>
                            <%= HtmlUtil.escape(d.getUnit()) %>
                        </p>

                        <p>
                            <strong>Allocated:</strong>
                            <%= d.getAllocatedQuantity() %>
                            <%= HtmlUtil.escape(d.getUnit()) %>
                        </p>

                        <p>
                            <strong>Remaining:</strong>
                            <%= d.getRemainingQuantity() %>
                            <%= HtmlUtil.escape(d.getUnit()) %>
                        </p>

                        <p>
                            <strong>City:</strong>
                            <%= HtmlUtil.escape(d.getCity()) %>
                        </p>

                        <p>
                            <strong>Pickup address:</strong>
                            <%= HtmlUtil.escape(d.getPickupAddress()) %>
                        </p>

                        <p>
                            <strong>Collection deadline:</strong>
                            <%= d.getExpiryTime() %>
                        </p>

                        <p>
                            <strong>Allergen information:</strong>
                            <%= HtmlUtil.escape(d.getAllergenInfo()) %>
                        </p>

                    </div>

                    <p class="food-description">
                        <%= HtmlUtil.escape(d.getDescription()) %>
                    </p>

                    <a href="<%= request.getContextPath() %>/request-donation?donationId=<%= d.getDonationId() %>"
                       class="request-btn">
                        Request Food
                    </a>

                </article>

            <% } %>

        </div>

    <% } %>

    <a href="<%= request.getContextPath() %>/dashboard"
       class="back-link">
        ← Back to Dashboard
    </a>

</main>

</body>
</html>
