
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.foodbridge.util.HtmlUtil" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Request Food | FoodBridge</title>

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

<main class="request-container">

    <div class="request-card">

        <h1>Request Food Donation</h1>

        <p>
            Enter the quantity of food your organization needs.
        </p>

        <% if (request.getAttribute("error") != null) { %>
            <div class="form-error">
                <%= HtmlUtil.escape(
                    (String) request.getAttribute("error")) %>
            </div>
        <% } %>

        <form method="post"
              action="<%= request.getContextPath() %>/request-donation">

            <input type="hidden"
                   name="donationId"
                   value="<%= request.getAttribute("donationId") %>">

            <div class="form-group">
                <label for="requestedQuantity">
                    Requested Quantity
                </label>

                <input type="number"
                       id="requestedQuantity"
                       name="requestedQuantity"
                       min="0.01"
                       step="0.01"
                       placeholder="Enter quantity"
                       required>
            </div>

            <div class="form-group">
                <label for="notes">
                    Additional Notes
                </label>

                <textarea id="notes"
                          name="notes"
                          maxlength="500"
                          placeholder="Explain your collection requirements"></textarea>
            </div>

            <button type="submit" class="request-submit-btn">
                Submit Request
            </button>

        </form>

        <a href="<%= request.getContextPath() %>/browse-donations"
           class="back-link">
            ← Back to Donations
        </a>

    </div>

</main>

</body>
</html>
