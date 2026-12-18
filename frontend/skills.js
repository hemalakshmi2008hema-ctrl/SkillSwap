const token = localStorage.getItem("token");

if (!token) {
    window.location.replace("login.html");
}

// Common API function
async function apiRequest(url, method = "GET", body = null) {

    const options = {
        method: method,
        headers: {
            "Authorization": "Bearer " + token,
            "Content-Type": "application/json"
        }
    };

    if (body !== null) {
        options.body = JSON.stringify(body);
    }

    const response = await fetch(url, options);

    if (!response.ok) {
        const errorText = await response.text();
        throw new Error(errorText || "Request failed");
    }

    const text = await response.text();

    return text ? JSON.parse(text) : null;
}


// Display messages
function showMessage(message) {
    document.getElementById("message").textContent = message;
}


// Show one operation section
function showSection(sectionId) {

    document.querySelectorAll(".operation-section").forEach(section => {
        section.style.display = "none";
    });

    document.getElementById(sectionId).style.display = "block";

    showMessage("");

    if (sectionId === "teachingSection") {
        loadTeachingOptions();
    }

    if (sectionId === "learningSection") {
        loadLearningOptions();
    }

    if (sectionId === "getTeachingSection") {
        loadTeachingSkills();
    }

    if (sectionId === "getLearningSection") {
        loadLearningSkills();
    }
}


// Display all available skills
async function loadAvailableSkills() {

    try {
        const skills = await apiRequest(
            "https://skillswap-ropt.onrender.com/api/skills"
        );

        const container = document.getElementById("availableSkills");

        container.innerHTML = "";

        if (skills.length === 0) {
            container.textContent = "No skills available.";
            return;
        }

        skills.forEach(skill => {
            const span = document.createElement("span");

            span.className = "skill-tag";
            span.textContent = skill.skillName;

            container.appendChild(span);
        });

    } catch (error) {
        showMessage(error.message);
    }
}


// 1. Add a new skill
async function addSkill() {

    const skillName = document.getElementById("newSkill").value.trim();

    if (!skillName) {
        showMessage("Please enter a skill name.");
        return;
    }

    try {
        await apiRequest(
            "https://skillswap-ropt.onrender.com/api/skills",
            "POST",
            { skillName: skillName }
        );

        document.getElementById("newSkill").value = "";

        showMessage("Skill added successfully!");

        loadAvailableSkills();

    } catch (error) {
        showMessage(error.message);
    }
}


// Create skill checkboxes
function displaySkillOptions(containerId, skills, selectedSkills) {

    const container = document.getElementById(containerId);

    container.innerHTML = "";

    const selectedIds = new Set(
        selectedSkills.map(skill => skill.id)
    );

    skills.forEach(skill => {

        const label = document.createElement("label");
        label.className = "skill-option";

        const checkbox = document.createElement("input");

        checkbox.type = "checkbox";
        checkbox.value = skill.id;
        checkbox.checked = selectedIds.has(skill.id);

        label.appendChild(checkbox);
        label.appendChild(
            document.createTextNode(skill.skillName)
        );

        container.appendChild(label);
    });
}


// 2. Load teaching skill options
async function loadTeachingOptions() {

    try {
        const skills = await apiRequest(
            "https://skillswap-ropt.onrender.com/api/skills"
        );

        const selected = await apiRequest(
            "https://skillswap-ropt.onrender.com/api/skills/teaching"
        );

        displaySkillOptions("teachingOptions", skills, selected);

    } catch (error) {
        showMessage(error.message);
    }
}


// 3. Load learning skill options
async function loadLearningOptions() {

    try {
        const skills = await apiRequest(
            "https://skillswap-ropt.onrender.com/api/skills"
        );

        const selected = await apiRequest(
            "https://skillswap-ropt.onrender.com/api/skills/learning"
        );

        displaySkillOptions("learningOptions", skills, selected);

    } catch (error) {
        showMessage(error.message);
    }
}


// Get selected checkbox IDs
function getSelectedIds(containerId) {

    const checkboxes = document.querySelectorAll(
        "#" + containerId + " input:checked"
    );

    return Array.from(checkboxes).map(
        checkbox => Number(checkbox.value)
    );
}


// Save teaching skills
async function saveTeachingSkills() {

    try {
        const skillIds = getSelectedIds("teachingOptions");

        await apiRequest(
            "https://skillswap-ropt.onrender.com/api/skills/teaching",
            "PUT",
            { skillIds: skillIds }
        );

        showMessage("Teaching skills saved successfully!");

    } catch (error) {
        showMessage(error.message);
    }
}


// Save learning skills
async function saveLearningSkills() {

    try {
        const skillIds = getSelectedIds("learningOptions");

        await apiRequest(
            "https://skillswap-ropt.onrender.com/api/skills/learning",
            "PUT",
            { skillIds: skillIds }
        );

        showMessage("Learning skills saved successfully!");

    } catch (error) {
        showMessage(error.message);
    }
}


// 4. Get my teaching skills
async function loadTeachingSkills() {

    try {
        const skills = await apiRequest(
            "https://skillswap-ropt.onrender.com/api/skills/teaching"
        );

        displayMySkills("myTeachingSkills", skills);

    } catch (error) {
        showMessage(error.message);
    }
}


// 5. Get my learning skills
async function loadLearningSkills() {

    try {
        const skills = await apiRequest(
            "https://skillswap-ropt.onrender.com/api/skills/learning"
        );

        displayMySkills("myLearningSkills", skills);

    } catch (error) {
        showMessage(error.message);
    }
}


// Display selected skills
function displayMySkills(containerId, skills) {

    const container = document.getElementById(containerId);

    container.innerHTML = "";

    if (skills.length === 0) {
        container.textContent = "No skills selected yet.";
        return;
    }

    skills.forEach(skill => {

        const span = document.createElement("span");

        span.className = "skill-tag";
        span.textContent = skill.skillName;

        container.appendChild(span);
    });
}


// Load catalogue when page opens
if (token) {
    loadAvailableSkills();
}