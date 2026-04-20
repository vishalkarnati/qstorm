# 📌 Application Form Queue System

A Spring Boot backend application that handles high-traffic form submissions using a custom in-memory queue mechanism instead of direct database writes.

This project demonstrates how to design a system that is:

- Scalable 🚀  
- Resilient under load ⚡  
- Decoupled using producer-consumer pattern 🔄  

---

## 🧠 Problem Statement

When many users submit forms simultaneously:

- Direct DB writes can overload the system ❌  
- Duplicate submissions may occur ❌  
- Performance degrades under high traffic ❌  

👉 This project solves it using a custom-built queue + background processing  

---

## ⚙️ Solution Overview

Instead of saving directly to DB:

```text
User → Controller → Service → Queue (in-memory)
                                 ↓
                          Scheduler/Worker
                                 ↓
                              Database
```
## 🏗️ Architecture
### 🔹 Layers used

Controller → Handles API requests

Service → Business logic + enqueue

DTO → Request objects

Entity → Database model

Repository → DB operations

Scheduler → Background queue processing

## 📁 Project Structure
```
com.example.queuingmechanism
│
├── controller
│   └── ApplicationFormController
│
├── dto
│   └── ApplicationFormRequest
│
├── entity
│   └── ApplicationForm
│
├── repository
│   └── ApplicationFormRepository
│
├── service
│   └── ApplicationFormService
│
├── scheduler
│   └── QueueProcessor   <-- background worker
│
└── QueuingMechanismApplication
```

## 🚀 How It Works
### 1. User submits form
POST /addApplication

- Request:
```
{
  "name": "John",
  "email": "john@example.com",
  "phone": "9876543210",
  "message": "Hello"
}
```
### 2. Request handling
Validates phone uniqueness (in-memory)

Adds request to queue (ArrayDeque)

- Returns response immediately
```
"Application submitted"
```

### 3. Queue Processing (Background Job)
A scheduler runs every few seconds:
```
@Scheduled(fixedRate = 5000)
```
It:

- Dequeues requests

- Saves to DB

- Retries on failure

## 🔁 Queue Mechanism
Enqueue (Producer)
```
waiting_applications.addLast(application);
```
Dequeue (Consumer)
```
waiting_applications.pollFirst();
```
## 🛡️ Duplicate Handling
Phone number is unique

Stored in:
```
HashSet<String> phone_numbers
```
If duplicate:
```
"You already submitted the form"
```

## ❗ Data Loss Risk
### Since queue is in-memory:

App restart → data lost 😬

### 👉 In production:
Use Kafka / RabbitMQ / DB queue

## ❗ Single Instance Limitation
### Works only for:

Single server

### Not suitable for:

Distributed systems

## ⚡ Improvements (Future Scope)
✅ Replace in-memory queue with Kafka / RabbitMQ

✅ Add retry mechanism with limits

✅ Implement Dead Letter Queue (DLQ)

✅ Add Redis for deduplication

✅ Add status tracking API

✅ Use thread pool instead of single scheduler

