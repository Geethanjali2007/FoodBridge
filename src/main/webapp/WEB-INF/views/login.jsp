
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Login | FoodBridge</title>
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">
</head>
<body>

    <main class="auth-container">
        <section class="auth-card">

            <h1>Welcome Back</h1>
            <p>Log in to your FoodBridge account.</p>

            <% if (request.getAttribute("success") != null) { %>
                <p class="success-message">
                    <%= request.getAttribute("success") %>
                </p>
            <% } %>

            <% if (request.getAttribute("error") != null) { %>
                <p class="error-message">
                    <%= request.getAttribute("error") %>
                </p>
            <% } %>

            <form action="${pageContext.request.contextPath}/login"
                  method="post">

                <div class="form-group">
                    <label for="email">Email Address</label>
                    <input type="email"
                           id="email"
                           name="email"
                           required
                           maxlength="150"
                           autocomplete="email"
                           placeholder="Enter your email">
                </div>

                <div class="form-group">
                    <label for="password">Password</label>
                    <input type="password"
                           id="password"
                           name="password"
                           required
                           autocomplete="current-password"
                           placeholder="Enter your password">
                </div>

                <button type="submit" class="auth-button">
                    Login
                </button>

            </form>

            <p class="auth-footer">
                Don't have an account?
                <a href="${pageContext.request.contextPath}/register">
                    Create an account
                </a>
            </p>

        </section>
    </main>

</body>
</html>
