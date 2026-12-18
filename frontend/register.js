
const registerForm = document.getElementById("registerForm");
const message = document.getElementById("message");

const API_URL = "https://skillswap-ropt.onrender.com/api/auth/register";

registerForm.addEventListener("submit", async function(event) {

    event.preventDefault();

    const userData = {
        fullName: document.getElementById("fullName").value,
        email: document.getElementById("email").value,
        password: document.getElementById("password").value,
        collegeName: document.getElementById("collegeName").value,
        department: document.getElementById("department").value,
        yearOfStudy: Number(document.getElementById("yearOfStudy").value)
    };

    try {

        const response = await fetch(API_URL, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(userData)
        });

        const result = await response.text();

        if (response.ok) {
            message.textContent = "Registration successful! Redirecting to login...";
            message.style.color = "green";

            setTimeout(() => {
                window.location.href = "login.html";
            }, 1500);

        } else {
            message.textContent = result || "Registration failed!";
            message.style.color = "red";
        }

    } catch (error) {
        message.textContent = "Unable to connect to server!";
        message.style.color = "red";
    }

});
