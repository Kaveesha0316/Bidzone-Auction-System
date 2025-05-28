document.addEventListener("DOMContentLoaded", function () {
    // Modal controls
    const modal = document.getElementById('signInModal');
    const signInBtn = document.getElementById('signInBtn');
    const closeModal = document.getElementById('closeModal');

    if (signInBtn && modal && closeModal) {
        signInBtn.onclick = () => {
            modal.style.display = 'block';
        };

        closeModal.onclick = () => {
            modal.style.display = 'none';
        };

        window.onclick = (e) => {
            if (e.target === modal) {
                modal.style.display = 'none';
            }
        };
    }

    // Countdown Timer
    function updateCountdowns() {
        const countdowns = document.querySelectorAll('.countdown');
        countdowns.forEach(cd => {
            const endTime = new Date(cd.getAttribute('data-time'));
            const now = new Date();
            const diff = endTime - now;

            if (diff <= 0) {
                cd.textContent = 'Auction ended';
                return;
            }

            const hours = String(Math.floor(diff / (1000 * 60 * 60))).padStart(2, '0');
            const minutes = String(Math.floor((diff / (1000 * 60)) % 60)).padStart(2, '0');
            const seconds = String(Math.floor((diff / 1000) % 60)).padStart(2, '0');

            cd.textContent = `Ending in: ${hours}:${minutes}:${seconds}`;
        });
    }

    setInterval(updateCountdowns, 1000);

    // Toggle auto-bid section
    const autoBidToggle = document.getElementById("autoBidToggle");
    const autoFields = document.getElementById("autoBidFields");

    if (autoBidToggle && autoFields) {
        autoBidToggle.addEventListener("change", function () {
            autoFields.style.display = this.checked ? "flex" : "none";
        });
    }

    // Place bid logic
    const placeBidBtn = document.querySelector(".bid-btn");
    if (placeBidBtn) {
        placeBidBtn.addEventListener("click", function () {
            const bidInput = document.querySelector(".bid-input");
            const bidAmount = parseFloat(bidInput.value);
            if (!bidAmount || isNaN(bidAmount)) {
                alert("Please enter a valid bid.");
                return;
            }

            const historyList = document.getElementById("bidHistory");
            const currentTime = new Date().toLocaleTimeString([], { hour: '2-digit', minute: '2-digit' });

            const li = document.createElement("li");
            li.innerHTML = `<strong>You</strong> bid <span>$${bidAmount}</span> at <small>${currentTime}</small>`;
            historyList.prepend(li);

            document.getElementById("currentBid").innerText = `$${bidAmount}`;
            const countSpan = document.getElementById("bidCount");
            countSpan.innerText = parseInt(countSpan.innerText) + 1;

            bidInput.value = '';
        });
    }

    // Start Auto Bid logic
    const startAutoBtn = document.querySelector(".start-auto-btn");
    if (startAutoBtn) {
        startAutoBtn.addEventListener("click", function () {
            const maxBid = parseFloat(document.getElementById("maxBid").value);
            const increment = parseFloat(document.getElementById("increment").value);

            if (!maxBid || !increment || maxBid <= 0 || increment <= 0) {
                alert("Please enter valid values for auto bid.");
                return;
            }

            alert(`Auto-bidding activated up to $${maxBid} with increments of $${increment}`);
        });
    }
});


///////////////////////////////////////////////////////

async function signIn() {
    const username = document.getElementById("username").value;
    const password = document.getElementById("password").value;

    const formData = new URLSearchParams();
    formData.append("username", username);
    formData.append("password", password);

    try {
        const response = await fetch("/ee-app/signin", {
            method: "POST",
            headers: {
                "Content-Type": "application/x-www-form-urlencoded"
            },
            body: formData.toString()
        });

        const responseText = await response.text();
        console.log("Server response:", responseText);

        if (responseText.trim() === "success") {
            alert("Login successful!");
            window.location.reload();
        } else {
            alert("Invalid username or password");
        }
    } catch (error) {
        console.error("Fetch error:", error);
        alert("Something went wrong. Try again.");
    }
}

async function logout() {
    try {
        const response = await fetch("/ee-app/logout", { method: "GET" });
        if (response.redirected) {
            window.location.href = response.url;
        } else {
            alert("Logout failed.");
        }
    } catch (error) {
        console.error("Logout error:", error);
        alert("Something went wrong during logout.");
    }
}

async function loadHomepageProduct() {
    const template = document.getElementById("product");
    const container = document.getElementById("product-main");

    try {
        const response = await fetch("/ee-app/products"); // Your servlet URL
        if (!response.ok) throw new Error("Failed to fetch products");

        const data = await response.json();
        const productList = data.productList || [];

        // Clear previous clones
        container.querySelectorAll(".product-card:not(#product)").forEach(card => card.remove());

        productList.forEach(item => {
            const clone = template.cloneNode(true);
            clone.style.display = "block";

            clone.querySelector("[data-id='product-image']").src =  item.imageUrl;
            clone.querySelector("[data-id='product-title']").innerText = item.name;
            clone.querySelector("[data-id='product-price']").innerText = "Current Bid: Rs. " +
                new Intl.NumberFormat("en-US", { minimumFractionDigits: 2 }).format(item.currentBid);

            clone.querySelector("[data-id='bid-button']").addEventListener("click", (e) => {
                window.location.href = `/ee-app/auctionItem.jsp?id=${item.id}`;
            });

            const countdown = clone.querySelector("[data-id='product-countdown']");
            countdown.setAttribute("data-time", item.endTime);
            countdown.innerText = "Ending in: --:--:--"; // optional countdown



            container.appendChild(clone);
        });

    } catch (err) {
        console.error("Error loading products:", err);
    }
}

function LoadSingleProduct(){
    const params = new URLSearchParams(window.location.search);
    const productId = params.get("id");

    // Load product data via servlet
    fetch(`/ee-app/GetProduct?id=${productId}`)
        .then(res => res.json())
        .then(product => {
            console.log(product)
            document.getElementById("product-name").innerText = product.name;
            document.getElementById("product-image").src = product.imageUrl;
            document.getElementById("starting-bid").innerText = "Rs. " + product.currentBid;
            document.getElementById("current-bid").innerText = "Rs. " + product.currentBid;
        });

    // Connect to WebSocket
    const socket = new WebSocket(`ws://${window.location.host}/ee-app/bid/${productId}`);


    // const socket = new WebSocket("ws://localhost:8080/your-app-name/chat");

    socket.onopen = () => {
        console.log("Connected to WebSocket");
    };

    socket.onmessage = (event) => {
        const msg = document.createElement("li");
        msg.textContent = event.data;
        document.getElementById("chat").appendChild(msg);
    };

    socket.onerror = (error) => {
        console.error("WebSocket error:", error);
    };

    socket.onclose = () => {
        console.log("WebSocket connection closed");
    };
}


