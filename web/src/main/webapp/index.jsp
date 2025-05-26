<%--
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
<body>

<!-- Navbar -->
<header class="navbar">
    <div class="logo">BidZone</div>
    <button id="signInBtn" class="btn">Sign In</button>
</header>

<!-- Hero Section -->
<section class="hero">
    <h1>Bid on Your Favorite Gadgets</h1>
    <p>Find great deals on the latest phones, laptops, and more!</p>
</section>

<!-- Auction Section -->
<section class="auction-section">
    <h2>Live Auctions</h2>
    <div class="products">
        <div class="product-card">
            <img src="https://cdn.alloallo.media/catalog/product/apple/iphone/iphone-14-pro-max/iphone-14-pro-max-deep-purple.jpg" alt="iPhone 14"/>
            <h3>iPhone 14 Pro Max</h3>
            <p>Current Bid: $799</p>
            <p class="countdown" data-time="2025-05-28T18:00:00">Ending in: --:--:--</p>
            <button class="bid-btn">Place Bid</button>
        </div>
        <div class="product-card">
            <img src="https://cdn.alloallo.media/catalog/product/apple/iphone/iphone-14-pro-max/iphone-14-pro-max-silver-front.jpg" alt="Samsung S23"/>
            <h3>Samsung Galaxy S23</h3>
            <p>Current Bid: $699</p>
            <p class="countdown" data-time="2025-05-28T20:00:00">Ending in: --:--:--</p>
            <button class="bid-btn">Place Bid</button>
        </div>
    </div>
</section>

<!-- Sign-In Modal -->
<div class="modal" id="signInModal">
    <div class="modal-content">
        <span class="close" id="closeModal">&times;</span>
        <h2>Sign In</h2>
        <form>
            <input type="text" placeholder="Username" required />
            <input type="password" placeholder="Password" required />
            <button type="submit" class="btn">Sign In</button>
        </form>
    </div>
</div>

<script src="Js/script.js"></script>
</body>
</html>

