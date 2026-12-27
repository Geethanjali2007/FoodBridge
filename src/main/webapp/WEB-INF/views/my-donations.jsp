
<%@ page import="java.util.List" %>
<%@ page import="com.foodbridge.model.Donation" %>
<%@ page import="com.foodbridge.util.HtmlUtil" %>

<%
    List<Donation> donations =
        (List<Donation>) request.getAttribute("donations");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>My Donations - FoodBridge</title>
    <link rel="stylesheet"
      href="<%= request.getContextPath() %>/assets/css/style.css">
</head>
<body>

<div class="donation-list-container">

    <div class="donation-list-header">
        <div>
            <h1>My Donations</h1>
            <p>View and track the food donations you have published.</p>
        </div>

        <a class="primary-btn"
           href="<%= request.getContextPath() %>/add-donation">
            + Add Donation
        </a>
    </div>

    <% if (donations == null || donations.isEmpty()) { %>

        <div class="empty-state">
            <h2>No donations yet</h2>
            <p>You haven't published any food donations.</p>
            <a href="<%= request.getContextPath() %>/add-donation">
                Publish your first donation
            </a>
        </div>

    <% } else { %>

        <div class="donation-table-wrapper">
            <table class="donation-table">
                <thead>
                    <tr>
                        <th>Food</th>
                        <th>Type</th>
                        <th>Total</th>
                        <th>Allocated</th>
                        <th>Remaining</th>
                        <th>City</th>
                        <th>Collection Deadline</th>
                        <th>Status</th>
                    </tr>
                </thead>

                <tbody>
                <% for (Donation d : donations) { %>
                    <tr>
                        <td>
                            <strong>
                                <%= HtmlUtil.escape(d.getFoodName()) %>
                            </strong>
                        </td>

                        <td>
                            <%= HtmlUtil.escape(d.getFoodType()) %>
                        </td>

                        <td>
                            <%= d.getQuantity() %>
                            <%= HtmlUtil.escape(d.getUnit()) %>
                        </td>

                        <td>
                            <%= d.getAllocatedQuantity() %>
                            <%= HtmlUtil.escape(d.getUnit()) %>
                        </td>

                        <td>
                            <%= d.getRemainingQuantity() %>
                            <%= HtmlUtil.escape(d.getUnit()) %>
                        </td>

                        <td>
                            <%= HtmlUtil.escape(d.getCity()) %>
                        </td>

                        <td>
                            <%= d.getExpiryTime() %>
                        </td>

                        <td>
                            <span class="status-label">
                                <%= HtmlUtil.escape(d.getStatus()) %>
                            </span>
                        </td>
                    </tr>
                <% } %>
                </tbody>
            </table>
        </div>

    <% } %>

    <a class="back-link"
       href="<%= request.getContextPath() %>/dashboard">
         Back to Dashboard
    </a>

</div>

</body>
</html>
