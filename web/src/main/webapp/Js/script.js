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
