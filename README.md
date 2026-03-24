# 💰 Real-Time Fraud Detection System

A production-ready real-time fraud detection system built with **Spring Boot** and **Apache Kafka** that processes financial transactions and detects fraudulent patterns instantly.

![Java](https://img.shields.io/badge/Java-17-blue.svg)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.5-green.svg)
![Apache Kafka](https://img.shields.io/badge/Apache%20Kafka-3.5.0-red.svg)
![License](https://img.shields.io/badge/License-MIT-yellow.svg)

---

## 📊 System Architecture
┌─────────────────────────────────────────────────────────────────────────────┐
│ REAL-TIME FRAUD DETECTION SYSTEM │
├─────────────────────────────────────────────────────────────────────────────┤
│ │
│ ┌──────────┐ ┌──────────────┐ ┌──────────────────┐ │
│ │ Client │─────▶│ REST API │─────▶│ Kafka Producer │ │
│ │ (Browser)│ │ (Spring) │ │ │ │
│ └──────────┘ └──────────────┘ └────────┬─────────┘ │
│ │ │
│ ▼ │
│ ┌──────────────────┐ │
│ │ Kafka Topic │ │
│ │ "transactions" │ │
│ └────────┬─────────┘ │
│ │ │
│ ▼ │
│ ┌──────────┐ ┌──────────────┐ ┌──────────────────┐ │
│ │Dashboard │◀─────│ Database │◀─────│ Kafka Consumer │ │
│ │ (HTML) │ │ (H2) │ │ (Spring) │ │
│ └──────────┘ └──────────────┘ └────────┬─────────┘ │
│ │ │
│ ▼ │
│ ┌──────────────────┐ │
│ │ Fraud Detection │ │
│ │ Service │ │
│ └──────────────────┘ │
│ │
└─────────────────────────────────────────────────────────────────────────────┘

---

## 🎯 Key Features

| Feature | Description |
|---------|-------------|
| ⚡ **Real-time Processing** | Apache Kafka streaming with <100ms latency |
| 🔍 **Intelligent Detection** | Multi-rule fraud detection (amount, velocity, location) |
| 📊 **Interactive Dashboard** | Live monitoring with auto-refresh every 5 seconds |
| 📡 **REST APIs** | Easy integration with external systems |
| 🗄️ **In-Memory Database** | H2 for fast testing and development |

---

## 🔍 Fraud Detection Rules

| Rule | Condition | Example |
|------|-----------|---------|
| **Amount Threshold** | Transaction > ₹50,000 | ₹75,000 → 🚨 FRAUD |
| **Velocity Detection** | >3 transactions in 10 seconds | 4 transactions → 🚨 FRAUD |
| **Location Anomaly** | Location change within 30 minutes | Delhi → Mumbai → 🚨 FRAUD |

---

## 🛠️ Tech Stack

| Technology | Version | Purpose |
|------------|---------|---------|
| Java | 17 | Core programming language |
| Spring Boot | 3.2.5 | Backend framework |
| Apache Kafka | 3.5.0 | Real-time streaming |
| Spring Data JPA | - | Database ORM |
| H2 Database | - | In-memory storage |
| Maven | - | Build automation |
| HTML/CSS/JS | - | Frontend dashboard |

---

## 🚀 Quick Start

### Prerequisites

- **Java 17+** - [Download](https://adoptium.net/)
- **Apache Kafka 3.5.0** - [Download](https://kafka.apache.org/downloads)
- **Maven 3.8+** - [Download](https://maven.apache.org/download.cgi)

### Installation

1. **Clone the repository**
```bash
git clone https://github.com/Yasir2690/fraud-detection-system.git
cd fraud-detection-system
