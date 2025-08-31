# Fullstack E-Commerce

This is a fullstack e-commerce app built with **Spring Boot (Java backend)** and **HTML/CSS/JS (frontend)** + **MySQL**.  
Main features include: login, JWT authentication, HTTPS, shopping cart, and search.

---

## 🎥 Demo Video
[![Demo Video](https://img.youtube.com/vi/g6OsxnJXB2E/0.jpg)](https://www.youtube.com/watch?v=g6OsxnJXB2E)

---

## 🚀 Tech Stack
- **Backend:** Spring Boot, Java, MySQL  
- **Frontend:** HTML, CSS, JavaScript  

---

## ⚙️ Setup

### Backend
1. Import `store.sql` into MySQL.  
2. In Spring Boot, update the placeholders in `application.properties` (see [Configuration](#-configuration)).  
3. Run via **Maven** in IntelliJ.  
4. (Optional) Generate and insert your own SSL keys/certificates to enable HTTPS.  

### Frontend
1. Open the `Front/` folder in VS Code.  
2. Run with the **Live Server** plugin.  

---

## 📂 Folder Overview

### Front (Frontend)
- `index.html` – main shop page (products, cart buttons, search, modal offer)  
- `index.css` – global styling  
- `index.js` – product navigation, modal offers, search, dynamic product loading/rendering from backend
- `cartAdd.js` – cart logic (backend integration)  
- `warenkorb.html / .js / .css` – shopping cart page  
- `login.html / .js / .css` – login page & authentication UI  
- `logoutButton.js` – switches Login ↔ Logout based on JWT token, handles logout request
- `datenschutz.html` – privacy policy  
- `impressum.html` – legal notice (Impressum)  
- `ueber_uns.html` – about us page  
- `images/` – media (self-made product pictures, sketches; logos from partners used with permission; fonts from Google)  

### StoreReal (Backend)
- `account/` – user accounts  
- `product/` – product entity
- `cart/` – cart logic + service  
- `config/` – Spring Security & CORS configuration  
- `controller/` – REST endpoints (auth, cart, test), error handling  
- `repository/` – database access layer (JPA)  
- `token/` – JWT generation, validation, filters  
- `UserDetailsService/` – custom Spring Security user integration  
- `resources/` – `application.properties` (DB/SSL config → fill in your own values)  

---

## 🔍 API Testing
Download **Insomnia** and import the provided `Insomnia_Store_api_test.yaml` for a pre-setup of API testing (login, JWT verification, cart functions, cookies, etc.).

---

## 🔑 Configuration
Before running the project, open the following files and replace all `FILL_...` placeholders with your own values (database URL, username, password, SSL settings, etc.).  

No real secrets are included in this repo.  
- `application.properties`  
- `CorsConfig`  
- `TokenGenerator`  

---

## 🧪 Testing (Spring Boot)
Basic tests are included under `src/test/java/com/store/Store/` (e.g. context load, token generation).  
Feel free to extend with **MockMvc** tests for controllers.  
