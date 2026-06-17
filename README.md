# 🔔 Notification Service

## 📌 Overview

**Notification Service** is a Spring Boot microservice responsible for sending notifications in a delivery system.

It handles user notifications based on events from other services such as Order Service, Payment Service, and Courier Service.

This service uses **RabbitMQ** for asynchronous communication between microservices and follows an event-driven architecture.

---

## 🧩 Key Responsibilities

- Send notifications to users
- Consume events from RabbitMQ queues
- Handle order, payment, and delivery updates
- Support notification types (EMAIL, IN-APP)
- Work as an independent microservice

---

## ⚙️ Tech Stack

- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- Spring AMQP (RabbitMQ)
- Lombok

---

## 🏗️ Architecture

Notification Service communicates with other microservices using **RabbitMQ messaging broker**.

- Order Service → publishes event
- Payment Service → publishes event
- Courier Service → publishes event
- Notification Service → consumes events and processes them

---

## 🔄 Notification Flow

1. Another service publishes an event to RabbitMQ exchange
2. Message is routed to a queue
3. Notification Service listens to the queue
4. Event is processed
5. Notification is created and sent to user

---

## 📡 Example Events

- ORDER_CREATED
- PAYMENT_SUCCESS
- PAYMENT_FAILED
- DELIVERY_STARTED
- DELIVERY_COMPLETED

