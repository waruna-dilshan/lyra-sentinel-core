# 🛡️ Lyra Sentinel Core
 
![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-backend-6DB33F)
![MySQL](https://img.shields.io/badge/MySQL-database-4479A1)
![Status](https://img.shields.io/badge/status-in%20development-yellow)
 
A modular core banking backend built with **Spring Boot**, focused on transactional integrity, idempotent transfers, risk screening and observability.
 
> 🚧 **Status:** Under active development. Features and APIs may change.
 
## 📑 Contents
 
- [Overview](#-overview)
- [Features](#-features)
- [Tech Stack](#️-tech-stack)
- [Architecture](#️-architecture)
- [Getting Started](#-getting-started)
- [Authentication](#-authentication)
- [API Reference](#-api-reference)
- [Error Handling](#️-error-handling)
- [Roadmap](#️-roadmap)
- [Author](#-author)
 
## 📖 Overview
 
Moving money is more than updating two balances. A banking backend has to cope with retried requests, concurrent updates, suspicious activity and clear failure reporting. Lyra Sentinel Core is a project that explores these problems with a layered Spring Boot design.
 
## ✨ Features
 
- **Account management:** Create and retrieve accounts with daily transfer limits and account status.
- **Fund transfers:** Atomic, service-layer transfers between accounts.
- **Idempotency:** A unique `idempotencyKey` prevents duplicate transfers.
- **Risk engine:** Screens transactions and blocks policy violations.
- **Concurrency handling:** Optimistic locking conflicts return `409 Conflict`.
- **Validation:** Jakarta Validation on request DTOs.
- **Error handling:** Centralized JSON responses via `@RestControllerAdvice`.
- **Observability:** A Spring AOP aspect logs service execution time and failures.
- **API security:** Stateless `X-API-KEY` authentication.
 
## 🛠️ Tech Stack
 
| Area | Technology |
| :--- | :--- |
| Language | Java 21 |
| Framework | Spring Boot (Web, Data JPA, Security, Validation, AOP) |
| Database | MySQL (Hibernate) |
| Build | Maven |
| API testing | Postman |
 
## 🏗️ Architecture
 
```text
API Client
    │
    ▼
API Key Filter
    │
    ▼
REST Controllers
    │
    ▼
Service Layer ──► Risk Engine
    │         └─► Audit Service
    ▼
JPA Repositories
    │
    ▼
MySQL
```
 
### Project structure
 
```text
src/main/java/com/lyraintelligence/sentinel/
├── aspect/        # Performance and execution logging
├── config/        # Security configuration and API key filter
├── controller/    # REST controllers
├── domain/        # Entities and enums
├── dto/           # Request and response records
├── exception/     # Custom exceptions and global handler
├── repository/    # Spring Data JPA repositories
└── service/       # Business logic, risk engine, audit
```
 
## 🚀 Getting Started
 
**Prerequisites:** Java 21, Maven, MySQL Server
 
```bash
git clone <your-repo-url>
cd lyra-sentinel-core
```
 
Set these environment variables (or the matching entries in `application.yaml`):
 
| Variable | Purpose |
| --- | --- |
| `DB_USERNAME` | Database user (default: `root`) |
| `DB_PASSWORD` | Database password |
| `SENTINEL_SECURITY_API_KEY` | API key (`sentinel.security.api-key`) |
 
```bash
mvn spring-boot:run
```
 
The server runs at `http://localhost:8080` and uses the `lyra_sentinel` database.
 
## 🔐 Authentication
 
Protected endpoints require this header:
 
```http
X-API-KEY: your-api-key
```
 
A missing or invalid key returns `401 Unauthorized`.
 
## 📡 API Reference
 
| Method | Endpoint | Description |
| --- | --- | --- |
| `POST` | `/api/v1/accounts` | Create an account |
| `GET` | `/api/v1/accounts/{accountNumber}` | Get account details |
| `POST` | `/api/v1/transactions/transfer` | Transfer funds |
 
### Create an account
 
```bash
curl -X POST http://localhost:8080/api/v1/accounts \
  -H "Content-Type: application/json" \
  -H "X-API-KEY: your-api-key" \
  -d '{"accountNumber":"ACC-1003","ownerName":"Nimal Silva","initialBalance":50000.00,"dailyLimit":75000.00}'
```
 
Response (`201 Created`):
 
```json
{
  "accountNumber": "ACC-1003",
  "ownerName": "Nimal Silva",
  "balance": 50000.00,
  "dailyLimit": 75000.00,
  "status": "ACTIVE"
}
```
 
### Get account details
 
```bash
curl http://localhost:8080/api/v1/accounts/ACC-1003 \
  -H "X-API-KEY: your-api-key"
```
 
### Transfer funds
 
```bash
curl -X POST http://localhost:8080/api/v1/transactions/transfer \
  -H "Content-Type: application/json" \
  -H "X-API-KEY: your-api-key" \
  -d '{"sourceAccountNumber":"ACC-1001","targetAccountNumber":"ACC-1002","amount":1000.00,"idempotencyKey":"KEY-001"}'
```
 
## ⚠️ Error Handling
 
Errors handled by the global exception handler share this shape:
 
```json
{
  "timestamp": "<date-time>",
  "status": 404,
  "error": "Not Found",
  "message": "<details>"
}
```
 
A transfer blocked by the risk engine also includes its risk score:
 
```json
{
  "timestamp": "<date-time>",
  "status": 403,
  "error": "TRANSACTION_BLOCKED",
  "riskScore": "<score>",
  "message": "<reason>"
}
```
 
| Code | Meaning |
| --- | --- |
| `400` | Invalid request or illegal operation |
| `401` | Missing or invalid API key |
| `403` | Blocked by the risk engine |
| `404` | Account not found |
| `409` | Duplicate key or concurrent modification |
 
## 🗺️ Roadmap
 
- [ ] Transaction history endpoint
- [ ] Load the API key only from environment variables
- [ ] Unit and integration tests (JUnit 5, Mockito)
- [ ] JWT authentication and role-based access control
 
## 👨‍💻 Author
 
**Waruna Dilshan** — Lyra Intelligence
 
