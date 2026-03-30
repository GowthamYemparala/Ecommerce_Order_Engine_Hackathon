# Ecommerce Order Engine (Advanced Version)

## 📌 Project Overview

This project is an advanced **Ecommerce Order Processing System** developed using Java.
It simulates a real-world shopping workflow including product management, cart operations, order placement, fraud detection, payment processing, coupon application, and event handling.

The system is menu-driven and runs on the console.

---

## ⚙️ Features Implemented

### 🛍️ Product Management

* Add new products
* View all available products
* Detect low stock items

### 🛒 Cart Management

* Add items to cart
* View cart details
* Clear cart

### 📦 Order Management

* Place order from cart
* View all orders
* Cancel order

### 💳 Payment System

* Simulated payment processing
* Handles success/failure scenarios

### 🎟️ Coupon System

* Apply discount coupons
* Dynamic price calculation

### 🚨 Fraud Detection

* Checks whether a user is fraudulent

### 📊 Logging System

* Tracks system events and actions

### ⚡ Event Handling

* Event queue processing
* Handles events like:

  * ORDER_CREATED
  * PAYMENT_SUCCESS

---

## 🧠 Design Approach

The project follows a **layered architecture**:

### 🔹 Model Layer

* Product
* Cart
* Order

### 🔹 Service Layer

* ProductService → manages products
* CartService → manages cart operations
* OrderService → handles order lifecycle
* PaymentService → simulates payments
* CouponService → applies discounts
* FraudService → detects fraud users
* EventService → processes events
* LogService → tracks logs

### 🔹 Main Layer

* Menu-driven UI using `Main.java`

---

## 📌 Assumptions

* All data is stored in memory (no database)
* Payment success is simulated
* Single-user interaction via console
* Coupon logic is predefined
* Fraud detection is rule-based

---

## ▶️ How to Run the Project

1. Clone the repository:
   git clone <your-repo-url>

2. Open in any Java IDE (IntelliJ / Eclipse)

3. Run Main.java

4. Use menu options:

Example:
1 → Add Product
3 → Add to Cart
5 → Place Order

---

## 📊 Sample Execution

========= MENU =========
1 Add Product
2 View Products
3 Add to Cart
...

Example Flow:

* Add Product → 1 101 Laptop 5 50000
* Add to Cart → 3 1 101 2
* Place Order → 5 1 NONE

Output:
Order Placed Successfully
OR
Rollback: Payment Failed

---

## 🚀 Technologies Used

* Java
* OOP Concepts
* Collections Framework
* Exception Handling

---

## 🔥 Key Highlights

* Modular and scalable design
* Real-world ecommerce simulation
* Includes advanced concepts:

  * Fraud detection
  * Event-driven processing
  * Logging system

---

## 👨‍💻 Author

GitHub: https://github.com/GowthamYemparala
