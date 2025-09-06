# EasyShop 🛒

EasyShop is a simple e-commerce Android application built with **Kotlin**, **Firebase**, and **M-PESA Daraja API**.  
It demonstrates how to integrate real-time backend services and mobile payments into a modern Android app.

---

## 🚀 Features
- 🔐 User Authentication (Firebase Auth)
- 🗄️ Realtime Database for products, categories, and orders
- 📦 Add to Cart & Checkout flow
- 💳 Payments via **M-PESA STK Push** (Daraja API)
- 📱 Clean UI built with **Android Studio + Material Design**

---

## 🛠️ Tech Stack
- **Kotlin**
- **Firebase Authentication & Realtime Database**
- **M-PESA Daraja API** (STK Push integration)
- **Gradle (Kotlin DSL)**

---

## ⚙️ Setup Instructions

1. Clone the repository:
   ```bash
   git clone git@github.com:YOUR_USERNAME/easyshop.git
   cd easyshop
Open the project in Android Studio.

Add your Firebase configuration:

Download google-services.json from your Firebase project.

Place it inside the app/ folder.

Configure your M-PESA Daraja API credentials in the code:

kotlin
Copy code
val apiKeys = ApiKeys(
    consumerKey = "YOUR_CONSUMER_KEY",
    consumerSecret = "YOUR_CONSUMER_SECRET",
    shortCode = "YOUR_SHORTCODE",
    passKey = "YOUR_PASSKEY"
)
Build and run the app 🚀

# Secrets
ApiKeys.kt
