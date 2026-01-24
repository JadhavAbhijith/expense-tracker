# Expense Tracker – Backend (Spring Boot)

A full-featured **Expense Tracker Backend API** built using **Spring Boot**, designed to support a modern finance tracking application with **Dashboard, History, Reports, AI interaction** and **User Management**.

> ⚠️ **Note:**  
> This repository contains **BACKEND ONLY** implementation.  
> Frontend will consume these APIs.

---

## 🚀 Tech Stack

- **Java 24**
- **Spring Boot 4**
- **Spring Data JPA (Hibernate)**
- **MySQL**
- **JWT Authentication**
- **Maven**
- **REST APIs**
- **Postman (API testing)**

---

## 🧩 Modules Implemented

### 🔐 Authentication Module
- Manual user registration & login
- Google Sign-In integration
- JWT token generation
- Secure user-specific data access

---

### 🏠 Dashboard Module
User-specific dashboard with real-time insights:

- Monthly budget setup
- Total spent, remaining balance
- Weekly spending trend graph
- Category-wise analytics
- Soft delete for transactions
- CSV export support
- Pagination for transactions

---

### 📜 History Module
Complete transaction history with advanced features:

- Month & year filtering
- Cursor-based infinite scroll
- Search by transaction title
- Category-wise breakdown
- Weekly trend API
- CSV export for history
- Optimized DB indexing
- Offline-first sync support (API ready)

---

### 📊 Reports Module
Advanced financial reports & insights:

- AI-generated financial summary (API ready)
- Spending by category (circular chart data)
- Balance forecast graph (weekly)
- Spending habit comparison with last month
- Percentage rise / decline indicators

---

### 🤖 AI Interaction Module
- Dedicated API layer for AI interaction
- Chat-based financial insights (frontend-ready)
- Can be extended to Gemini / OpenAI easily

---

### 👤 Profile Module
- User profile retrieval
- Currency preference support (USD, INR, EUR, etc.)
- Currency conversion service
- Profile image upload

---

## 🗄️ Database Design

- **Users**
- **Transactions** (linked to users)
- **Budgets**
- Soft delete enabled
- Indexed queries for fast history load

---

## 🔑 Security Features

- JWT-based authentication
- User-specific access control
- No cross-user data access
- Secure API design

---

## 📮 API Testing

All APIs are tested using **Postman**.

## Typical base URL:
http://localhost:8080/api

## Example endpoints:
POST /auth/register

POST /auth/login

GET /dashboard

POST /dashboard/budget

GET /history

GET /reports

---

## 🛠️ Build & Run

### Prerequisites
- Java 17+
- Maven
- MySQL


### Run locally
mvn clean package

java -jar target/BackendTracker-0.0.1-SNAPSHOT.jar


# ☁️ Deployment Ready
1. GitHub repository connected
2. Railway / Render / AWS ready
3. Environment-based configuration supported


# 📌 Project Highlights
1. Clean layered architecture
2. Modular design
3. Scalable & production-ready backend
4. Frontend-agnostic API design
