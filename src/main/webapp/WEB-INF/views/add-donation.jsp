
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.foodbridge.util.HtmlUtil" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Publish Food Donation | FoodBridge</title>
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body>

<main class="donation-container">

    <section class="donation-form-card">

        <h1>Publish Food Donation</h1>
        <p>Share surplus food with organizations that need it.</p>

        <% if (request.getAttribute("error") != null) { %>
            <p class="error-message">
                <%= HtmlUtil.escape(
                    (String) request.getAttribute("error")) %>
            </p>
        <% } %>

        <form action="${pageContext.request.contextPath}/add-donation"
              method="post">

            <div class="form-group">
                <label>Food Name *</label>
                <input type="text" name="foodName"
                       maxlength="150" required>
            </div>

            <div class="form-group">
                <label>Food Category *</label>
                <select name="foodCategory" required>
                    <option value="">Select category</option>
                    <option value="Cooked Meal">Cooked Meal</option>
                    <option value="Fruits">Fruits</option>
                    <option value="Vegetables">Vegetables</option>
                    <option value="Bakery">Bakery</option>
                    <option value="Packaged Food">Packaged Food</option>
                    <option value="Dairy">Dairy</option>
                    <option value="Other">Other</option>
                </select>
            </div>

            <div class="form-group">
                <label>Food Type *</label>
                <select name="foodType" required>
                    <option value="">Select food type</option>
                    <option value="VEG">Vegetarian</option>
                    <option value="NON_VEG">Non-Vegetarian</option>
                </select>
            </div>

            <div class="form-row">
                <div class="form-group">
                    <label>Quantity *</label>
                    <input type="number" name="quantity"
                           min="0.01" max="1000000"
                           step="0.01" required>
                </div>

                <div class="form-group">
                    <label>Unit *</label>
                    <select name="unit" required>
                        <option value="KG">KG</option>
                        <option value="PLATES">Plates</option>
                        <option value="PACKETS">Packets</option>
                        <option value="LITRES">Litres</option>
                    </select>
                </div>
            </div>

            <div class="form-group">
                <label>Preparation Date and Time *</label>
                <input type="datetime-local"
                       name="preparedAt" required>
            </div>

            <div class="form-group">
                <label>Collection Deadline *</label>
                <input type="datetime-local"
                       name="expiryTime" required>
            </div>

            <div class="form-group">
                <label>Pickup Address *</label>
                <textarea name="pickupAddress"
                          maxlength="300" required></textarea>
            </div>

            <div class="form-group">
                <label>City *</label>
                <input type="text" name="city"
                       maxlength="100" required>
            </div>

            <div class="form-group">
                <label>Description</label>
                <textarea name="description"
                          maxlength="500"></textarea>
            </div>

            <div class="form-group">
                <label>Allergen Information</label>
                <textarea name="allergenInfo"
                          maxlength="300"
                          placeholder="List known allergens or state that information is unavailable."></textarea>
            </div>

            <button type="submit" class="auth-button">
                Publish Donation
            </button>

        </form>

        <p>
            <a href="${pageContext.request.contextPath}/dashboard">
                Back to Dashboard
            </a>
        </p>

    </section>
</main>

</body>
</html>
