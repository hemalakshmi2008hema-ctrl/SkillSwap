
const token = localStorage.getItem("token");

if (!token) {
    window.location.replace("login.html");
}

async function loadMatches() {

    const container = document.getElementById("matchesContainer");
    const message = document.getElementById("message");

    try {

        const response = await fetch("https://skillswap-ropt.onrender.com/api/matches", {
            method: "GET",
            headers: {
                "Authorization": "Bearer " + token
            }
        });

        if (!response.ok) {
            throw new Error("Unable to load matches");
        }

        const matches = await response.json();

        container.innerHTML = "";

        if (matches.length === 0) {
            container.innerHTML = "<p>No matching students found.</p>";
            return;
        }

        matches.forEach(student => {

            const card = document.createElement("div");
            card.className = "skill-card";

            
            card.innerHTML = `
                <h3>${student.fullName}</h3>
                <p>${student.email}</p>

                <h3>Can Teach</h3>
                <p>${student.theyCanTeach.join(", ")}</p>

                <h3>Wants to Learn</h3>
                <p>${student.theyWantToLearn.join(", ")}</p>

                <button onclick="sendRequest(${student.userId})">
                    Send Request
                </button>
            `;


            container.appendChild(card);

        });

    } catch (error) {
        message.textContent = error.message;
    }
}


async function sendRequest(receiverId) {

    const message = document.getElementById("message");

    try {

        const response = await fetch("https://skillswap-ropt.onrender.com/api/requests", {
            method: "POST",
            headers: {
                "Authorization": "Bearer " + token,
                "Content-Type": "application/json"
            },
            body: JSON.stringify({
                receiverId: receiverId
            })
        });

        if (!response.ok) {
            const errorText = await response.text();
            throw new Error(errorText || "Unable to send request");
        }

        message.textContent = "Exchange request sent successfully!";

    } catch (error) {
        message.textContent = error.message;
    }
}

loadMatches();
