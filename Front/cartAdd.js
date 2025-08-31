document.addEventListener('DOMContentLoaded', function() {
function updateQuantity(action, element) {
    const input = element.parentElement.querySelector('.quantity-input');
    let currentValue = parseInt(input.value, 10);

    if (action === 'increase') {
        currentValue++;
    } else if (action === 'decrease' && currentValue > 1) {
        currentValue--;
    }

    input.value = currentValue;
}



function addToCart(productId, button) {
// Find the nearest input field in the DOM ✅
const quantity = button.parentElement.querySelector('.quantity-input').value;

fetch('https://localhost:8443/cart/add', {
    method: 'POST',
    headers: {
        'Content-Type': 'application/json'
    },
    credentials: 'include', // Send cookies with request
    body: JSON.stringify({
        idproduct: productId,
        quantity: quantity
    })
})
.then(response => {
    if (response.status === 403) {
        alert("You are not logged in. Please log in first.");
        // Optional, redirect to login page??
    } else if (response.ok) {
        return response.text();
    } else {
        throw new Error('Failed to add item to cart.');
    }
})
.then(data => {
    alert(data);  // "Item added to cart"
})
.catch(error => {
    console.error('Error:', error);
    alert("An error occurred while adding the item to the cart.");
});
}

// Globally expose the functions
window.updateQuantity = updateQuantity;
window.addToCart = addToCart;
});