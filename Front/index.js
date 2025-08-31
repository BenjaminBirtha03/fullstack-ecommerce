function navigateToProductPage(page) {
    window.location.href = page;
}

const modal = document.getElementById('offerModal');
const span = document.getElementsByClassName('close')[0];

// close Modal
span.onclick = function() {
    modal.style.display = "none";
};

window.onclick = function(event) {
    if (event.target == modal) {
        modal.style.display = "none";
    }
};






// list of offers
const offers = [
    "7% Rabatt auf alle Orangen!",
    "Kaufe 1 kg Bananen und erhalte 200g kostenlos!",
    "7% Rabatt auf alle Trauben!",
    "3,50€ Rabatt bei einem Einkauf ab 50€!",
    "5% Rabatt auf alle Erdbeeren!"
];

// Random offer
function getRandomOffer() {
    const randomIndex = Math.floor(Math.random() * offers.length);
    return offers[randomIndex];
}

// Show offer modal
window.addEventListener('load', () => {
    // Random Angebot in Text
    document.getElementById('offerText').textContent = getRandomOffer();

    // 1s delay
    setTimeout(() => {
        document.getElementById('offerModal').style.display = 'block';
    }, 1000);
});

// close offer
document.querySelector('#offerModal .close').addEventListener('click', () => {
    document.getElementById('offerModal').style.display = 'none';
});




document.addEventListener('DOMContentLoaded', () => loadProducts());

function loadProducts() {
  fetch('https://localhost:8443/cart/allProducts', { credentials: 'include' })
    .then(r => {
      if (!r.ok) throw new Error('Load failed');
      return r.json();
    })
    .then(list => renderProducts(list))
    .catch(err => console.error(err));
}

function renderProducts(list) {
  const grid = document.getElementById('productGrid');
  grid.innerHTML = list.map(p => `
    <div class="product">
      <h2>${p.name}</h2>
      <div class="image-container" onclick="navigateToProductPage('${p.name.toLowerCase()}.html')">
        <img src="${p.mainImageUrl}" class="default" alt="${p.name}">
      </div>
      <p>${Number(p.price).toFixed(2)}€ / kg</p>
      <div class="quantity-selector">
        <button class="quantity-btn" onclick="updateQuantity('decrease', this)">-</button>
        <input type="number" class="quantity-input" value="1" min="1" readonly>
        <button class="quantity-btn" onclick="updateQuantity('increase', this)">+</button>
        <span>kg</span>
      </div>
      <button class="add-to-cart-btn" onclick="addToCart('${p.idProduct}', this)">Warenkorb</button>
    </div>
  `).join('');
}

function searchItems() {
  const q = document.getElementById('searchBar').value.toLowerCase();
  [...document.querySelectorAll('#productGrid .product')].forEach(card => {
    const name = card.querySelector('h2').textContent.toLowerCase();
    card.style.display = name.includes(q) ? '' : 'none';
  });
}



function renderProducts(list) {
  const grid = document.getElementById('productGrid');
  grid.innerHTML = list.map(p => `
    <div class="product">
      <h2>${p.name}</h2>
      <div class="image-container" onclick="navigateToProductPage('${p.name.toLowerCase()}.html')">
        <img src="${p.mainImageUrl}" class="default" alt="${p.name}">
        <img src="${p.manufacturerImageUrl}" class="hover" alt="${p.name} Hersteller">
      </div>
      <p>${Number(p.price).toFixed(2)}€ / kg</p>
      <div class="quantity-selector">
        <button class="quantity-btn" onclick="updateQuantity('decrease', this)">-</button>
        <input type="number" class="quantity-input" value="1" min="1" readonly>
        <button class="quantity-btn" onclick="updateQuantity('increase', this)">+</button>
        <span>kg</span>
      </div>
      <button class="add-to-cart-btn" onclick="addToCart('${p.idProduct}', this)">Warenkorb</button>
    </div>
  `).join('');
}