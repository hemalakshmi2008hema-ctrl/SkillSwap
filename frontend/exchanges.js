
const token = localStorage.getItem("token");

if (!token) {
    window.location.replace("login.html");
}

async function loadActiveExchanges() {

    const container = document.getElementById("activeExchanges");
    const message = document.getElementById("message");

    try {

        const response = await fetch(
            "https://skillswap-ropt.onrender.com/api/requests/active",
            {
                method: "GET",
                headers: {
                    "Authorization": "Bearer " + token
                }
            }
        );

        if (!response.ok) {
            throw new Error("Unable to load active exchanges");
        }

        const exchanges = await response.json();

        container.innerHTML = "";

        if (exchanges.length === 0) {
            container.innerHTML = "<p>No active exchanges found.</p>";
            return;
        }

        exchanges.forEach(exchange => {

            const card = document.createElement("div");
            card.className = "skill-card";

            card.innerHTML = `
                <h3>${exchange.fullName}</h3>
                <p>Email: ${exchange.email}</p>
                <p>Status: ${exchange.status}</p>
            `;

            const completeButton = document.createElement("button");

            completeButton.textContent = "Mark as Completed";

            completeButton.onclick = function() {
                completeExchange(exchange.requestId);
            };

            card.appendChild(completeButton);

            container.appendChild(card);

        });

    } catch (error) {
        message.textContent = error.message;
    }
}


async function completeExchange(requestId) {

    const message = document.getElementById("message");

    try {

        const response = await fetch(
            `https://skillswap-ropt.onrender.com/api/requests/${requestId}/complete`,
            {
                method: "PUT",
                headers: {
                    "Authorization": "Bearer " + token
                }
            }
        );

        if (!response.ok) {
            throw new Error("Unable to complete exchange");
        }

        message.textContent = "Exchange completed successfully!";

        loadActiveExchanges();

    } catch (error) {
        message.textContent = error.message;
    }
}


// Load exchanges when page opens
loadActiveExchanges();
