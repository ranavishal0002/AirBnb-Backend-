# AirBnb-Backend- This is the 
# 🏨 AirBnb-Style Hotel Booking Backend API  
### A production-grade hotel booking backend built using Spring Boot 3 & PostgreSQL

![Java](https://img.shields.io/badge/Java-21-007396?logo=openjdk)
![SpringBoot](https://img.shields.io/badge/Spring%20Boot-3.4.5-6DB33F?logo=springboot)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-DB-4169E1?logo=postgresql)
![Maven](https://img.shields.io/badge/Maven-Build-CC0000?logo=apachemaven)
![Hibernate](https://img.shields.io/badge/Hibernate-ORM-59666C?logo=hibernate)
![License](https://img.shields.io/badge/License-MIT-green)

---

## 📌 **Project Overview**
This project is a **backend API for a hotel booking platform**, similar to AirBnb.  
It supports **hotel management, room management, automated inventory**, advanced hotel search, booking workflow, and user roles.

Built with **Spring Boot** using a clean **layered architecture**, DTO mapping, global exception handling, and optimized database queries.

---

## 🚀 **Key Features**

### 🏨 Hotel Management
- Create, update, delete hotels  
- Activate & auto-generate 365-day inventory  
- Hotel info with room details

### 🛏️ Room Management
- CRUD for rooms inside hotels  
- Pricing, capacity, amenities, photos  
- Soft delete support

### 📅 Inventory System
- Auto-initialize *365 days* of inventory when hotel activates  
- Tracks availability + booked count  
- Surge pricing support  
- Prevents duplicate entries using unique constraints

### 🔍 Hotel Search & Browse
- Search by city, date range, and guests  
- Pagination + sorting  
- View hotel + room availability in real time

### 👥 User & Roles
- Guest / Owner roles  
- Login support ready  
- Extendable for JWT authentication

### 🧾 Booking System
- Create bookings with multiple guests  
- Prevents overbooking  
- Payment integration support  
- Booking status lifecycle

### ⚙️ Tech Highlights
- Global Exception Handling  
- Global Response Wrapper  
- DTO Architecture  
- JPA optimized queries  
- Lazy loading  
- Audit fields (createdAt, updatedAt)  

---

## 🛠️ **Tech Stack**
| Category | Technology |
|---------|------------|
| **Language** | Java 21 |
| **Framework** | Spring Boot 3.4.5 |
| **Database** | PostgreSQL |
| **ORM** | JPA / Hibernate |
| **Build Tool** | Maven |
| **Mapper** | ModelMapper |
| **Code Generation** | Lombok |
| **Architecture** | Layered + REST API |

---

## 📂 **Project Structure**
src/
└── main/java/com/example/demo/
├── controller/ # REST Controllers
├── service/ # Business Logic Layer
├── repository/ # Data Access Layer
├── entity/ # Hibernate Entities
├── dto/ # Data Transfer Objects
├── advice/ # Global Exception Handling + Response
├── global/exception/ # Custom Exceptions
└── config/ # Configurations

✔ Future enhancements
✔ Payment gateway integration (Stripe)
✔ Other upcoming modules
