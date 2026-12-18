
function openPage(page) {
    window.location.href = page;
}

function logout() {
    localStorage.removeItem("token");
    localStorage.removeItem("userId");
    localStorage.removeItem("email");

    window.location.replace("login.html");
}
