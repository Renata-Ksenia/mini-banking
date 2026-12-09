# 🏦 Mini Banking API

A RESTful banking application built with **Java 21** and **Spring Boot 4**. 
This project demonstrates core backend development skills, including secure money transfers with transactional integrity, global exception handling, and containerization.

## 🚀 Technologies Used

*   **Backend:** Java 21, Spring Boot 4 (Web, Data JPA, Validation)
*   **Database:** PostgreSQL 15
*   **Build Tool:** Maven
*   **Testing:** JUnit 5, Mockito
*   **DevOps:** Docker, Docker Compose
*   **Utilities:** Lombok

## ✨ Key Features

*   **User Management:** Register new users.
*   **Account Management:** Open bank accounts linked to users. Generate unique account numbers.
*   **Money Transfers:** Transfer funds between accounts with a strict check for sufficient balance.
*   **Concurrency Control:** Utilizes Pessimistic Locking (`@Lock(PESSIMISTIC_WRITE)`) to prevent race conditions during simultaneous transfers.
*   **Transaction History:** View a log of all incoming and outgoing transfers for a specific account.
*   **Global Error Handling:** Returns standardized JSON error responses (e.g., `400 Bad Request`, `404 Not Found`) using `@RestControllerAdvice`.
*   **Interactive UI:** A simple, responsive frontend built with HTML/CSS/JS (available at `http://localhost:8080`).

## 🛠️ How to Run Locally

The easiest way to run this project is using Docker Compose. It will automatically set up the PostgreSQL database and build the Spring Boot application.

### Prerequisites
*   [Docker](https://www.docker.com/products/docker-desktop/) installed and running.

### Steps
1. Clone the repository:
   ```bash
   git clone https://github.com/YOUR_USERNAME/mini-banking.git
   cd mini-banking