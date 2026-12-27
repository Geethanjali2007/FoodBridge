
<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>FoodBridge | Reduce Food Waste</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/assets/css/style.css">
</head>

<body>

    <header class="navbar">
        <h2>FoodBridge</h2>

        <nav>
            <a href="index.jsp">Home</a>
            <a href="#about">About</a>
            <a href="#how-it-works">How It Works</a>
            <a href="${pageContext.request.contextPath}/login"
   class="login-btn">
    Login
</a>
        </nav>
    </header>

    <main class="hero">

        <div class="hero-content">

            <h1>Share Food.<br>Reduce Waste.<br>Make an Impact.</h1>

            <p>
                FoodBridge connects food donors with NGOs
                to redistribute surplus food to people in need.
            </p>

            <div class="hero-buttons">
                <a href="${pageContext.request.contextPath}/register"
   class="primary-btn">
    Become a Donor
</a>

<a href="${pageContext.request.contextPath}/register"
   class="secondary-btn">
    Join as NGO
</a>
            </div>

        </div>

    </main>

    <section id="about" class="about">
        <h2>About FoodBridge</h2>

        <p>
            Our mission is to reduce food waste by connecting
            organizations with surplus food to those who can
            distribute it to people in need.
        </p>
    </section>

    <section id="how-it-works" class="how-it-works">

        <h2>How FoodBridge Works</h2>

        <div class="steps">

            <div class="step">
                <h3>01. Donate</h3>
                <p>Donors list their available surplus food.</p>
            </div>

            <div class="step">
                <h3>02. Connect</h3>
                <p>NGOs discover and request available food.</p>
            </div>

            <div class="step">
                <h3>03. Collect</h3>
                <p>Approved food donations are collected.</p>
            </div>

        </div>

    </section>

    <footer>
        <p>© 2026 FoodBridge. Reducing food waste, building a better future.</p>
    </footer>

</body>
</html>
