<%@ page import="com.example.ee.core.model.User" %><%--
  Created by IntelliJ IDEA.
  User: user
  Date: 5/26/2025
  Time: 5:58 PM
  To change this template use File | Settings | File Templates.
--%>


<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0"/>
    <title>Online Auction Site</title>
    <link rel="stylesheet" href="./Css/styles.css" />
</head>
<body onload="loadHomepageProduct();">

<!-- Navbar -->
<header class="navbar">
    <div class="logo">BidZone</div>
    <%
        HttpSession sessions = request.getSession(false);
        if (sessions == null || sessions.getAttribute("user") == null) {
    %>
    <button id="signInBtn" class="btn">Sign In</button>
            <%
            System.out.println("not log");
        }else {
            User user = (User) sessions.getAttribute("user");
            System.out.println(user.getUsername());
            %>
    <button onclick="logout();" class="btn">Sign Out</button>
    <%
        }

    %>
</header>

<!-- Hero Section -->
<section class="hero">
    <h1>Bid on Your Favorite Gadgets</h1>
    <p>Find great deals on the latest phones, laptops, and more!</p>
</section>

<!-- Auction Section -->
<section class="auction-section">
    <h2>Live Auctions</h2>
    <div class="products" id="product-main">
        <div class="product-card" id="product" style="display: none">
            <img data-id="product-image" src="..." alt="iPhone 14" />
            <h3 data-id="product-title">iPhone 14 Pro Max</h3>
            <p data-id="product-price">Current Bid: $799</p>
            <p data-id="product-countdown" class="countdown" data-time="...">Ending in: --:--:--</p>
            <button data-id="bid-button" class="bid-btn">Place Bid</button>
        </div>
    </div>
</section>


<!-- Sign-In Modal -->
<div class="modal" id="signInModal">
    <div class="modal-content">
        <span class="close" id="closeModal">&times;</span>
        <h2>Sign In</h2>
        <form>
            <input id="username" type="text" placeholder="Username" required />
            <input id="password" type="password" placeholder="Password" required />
            <button onclick="signIn();" type="submit" class="btn">Sign In</button>
        </form>
    </div>
</div>

<script src="Js/script.js"></script>
</body>
</html>

