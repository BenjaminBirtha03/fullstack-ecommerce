document.addEventListener("DOMContentLoaded", function() {
    // load Cart
    loadCartItems();
});

function loadCartItems() {
    fetch('https://localhost:8443/cart/items', {
        method: 'POST',
        credentials: 'include', // Cookies (JWT) are sent along
        headers: {
            'Content-Type': 'application/json'
        }
    })
    .then(response => {
        if (response.ok) {
            return response.json();
        } else {
            throw new Error('Failed to load cart items.');
        }
    })
    .then(data => {
        displayCartItems(data);
    })
    .catch(error => {
        console.error('Error:', error);
    });
}

function displayCartItems(cartItems) {
  const tbody = document.getElementById('cartItems');
  tbody.innerHTML = '';
  let total = 0;

  if (!cartItems || cartItems.length === 0) {
    tbody.innerHTML = `<tr><td colspan="5">Dein Warenkorb ist leer.</td></tr>`;
    document.getElementById('cartTotal').textContent = '';
    return;
  }

  cartItems.forEach(item => {
    const unit = Number(item.productPrice);
    const qty  = Number(item.quantity);
    const line = unit * qty;
    total += line;

    const tr = document.createElement('tr');
    tr.innerHTML = `
      <td><img src="${item.mainImageUrl}" alt="${item.productName}"></td>
      <td>${item.productName}</td>
      <td>${qty}</td>
      <td>${unit.toFixed(2)} €</td>
      <td>${line.toFixed(2)} €</td>
    `;
    tbody.appendChild(tr);
  });

  document.getElementById('cartTotal').textContent = `Gesamt: ${total.toFixed(2)} €`;
}

function clearCart() {
  fetch('https://localhost:8443/cart/clear', {
    method: 'POST',
    credentials: 'include'
  })
  .then(r => r.text())
  .then(() => loadCartItems());
}
