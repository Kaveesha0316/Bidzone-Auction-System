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
                // alert("Please enter a valid bid.");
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
                new Intl.NumberFormat("en-US", { minimumFractionDigits: 2 }).format(item.maxBid);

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

 var PId  = 0;
var itemId;
let countdownInterval;
function LoadSingleProduct(){
    const params = new URLSearchParams(window.location.search);
    const productId = params.get("id");

    // Load product data via servlet
    fetch(`/ee-app/GetProduct?id=${productId}`)
        .then(res => res.json())
        .then(product => {
            console.log(product);

            // Populate product details
            document.getElementById("product-name").innerText = product.name;
            document.getElementById("product-image").src = product.imageUrl;
            document.getElementById("product-description").innerText = product.description;
            document.getElementById("starting-bid").innerText = "Rs. " + product.startBid;
            document.getElementById("current-bid").innerText = "Rs. " + product.maxBid;

            // Countdown timer
            const endTime = parseEndTime(product.endTime);
            startCountdown(endTime);
            PId = product.id;

            // Populate bid history
            const bidList = document.getElementById("bidList");
            const bidCount = document.getElementById("bidSize");
            bidList.innerHTML = ''; // Clear existing items

            const bids = product.bidPlacedEvents;
            bidCount.innerText = bids.length;

            bids.slice().reverse().forEach((bid) => {
                const listItem = document.createElement("li");

                const timeNow = new Date().toLocaleTimeString([], { hour: '2-digit', minute: '2-digit' });
                if (bid.bidder == 1){
                    listItem.innerHTML = `<strong>Kamal</strong> bid <span>Rs.${bid.amount}</span> at <small>${bid.placedData}</small>`;
                }else if (bid.bidder == 2){
                    listItem.innerHTML = `<strong>Nimal</strong> bid <span>Rs.${bid.amount}</span> at <small>${bid.placedData}</small>`;
                }else {
                    listItem.innerHTML = `<strong>Sumal</strong> bid <span>Rs.${bid.amount}</span> at <small>${bid.placedData}</small>`;


                }
                bidList.appendChild(listItem);
            });
        });


    // Connect to WebSocket
    const socket = new WebSocket(`ws://${window.location.host}/ee-app/bid-updates`);


    socket.onopen = () => {
        console.log("Connected to WebSocket");
    };

    // socket.onmessage = (event) => {
    //     console.log("Received message:", event.data);
    //     const data = JSON.parse(event.data);
    //
    //     const itemId = data.itemId;
    //     const bidder = data.bidder;
    //     const amount = data.amount;
    //
    //     if (PId == itemId){
    //         console.log("badu hri")
    //         document.getElementById("current-bid").innerText = "Rs. " + amount;
    //     }
    //
    // };

    socket.onmessage = (event) => {
        console.log("Received message:", event.data);

        const json = JSON.parse(event.data);



        if (json.type === "single") {
            // Handle single bid event
            const bid = json.data;
            itemId = bid.itemId;
            if (PId == itemId){
                console.log("Single bid received:");
                console.log("Item ID:", bid.itemId);
                console.log("Bidder:", bid.bidder);
                console.log("Amount:", bid.amount);
                document.getElementById("current-bid").innerText = "Rs. " + bid.amount;
            }


        } else if (json.type === "list") {

            if (PId == itemId) {
                // Handle list of bids
                const bids = json.data;
                console.log("Bid list received, size:", bids.length);

                bids.forEach((bid, index) => {
                    console.log(`Bid #${index + 1}: Item ID = ${bid.itemId}, Bidder = ${bid.bidder}, Amount = ${bid.amount}`);
                });

                // Example: show size
                const size = bids.length;
                document.getElementById("bidSize").textContent = `${size}`;

                // Example: render list
                const listElement = document.getElementById("bidList");
                listElement.innerHTML = ""; // Clear existing
                bids.slice().reverse().forEach(bid => {
                    // const li = document.createElement("li");
                    // li.textContent = `Item ${bid.itemId}: Bidder ${bid.bidder} placed $${bid.amount}`;
                    // listElement.appendChild(li);

                    const listItem = document.createElement("li");
                    const timeNow = new Date().toLocaleTimeString([], { hour: '2-digit', minute: '2-digit' });

                    if (bid.bidder == 1){
                        listItem.innerHTML = `<strong>Kamal</strong> bid <span>Rs.${bid.amount}</span> at <small>${bid.placedData}</small>`;
                     }else if (bid.bidder == 2) {
                        listItem.innerHTML = `<strong>Nimal</strong> bid <span>Rs.${bid.amount}</span> at <small>${bid.placedData}</small>`;
                    }else {
                        listItem.innerHTML = `<strong>Sumal</strong> bid <span>Rs.${bid.amount}</span> at <small>${bid.placedData}</small>`;

                    }
                    bidList.appendChild(listItem);
                });
            }
        }
    };


    socket.onerror = (error) => {
        console.error("WebSocket error:", error);
    };

    socket.onclose = () => {
        console.log("WebSocket connection closed");
    };
}

function parseEndTime(rawTime) {
    return new Date(rawTime); // works cleanly with "yyyy-MM-dd HH:mm:ss"
}

function formateDate(date){
    // Format components
    const year = date.getFullYear();
    const month = String(date.getMonth() + 1).padStart(2, '0'); // months are 0-indexed
    const day = String(date.getDate()).padStart(2, '0');

    const hours = String(date.getHours()).padStart(2, '0');
    const minutes = String(date.getMinutes()).padStart(2, '0');
    const seconds = String(date.getSeconds()).padStart(2, '0');

// Create formatted string
    const formattedDate = `${year}-${month}-${day} ${hours}:${minutes}:${seconds}`;

    return formattedDate;
}
function startCountdown(endTime) {
    const timeLeftElem = document.getElementById("timeLeft");
    const button = document.getElementById("bid-button"); // replace with your button's actual ID
    const button2 = document.getElementById("autoBidSwitch"); // replace with your button's actual ID
 console.log(endTime);
    function updateCountdown() {
        const now = new Date();
        const diff = endTime - now;

        if (diff <= 0) {
            clearInterval(countdownInterval);
            timeLeftElem.innerText = "Auction ended";
            if (button) button.disabled = true;
            if (button2) button2.disabled = true;
            return;
        }

        const hours = Math.floor(diff / (1000 * 60 * 60));
        const minutes = Math.floor((diff % (1000 * 60 * 60)) / (1000 * 60));
        const seconds = Math.floor((diff % (1000 * 60)) / 1000);

        timeLeftElem.innerText = `${hours} hours, ${minutes} minutes, ${seconds} seconds`;
    }

    updateCountdown(); // call immediately
    countdownInterval = setInterval(updateCountdown, 1000);
}


async function PlaceBid(){
    const bid = document.getElementById("bid").value;
    const startBid = document.getElementById("starting-bid").innerText;
    const currentBid = document.getElementById("current-bid").innerText;
    const myArray = startBid.split(". ");
    const myArray2 = currentBid.split(". ");
    console.log(startBid);

    if (bid > myArray[1]){

        if (bid <= myArray2[1]){
            alert("Your Bid is lower than or same current Bid")
            document.getElementById("bid").value = "";
        }else {

            // console.log(bid);
            // console.log(PId);

            const formData = new URLSearchParams();
            formData.append("bid", bid);
            formData.append("PId", PId);

            try {
                const response = await fetch("/ee-app/placebid", {
                    method: "POST",
                    headers: {
                        "Content-Type": "application/x-www-form-urlencoded"
                    },
                    body: formData.toString()
                });

                const responseText = await response.text();
                console.log("Server response:", responseText);

                if (responseText.trim() === "success") {
                    // alert("successful!");
                    document.getElementById("bid").value = "";
                } else {
                    alert("not success");
                }
            } catch (error) {
                console.error("Fetch error:", error);
                alert("Something went wrong. Try again.");
            }
        }
    }else {
        alert("Your Bid is lower than or same starting Bid")
        document.getElementById("bid").value = "";
    }

}

function logFirst(){
    alert("Please SignIn First");
    window.location = "index.jsp"
}

document.getElementById('autoBidSwitch').addEventListener('change', function () {
    const isChecked = this.checked;
    const maxBid = parseFloat(document.getElementById('maxBid').value);
    const status = document.getElementById('autoBidStatus');
    const startBid = document.getElementById("starting-bid").innerText;
    const currentBid = document.getElementById("current-bid").innerText;
    const myArray = startBid.split(". ");
    const myArray2 = currentBid.split(". ");

    if (isChecked) {
        if (isNaN(maxBid) || maxBid <= 0 ) {
            alert("Please enter valid max bid and increment amounts.");
            this.checked = false;
            return;
        }
        if (maxBid > myArray[1]){

            if (maxBid <= myArray2[1]){
                alert("Your Bid is lower than or same current Bid")
                document.getElementById("maxBid").value = "";
                this.checked = false;
                return;
            }else {
                status.textContent = "Auto-Bid: On";
                console.log("Auto-bid started with Max Bid:", maxBid);
                // Start auto-bid logic here
                PlaceAutoBid();
            }
        }else {
            alert("Your Bid is lower than or same starting Bid")
            this.checked = false;
            return;
        }


    } else {
        status.textContent = "Auto-Bid: Off";
        console.log("Auto-bid stopped");
        DisableAutoBid();
        // Stop auto-bid logic here
    }
});


async function PlaceAutoBid(){
    const maxBidLimit = document.getElementById('maxBid').value;
    const currentBid = document.getElementById("current-bid").innerText;
    const myArray = currentBid.split(". ");
        console.log(maxBidLimit);
        // console.log(PId);

        const formData = new URLSearchParams();
        formData.append("bid", maxBidLimit);
    formData.append("PId", PId);
    formData.append("currentBid", myArray[1]);

        try {
            const response = await fetch("/ee-app/placeautobid", {
                method: "POST",
                headers: {
                    "Content-Type": "application/x-www-form-urlencoded"
                },
                body: formData.toString()
            });

            const responseText = await response.text();
            console.log("Server response:", responseText);

            if (responseText.trim() === "success") {
                alert("successful!");
                document.getElementById("bid").value = "";
            } else {
                alert("not success");
            }
        } catch (error) {
            console.error("Fetch error:", error);
            alert("Something went wrong. Try again.");
        }


}

async function DisableAutoBid(){


    const formData = new URLSearchParams();
    formData.append("PId", PId);

    try {
        const response = await fetch("/ee-app/disbleautobid", {
            method: "POST",
            headers: {
                "Content-Type": "application/x-www-form-urlencoded"
            },
            body: formData.toString()
        });

        const responseText = await response.text();
        console.log("Server response:", responseText);

        if (responseText.trim() === "success") {
            alert("successful!");
            document.getElementById("maxBid").value = "";
        } else {
            // alert("not success");
        }
    } catch (error) {
        console.error("Fetch error:", error);
        alert("Something went wrong. Try again.");
    }


}