
const token = localStorage.getItem("token");

if (!token) {
    window.location.replace("login.html");
}

async function apiRequest(url, method = "GET") {

    const response = await fetch(url, {
        method: method,
        headers: {
            "Authorization": "Bearer " + token
        }
    });

    if (!response.ok) {
        throw new Error("Request failed: " + response.status);
    }

    return await response.json();
}


// Load received requests
async function loadReceivedRequests() {

    const container = document.getElementById("receivedRequests");

    try {

        const requests = await apiRequest(
            "https://skillswap-ropt.onrender.com/api/requests/received"
        );

        container.innerHTML = "";

        if (requests.length === 0) {
            container.textContent = "No received requests.";
            return;
        }

        requests.forEach(request => {

            const card = document.createElement("div");
            card.className = "skill-card";

            card.innerHTML = `
                <h3>${request.fullName}</h3>
                <p>${request.email}</p>
                <p>Status: ${request.status}</p>
            `;

            if (request.status === "PENDING") {

                const acceptButton = document.createElement("button");
                acceptButton.textContent = "Accept";
                acceptButton.onclick = () => updateRequest(request.requestId, "accept");

                const rejectButton = document.createElement("button");
                rejectButton.textContent = "Reject";
                rejectButton.onclick = () => updateRequest(request.requestId, "reject");

                card.appendChild(acceptButton);
                card.appendChild(rejectButton);
            }

            container.appendChild(card);

        });

    } catch (error) {
        container.textContent = error.message;
    }
}


// Load sent requests
async function loadSentRequests() {

    const container = document.getElementById("sentRequests");

    try {

        const requests = await apiRequest(
            "https://skillswap-ropt.onrender.com/api/requests/sent"
        );

        container.innerHTML = "";

        if (requests.length === 0) {
            container.textContent = "No sent requests.";
            return;
        }

        requests.forEach(request => {

            const card = document.createElement("div");
            card.className = "skill-card";

            card.innerHTML = `
                <h3>${request.fullName}</h3>
                <p>${request.email}</p>
                <p>Status: ${request.status}</p>
            `;

            if (request.status === "PENDING") {

                const cancelButton = document.createElement("button");
                cancelButton.textContent = "Cancel Request";
                cancelButton.onclick = () => updateRequest(request.requestId, "cancel");

                card.appendChild(cancelButton);
            }

            container.appendChild(card);

        });

    } catch (error) {
        container.textContent = error.message;
    }
}


// Accept, reject or cancel a request
async function updateRequest(requestId, action) {

    const message = document.getElementById("message");

    try {

        await apiRequest(
            `https://skillswap-ropt.onrender.com/api/requests/${requestId}/${action}`,
            "PUT"
        );

        message.textContent = "Request " + action + "ed successfully!";

        loadReceivedRequests();
        loadSentRequests();

    } catch (error) {
        message.textContent = error.message;
    }
}


// Initial loading
loadReceivedRequests();
loadSentRequests();
