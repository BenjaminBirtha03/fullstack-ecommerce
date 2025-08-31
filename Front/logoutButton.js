//if (logged in) Login turns to Logout //Token valid
document.addEventListener("DOMContentLoaded", () => {
  fetch("https://localhost:8443/api/test/verify-token", {
    credentials: "include"
  })
  .then(r => r.ok ? r.text() : Promise.reject("Invalid"))
  .then(txt => {
    // Valid cookie - show logout
    const btns = document.querySelector(".top-right-buttons");
    btns.innerHTML = `
      <a href="warenkorb.html" class="button"><i class="fa-solid fa-cart-shopping"></i> Warenkorb</a>
      <a href="#" id="logoutBtn" class="button"><i class="fa-solid fa-users"></i> Logout</a>
    `;
    document.getElementById("logoutBtn").addEventListener("click", e => {
      e.preventDefault();
      fetch("https://localhost:8443/api/logout", {
        method: "POST",
        credentials: "include"
      }).then(() => location.reload());
    });
  })
  .catch(() => {
    // No/invalid token - show login
    document.querySelector(".top-right-buttons").innerHTML = `
      <a href="warenkorb.html" class="button"><i class="fa-solid fa-cart-shopping"></i> Warenkorb</a>
      <a href="login.html" class="button"><i class="fa-solid fa-users"></i> Login</a>
    `;
  });
});
