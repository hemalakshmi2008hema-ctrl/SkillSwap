
const token = localStorage.getItem("token");

// Check whether user is logged in
if (!token) {
    window.location.href = "login.html";
}

async function loadProfile() {

    try {
        const response = await fetch("https://skillswap-ropt.onrender.com/api/profile", {
            method: "GET",
            headers: {
                "Authorization": "Bearer " + token
            }
        });

        if (!response.ok) {
            throw new Error("Unable to load profile");
        }

        const data = await response.json();

        document.getElementById("fullName").textContent =
            "Name: " + data.fullName;

        document.getElementById("email").textContent =
            "Email: " + data.email;

        document.getElementById("collegeName").textContent =
            "College: " + data.collegeName;

        document.getElementById("department").textContent =
            "Department: " + data.department;

        document.getElementById("yearOfStudy").textContent =
            "Year of Study: " + data.yearOfStudy;

    } catch (error) {
        alert(error.message);
    }
}

loadProfile();
