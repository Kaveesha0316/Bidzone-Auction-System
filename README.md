# 🧾 Bidzone – Distributed Online Auction System

Bidzone is a distributed online auction system built using **Jakarta EE (Java EE)** technologies, including **Stateless & Singleton EJBs**, **JMS**, and **WebSocket**, to support **real-time bidding**, **auto-bidding**, and **scalable performance**.

## 🖥️ Screenshots

### 🏠 Home Page
![Home Page](https://github.com/Kaveesha0316/Bidzone-Auction-System/blob/main/core/src/main/resources/Image/Screenshot%202025-08-01%20134320.png)

### 📦 Auction Page
![Auction Page](https://github.com/Kaveesha0316/Bidzone-Auction-System/blob/main/core/src/main/resources/Image/Screenshot%202025-08-01%20135251.png)

## 📌 Features

- 🔐 User authentication and session management
- 📢 Real-time bid broadcasting via WebSocket
- 🤖 Auto-bidding using configurable max bids
- 📦 Stateless EJBs for scalable business logic
- 📬 Asynchronous bid processing via JMS (Payara in-built)
- 🧠 Singleton EJB for centralized product and user data storage

## 🏗️ Technologies Used

- Jakarta EE (EJB, JMS)
- WebSocket (for real-time UI updates)
- Payara Server
- JSP & JSTL (for UI)
- Java Collections (for in-memory data)

## 🚀 Getting Started

1. Clone the repository:
   ```bash
   git clone https://github.com/Kaveesha0316/Bidzone-Auction-System.git

2. Deploy the EAR project on Payara Server.

3. Access via: http://localhost:8080/Bidzone

