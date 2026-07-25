# 🎓 Freshman Admission Management System

> A full-stack university admission management platform built with **Java**, **Spring Boot**, **MyBatis**, **MySQL**, and a **WeChat Mini Program**.

![Java](https://img.shields.io/badge/Java-8%2B-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-Framework-brightgreen)
![MyBatis](https://img.shields.io/badge/MyBatis-ORM-blue)
![MySQL](https://img.shields.io/badge/MySQL-Database-blue)
![REST API](https://img.shields.io/badge/REST-API-success)
![Git](https://img.shields.io/badge/Git-Version_Control-red)
![GitHub](https://img.shields.io/badge/GitHub-Repository-black)

---

# 📖 Table of Contents

- Project Overview
- System Architecture
- Features
- Technology Stack
- Project Structure
- My Contributions
- Engineering Challenges
- Recent Improvements
- REST API Example
- How to Run
- Future Improvements
- Skills Demonstrated
- Screenshots
- License

---

# 📌 Project Overview

Freshman Admission Management System is a full-stack web application designed for university freshman admission management.

The system allows students to complete registration and access campus services through a WeChat Mini Program while administrators manage student information through a web-based management platform.

The project follows the MVC architectural pattern and demonstrates backend development, database design, RESTful API implementation, and frontend-backend integration.

---

# 🏗️ System Architecture

```mermaid
graph TD

A[WeChat Mini Program]
B[RESTful API]
C[Spring Boot]
D[Business Logic Layer]
E[MyBatis]
F[(MySQL Database)]

A --> B
B --> C
C --> D
D --> E
E --> F
```

---

# ✨ Features

## Student Module

- Student Registration
- Personal Information Management
- Online Payment
- Campus Navigation
- Announcement Center
- Notice Board
- Message Board
- Student Club Showcase
- Campus Building Introduction

---

## Administrator Module

- Administrator Login
- Student Information Management
- User Management
- Announcement Management
- Information Review
- Data Editing

---

# 💻 Technology Stack

| Category | Technology |
|----------|------------|
| Programming Language | Java |
| Backend Framework | Spring Boot |
| ORM Framework | MyBatis |
| Database | MySQL |
| Frontend | WeChat Mini Program |
| Architecture | MVC |
| API | RESTful API |
| IDE | IntelliJ IDEA |
| Database Tool | Navicat |
| Version Control | Git & GitHub |

---

# 📂 Project Structure

```
FreshmanAdmissionServer
│
├── src
│   ├── controller
│   ├── service
│   ├── mapper
│   ├── model
│   ├── util
│   ├── resources
│   └── webapp
│
├── database
│
└── README.md
```

---

# 👨‍💻 My Contributions

This project was independently modified and maintained based on an existing project framework.

My responsibilities included:

- Configured and deployed the complete Spring Boot development environment.
- Developed backend modules using Java and Spring Boot.
- Designed and maintained RESTful APIs.
- Implemented database persistence using MyBatis.
- Managed MySQL database design and CRUD operations.
- Integrated backend services with the WeChat Mini Program.
- Performed frontend-backend integration and debugging.
- Added Email support across the entire system.
- Maintained and enhanced existing project modules.
- Managed project source code using Git and GitHub.

---

# ⚡ Engineering Challenges

## Challenge

The original administrator module lacked efficient user information management and could not easily support future administrative extensions.

## Solution

Enhanced the user management module by introducing Email support across the complete system, including:

- Database
- Java Entity
- MyBatis Mapper
- Service Layer
- Controller Layer
- Administrator Interface
- WeChat Mini Program

## Result

The system now maintains more complete student information and provides a foundation for future notification and batch management features.

---

# 🚀 Recent Improvements

### Email Support

A new Email field has been integrated throughout the system.

Completed updates include:

- Database schema
- Java model
- MyBatis XML mapping
- Service layer
- Controller layer
- Administrator management page
- WeChat Mini Program

---

# 📡 REST API Example

### Update User Information

```
POST /users_Edit
```

Request

```json
{
  "uid": 1,
  "uname": "Tom",
  "phone": "13800138000",
  "email": "student@example.com"
}
```

Response

```json
{
  "status": "success"
}
```

---

# ▶ How to Run

### 1. Clone Repository

```bash
git clone https://github.com/Liuxiaomeng2003/Freshman-Admission-System.git
```

### 2. Open Project

Import the project into **IntelliJ IDEA**.

### 3. Configure Database

- Install MySQL
- Import the database
- Update database configuration

### 4. Run Backend

Start the Spring Boot application.

### 5. Launch Frontend

Open the WeChat Mini Program using WeChat Developer Tools.

---

# 📈 Future Improvements

Planned enhancements include:

- Batch student management
- Batch approval workflow
- Excel import/export
- Email notification service
- Password encryption
- JWT authentication
- Spring Security
- Redis cache
- Docker deployment
- Unit testing

---

# 🎯 Skills Demonstrated

- Java
- Spring Boot
- RESTful API Development
- MyBatis
- MySQL
- MVC Architecture
- CRUD Operations
- Database Design
- Frontend-Backend Integration
- Software Maintenance
- Debugging
- Git
- GitHub

---

# 📷 Screenshots

## Administrator Dashboard

> Screenshots will be added.

---

## Student WeChat Mini Program

> Screenshots will be added.

---

# 📚 Learning Outcomes

Through this project, I strengthened my understanding of:

- Full-stack web application development
- MVC software architecture
- RESTful API implementation
- Database-driven application design
- Frontend-backend integration
- Git version control
- Software debugging and maintenance
- Feature enhancement on an existing codebase

---

# 📄 License

This repository is intended for educational, research, and portfolio demonstration purposes.
