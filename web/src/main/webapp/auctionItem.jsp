<%@ page import="com.example.ee.core.model.User" %><%--
  Created by IntelliJ IDEA.
  User: user
  Date: 5/27/2025
  Time: 1:06 AM
  To change this template use File | Settings | File Templates.
--%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0"/>
    <title>Auction Item View</title>
    <link rel="stylesheet" href="./Css/styles.css" />
</head>
<body onload="LoadSingleProduct();">

<header class="navbar">
    <div class="logo">BidZone</div>

</header>

<!-- Auction Content -->
<div class="auction-page">

    <div class="auction-detail">
        <div class="image-box">
            <img id="product-image"  src="https://cdn.alloallo.media/catalog/product/apple/iphone/iphone-14-pro-max/iphone-14-pro-max-silver-front.jpg" alt="Auction Item" />
        </div>

        <div class="info-box">
            <h1  id="product-name">iPhone 15 Pro Max</h1>
            <p id="product-description" class="description">
                Experience cutting-edge performance and a stunning camera system with the iPhone 15 Pro Max.
            </p>

            <!-- Auction Stats -->
            <div class="auction-stats">
                <p><strong>Starting Bid:</strong><span id="starting-bid"> $699</span></p>
                <p><strong>Current Bid:</strong> <span id="current-bid">$799</span></p>
                <p><strong>Total Bids:</strong> <span id="bidSize">3</span></p>
                <p><strong>Time Left:</strong> <span id="timeLeft">01:23:45</span></p>
            </div>

            <!-- Bid Input -->
            <div class="bid-section">
                <input type="number" id="bid" placeholder="Enter your bid" class="bid-input" />

                <%
                    HttpSession sessions = request.getSession(false);
                    if (sessions == null || sessions.getAttribute("user") == null) {
                %>
                <button  id="bid-button" onclick="logFirst();" class="bid-btn">Place Bid</button>

                <%
                    System.out.println("not log");
                }else {
//                    User user = (User) sessions.getAttribute("user");
//                    System.out.println(user.getUsername());
                %>
                <button  id="bid-button" onclick="PlaceBid();" class="bid-btn">Place Bid</button>
                <%
                    }

                %>
            </div>

            <!-- Auto Bid Section -->
            <div class="auto-bid-section">
                <label><input type="checkbox" id="autoBidToggle" /> Enable Auto-Bid</label>

                <div class="auto-bid-fields" id="autoBidFields" style="display: none;">
                    <input type="number" placeholder="Max Bid Amount" id="maxBid" />
                    <%
                        HttpSession sessions2 = request.getSession(false);
                        if (sessions2 == null || sessions2.getAttribute("user") != null) {
                            %>
                    <label  class="switch">
                        <input type="checkbox" id="autoBidSwitch">
                        <span class="slider round"></span>
                    </label>
                    <%
                        }
                    %>

                    <span id="autoBidStatus">Auto-Bid: Off</span>
                </div>
            </div>
        </div>
    </div>

    <!-- Bid History -->
    <section class="bid-history-container">
        <div class="history-wrapper">
            <h2>Bid History</h2>
            <ul class="bid-history-list" id="bidList">
<%--                <li><strong>User456</strong> bid <span>$799</span> at <small>2:15 PM</small></li>--%>
<%--                <li><strong>User123</strong> bid <span>$775</span> at <small>2:05 PM</small></li>--%>
<%--                <li><strong>User789</strong> bid <span>$760</span> at <small>1:45 PM</small></li>--%>
            </ul>
        </div>
    </section>

</div>

<script src="Js/script.js"></script>
</body>
</html>
