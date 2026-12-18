
const token = localStorage.getItem("token");

if (!token) {
    window.location.replace("login.html");
}

async function loadCompletedExchanges() {

    const container = document.getElementById("completedExchanges");
    const message = document.getElementById("message");

    try {

        const response = await fetch(
            "https://skillswap-ropt.onrender.com/api/requests/completed",
            {
                method: "GET",
                headers: {
                    "Authorization": "Bearer " + token
                }
            }
        );

        if (!response.ok) {
            throw new Error("Unable to load completed exchanges");
        }

        const exchanges = await response.json();

        container.innerHTML = "";

        if (exchanges.length === 0) {
            container.innerHTML = "<p>No completed exchanges yet.</p>";
            return;
        }

        exchanges.forEach(exchange => {

            const card = document.createElement("div");
            card.className = "skill-card";

            card.innerHTML = `
                <h3>${exchange.fullName}</h3>
                <p>Email: ${exchange.email}</p>
                <p>Status: ${exchange.status}</p>
                <p>Completed successfully!</p>
            `;

            container.appendChild(card);

        });

    } catch (error) {
        message.textContent = error.message;
    }
}

loadCompletedExchanges();
