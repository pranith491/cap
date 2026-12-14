const API = "http://localhost:8080/api";
const products = [
  ["01","Midnight Classic","2499","assets/cap-01.svg"],
  ["02","Sandstone Premium","2199","assets/cap-02.svg"],
  ["03","Forest Street","2299","assets/cap-03.svg"],
  ["04","Crimson Edge","2399","assets/cap-04.svg"],
  ["05","Cloud White","1999","assets/cap-05.svg"],
  ["06","Royal Navy","2499","assets/cap-06.svg"],
  ["07","Urban Grey","2199","assets/cap-07.svg"],
  ["08","Olive Signature","2299","assets/cap-08.svg"],
  ["09","Copper Edition","2599","assets/cap-09.svg"],
  ["10","Gold Label","2799","assets/cap-10.svg"]
];
let accountMode = "login";
const grid = document.getElementById("productGrid");
const capSelect = document.getElementById("capSelect");

products.forEach((p, index) => {
  const option = document.createElement("option");
  option.value = p[0];
  option.textContent = `${p[1]} — ₹${Number(p[2]).toLocaleString("en-IN")}`;
  capSelect.appendChild(option);
  const card = document.createElement("article");
  card.className = "product-card";
  card.innerHTML = `<img src="${p[3]}" alt="${p[1]} cap"><div class="product-info"><small>CAP / ${p[0]}</small><h3>${p[1]}</h3><div class="product-bottom"><span class="price">₹${Number(p[2]).toLocaleString("en-IN")}</span><button class="book-link" type="button" data-index="${index}">BOOK NOW ↗</button></div></div>`;
  grid.appendChild(card);
});
grid.addEventListener("click", e => {
  const btn = e.target.closest("[data-index]");
  if (!btn) return;
  capSelect.value = products[Number(btn.dataset.index)][0];
  document.getElementById("booking").scrollIntoView({behavior:"smooth"});
});

function updateSessionUI() {
  const loggedIn = Boolean(localStorage.getItem("capShopUser"));
  document.getElementById("loginLink").textContent = loggedIn ? "My account" : "Login";
  document.getElementById("logoutBtn").hidden = !loggedIn;
}
updateSessionUI();

document.getElementById("logoutBtn").addEventListener("click", () => {
  localStorage.removeItem("capShopUser");
  updateSessionUI();
  document.getElementById("accountMessage").textContent = "You have logged out.";
});

document.querySelectorAll(".tab").forEach(tab => tab.addEventListener("click", () => {
  accountMode = tab.dataset.mode;
  document.querySelectorAll(".tab").forEach(t => t.classList.toggle("active", t === tab));
  document.getElementById("nameWrap").hidden = accountMode !== "register";
  document.getElementById("accountSubmit").innerHTML = `${accountMode === "login" ? "Login" : "Create account"} <span>↗</span>`;
  document.getElementById("accountMessage").textContent = "";
}));

document.getElementById("accountForm").addEventListener("submit", async e => {
  e.preventDefault();
  const form = new FormData(e.currentTarget);
  const payload = {email:form.get("email"), password:form.get("password")};
  if (accountMode === "register") payload.name = form.get("name");
  const msg = document.getElementById("accountMessage");
  msg.textContent = "Please wait...";
  try {
    const response = await fetch(`${API}/auth/${accountMode === "login" ? "login" : "register"}`, {
      method:"POST", headers:{"Content-Type":"application/json"}, body:JSON.stringify(payload)
    });
    const data = await response.json();
    if (!response.ok) throw new Error(data.message || "Account request failed.");
    localStorage.setItem("capShopUser", JSON.stringify(data));
    msg.textContent = data.message || "Account ready.";
    updateSessionUI();
    e.currentTarget.reset();
  } catch (err) {
    msg.textContent = `${err.message} Make sure the Spring Boot backend is running.`;
  }
});

document.getElementById("bookingForm").addEventListener("submit", async e => {
  e.preventDefault();
  const user = localStorage.getItem("capShopUser");
  const msg = document.getElementById("bookingMessage");
  if (!user) {
    msg.textContent = "Please login or create an account first.";
    document.getElementById("account").scrollIntoView({behavior:"smooth"});
    return;
  }
  const selected = products.find(p => p[0] === capSelect.value);
  const form = new FormData(e.currentTarget);
  const payload = {
    customerName:form.get("customerName"), email:form.get("email"),
    productId:selected[0], productName:selected[1], quantity:Number(form.get("quantity")),
    unitPrice:Number(selected[2]), userEmail:JSON.parse(user).email
  };
  msg.textContent = "Submitting your booking...";
  try {
    const response = await fetch(`${API}/bookings`, {
      method:"POST", headers:{"Content-Type":"application/json"}, body:JSON.stringify(payload)
    });
    const data = await response.json();
    if (!response.ok) throw new Error(data.message || "Booking failed.");
    msg.textContent = `Booking successful! Booking ID: ${data.id}. Total: ₹${Number(data.totalPrice).toLocaleString("en-IN")}`;
    e.currentTarget.reset();
  } catch (err) {
    msg.textContent = `${err.message} Check that the backend and database are running.`;
  }
});
