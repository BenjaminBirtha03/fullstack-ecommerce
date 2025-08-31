document.getElementById("registerForm").addEventListener("submit", async function (event) {
    event.preventDefault();

    const name = document.getElementById("registerName").value;
    const password = document.getElementById("registerPassword").value;

    try {
        const response = await fetch("https://localhost:8443/api/register", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({ name, password }),
             credentials: 'include'
        });

        if (response.status === 201) {
            document.getElementById("message").className = "success";
            document.getElementById("message").innerText = "Registrierung erfolgreich.";
        } else if (response.status === 409) {
            document.getElementById("message").className = "error";
            document.getElementById("message").innerText = "Benutzername bereits vergeben.";
        } else {
            const text = await response.text();
            document.getElementById("messagereg").className = "error";
            document.getElementById("messagereg").innerText = text;
        } 
    } catch (error) {
        console.error("Fehler:", error);
        document.getElementById("message").innerText = "Ein Fehler ist aufgetreten.";
    }
});

document.getElementById("loginForm").addEventListener("submit", async function (event) {
    event.preventDefault();

    const name = document.getElementById("loginName").value;
    const password = document.getElementById("loginPassword").value;

    try {
        const response = await fetch("https://localhost:8443/api/login", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({ name, password }),
            credentials: 'include'
        });

        if (response.ok) {
            document.getElementById("messagereg").className = "success";
            document.getElementById("messagereg").innerText = "Login erfolgreich.";
            window.location.href = "index.html";
        } else {
            const text = await response.text();
            document.getElementById("messagereg").className = "error";
            document.getElementById("messagereg").innerText = text;
        }
    } catch (error) {
        console.error("Fehler:", error);
        document.getElementById("messagereg").innerText = "Ein Fehler ist aufgetreten.";
    }
});