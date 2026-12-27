
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Register | FoodBridge</title>
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body>

<div class="auth-container">

    <div class="auth-card">

        <h1>Create Your FoodBridge Account</h1>
        <p>Join us in reducing food waste and supporting communities.</p>
        
        <% if (request.getAttribute("error") != null) { %>
    <div class="error-message">
        Registration could not be completed. Please check your details.
    </div>
<% } %>

      
        <form action="${pageContext.request.contextPath}/register"
              method="post">

            <div class="form-group">
                <label for="fullName">Full Name *</label>
                <input type="text" id="fullName" name="fullName"
                       maxlength="100" required>
            </div>

            <div class="form-group">
                <label for="email">Email Address *</label>
                <input type="email" id="email" name="email"
                       maxlength="150" required>
            </div>

            <div class="form-group">
                <label for="phone">Phone Number *</label>
                <input type="tel" id="phone" name="phone"
                       pattern="[0-9]{10,15}"
                       maxlength="15" required>
            </div>

            <div class="form-group">
                <label for="role">Account Type *</label>
                <select id="role" name="role" required>
                    <option value="">Select account type</option>
                    <option value="DONOR">Food Donor</option>
                    <option value="NGO">NGO / Charity</option>
                </select>
            </div>

            <div class="form-group" id="organizationGroup">
                <label for="organizationName">Organization Name</label>
                <input type="text" id="organizationName"
                       name="organizationName" maxlength="150">
            </div>

            <div class="form-group">
                <label for="address">Address *</label>
                <textarea id="address" name="address"
                          maxlength="300" required></textarea>
            </div>

            <div class="form-group">
                <label for="city">City *</label>
                <input type="text" id="city" name="city"
                       maxlength="100" required>
            </div>

            <div class="form-group">
                <label for="password">Password *</label>
                <input type="password" id="password"
                       name="password" minlength="12"
                       maxlength="128" required>
            </div>

            <div class="form-group">
                <label for="confirmPassword">Confirm Password *</label>
                <input type="password" id="confirmPassword"
                       name="confirmPassword" minlength="12"
                       maxlength="128" required>
            </div>

            <button type="submit" class="btn-primary">
                Create Account
            </button>

        </form>

        <p class="auth-footer">
            Already have an account?
            <a href="${pageContext.request.contextPath}/login">
                Login
            </a>
        </p>

    </div>

</div>

<script>
    const roleSelect = document.getElementById("role");
    const organizationGroup =
        document.getElementById("organizationGroup");
    const organizationInput =
        document.getElementById("organizationName");

    function updateOrganizationField() {
        const isNGO = roleSelect.value === "NGO";

        organizationGroup.style.display = isNGO ? "block" : "none";
        organizationInput.required = isNGO;

        if (!isNGO) {
            organizationInput.value = "";
        }
    }

    roleSelect.addEventListener("change", updateOrganizationField);
    updateOrganizationField();
</script>

</body>
</html>
