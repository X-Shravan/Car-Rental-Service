# 🚗 Vehicle Rental Service Management System

## 📌 Overview

The Vehicle Rental Service Management System is a Java-based application developed to manage vehicle rentals efficiently. The system allows customers to rent vehicles, manage bookings, track vehicle availability, and handle rental transactions through a structured database-driven approach.

This project demonstrates the use of modern Java enterprise technologies including Maven, JDBC, Hibernate, and JPA for building scalable and maintainable applications.

---

## ✨ Features

* 🔐 Customer Management

  * Add, update, view, and delete customer records.

* 🚗 Vehicle Management

  * Register new vehicles.
  * Update vehicle details.
  * Track vehicle availability.

* 📅 Booking Management

  * Create vehicle rental bookings.
  * View active and completed rentals.
  * Calculate rental duration.

* 💳 Rental Operations

  * Manage rental transactions.
  * Track rental history.
  * Generate booking records.

* 🗄 Database Integration

  * Persistent data storage using relational databases.
  * Efficient CRUD operations.

---

## 🛠 Technologies Used

### Backend

* Java
* Maven
* JDBC
* Hibernate ORM
* JPA (Java Persistence API)

### Database

* MySQL / PostgreSQL

### Development Tools

* IntelliJ IDEA / Eclipse
* Git & GitHub

---

## 🏗 Project Architecture

```text
Vehicle Rental Service
│
├── Customer Module
├── Vehicle Module
├── Booking Module
├── Rental Module
├── Database Layer
│   ├── JDBC
│   ├── Hibernate
│   └── JPA
└── Maven Build Management
```

---

## 📂 Project Structure

```text
src/
├── main/
│   ├── java/
│   │   ├── entity/
│   │   ├── dao/
│   │   ├── service/
│   │   └── app/
│   └── resources/
│       └── hibernate.cfg.xml
│
└── test/
```

---

## ⚙️ Key Concepts Implemented

* Object-Oriented Programming (OOP)
* JDBC Database Connectivity
* Hibernate ORM Mapping
* JPA Entity Management
* CRUD Operations
* Maven Dependency Management
* Database Relationships
* Exception Handling
* Layered Architecture

---

## 🚀 Getting Started

### Prerequisites

* Java JDK 17+ (or compatible version)
* Maven
* MySQL/PostgreSQL Database
* IDE (IntelliJ IDEA/Eclipse)

### Installation

1. Clone the repository

```bash
git clone https://github.com/X-Shravan/Car-Rental-Service.git
```

2. Navigate to the project directory

```bash
cd Car-Rental-Service
```

3. Configure database settings in:

```text
hibernate.cfg.xml
```

4. Build the project

```bash
mvn clean install
```

5. Run the application

```bash
mvn exec:java
```

---

## 📸 Sample Functionalities

* Customer Registration
* Vehicle Registration
* Vehicle Availability Check
* Vehicle Booking
* Rental Tracking
* Booking History Management

---

## 🎯 Learning Outcomes

This project helped strengthen knowledge of:

* Core Java Programming
* JDBC Connectivity
* Hibernate Framework
* JPA Persistence
* Maven Project Management
* Database Design
* Enterprise Application Development

---

## 👨‍💻 Author

**Shravan Wargantiwar**

* Java Developer
* Android Developer
* Backend Development Enthusiast

GitHub: https://github.com/X-Shravan

---

## ⭐ Support

If you found this project useful, consider giving it a ⭐ on GitHub.
