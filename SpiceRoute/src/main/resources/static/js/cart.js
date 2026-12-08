
let cart = [];

function orderFood(name, price) {
    let existingItem = cart.find(item => item.name === name);

    if (existingItem) {
        existingItem.quantity++;
    } else {
        cart.push({
            name: name,
            price: price,
            quantity: 1
        });
    }

    updateCart();
    alert(name + " added to cart!");
}

function updateCart() {
    let count = cart.reduce((total, item) => total + item.quantity, 0);

    let cartCount = document.getElementById("cartCount");

    if (cartCount) {
        cartCount.innerText = count;
    }

    let cartItems = document.getElementById("cartItems");
    let totalPrice = document.getElementById("totalPrice");

    if (cartItems) {
        cartItems.innerHTML = "";

        if (cart.length === 0) {
            cartItems.innerHTML =
                '<p class="text-secondary text-center">Your cart is empty. Add some delicious food!</p>';
        }

        cart.forEach((item, index) => {
            cartItems.innerHTML += `
                <div class="d-flex justify-content-between align-items-center border-bottom py-3">
                    <div>
                        <h6>${item.name}</h6>
                        <small>₹${item.price} × ${item.quantity}</small>
                    </div>
                    <div>
                        <button onclick="changeQuantity(${index}, -1)">−</button>
                        ${item.quantity}
                        <button onclick="changeQuantity(${index}, 1)">+</button>
                    </div>
                </div>
            `;
        });
    }

    if (totalPrice) {
        totalPrice.innerText = cart.reduce(
            (total, item) => total + item.price * item.quantity, 0
        );
    }
}

function changeQuantity(index, amount) {
    cart[index].quantity += amount;

    if (cart[index].quantity <= 0) {
        cart.splice(index, 1);
    }

    updateCart();
}

function checkout() {
    if (cart.length === 0) {
        alert("Please add food items to your cart first!");
        return;
    }

    sessionStorage.setItem("spiceCart", JSON.stringify(cart));

    window.location.href = "/checkout";
}

updateCart();
