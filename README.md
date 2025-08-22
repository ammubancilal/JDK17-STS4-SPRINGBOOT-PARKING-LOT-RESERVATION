This project is a Parking Lot Reservation System built using Spring Boot. It provides RESTful APIs to manage parking slots,
vehicle reservations, and cancellations. Users can reserve a parking slot by specifying vehicle details and reservation time,
while the system ensures real-time slot availability tracking. The available slots on each floor are automatically updated when a reservation is made or cancelled.
The project demonstrates clean architecture with DTOs, services, repositories, and validations using Jakarta annotations. 
It can be easily extended for role-based access, payment integration, and multi-floor parking lot management
It also includes Swagger API documentation, making it easy to explore, test, and integrate the available APIs.

Parking Lot Reservation System

The **Parking Lot Reservation System** is a Spring Boot application that provides a simple yet powerful solution to manage parking slots in a multi-floor parking lot.  
It enables users to **reserve slots**, **cancel reservations**, and **track available slots in real-time**. 
This system is designed with scalability in mind, making it a solid foundation for real-world parking management applications.

 Key Features
 **Reservation Management**  
  -Reserve a slot by providing vehicle details and time range.  
  - Prevents double booking of the same slot.  

 **Slot & Floor Management**  
  - Tracks available slots across different floors.  
  - Automatically decreases available slots when a reservation is made.  
  - Automatically increases available slots when a reservation is canceled.  

 **Vehicle Management**  
  - Supports multiple vehicle types (Car, Bike, etc.).  
  - Vehicle number validation (e.g., `XX00XX0000` format).  

 **API Ready**  
  - REST APIs tested via **Postman**.  
  - Validation for input data using **Jakarta Validation**.  

---

 Tech Stack
- **Java 17+**  
- **Spring Boot 3.x**  
- **Spring Data JPA (Hibernate)**  
- **MySQL** 
- **Maven** (dependency management)  
- **Jakarta Validation** (for request validations)  

---

## 📂 Project Structure

com.valcare.parkinglot
│

├── controller # REST Controllers (APIs)

├── dto # Data Transfer Objects

├── model # Entity Classes (Reservation, Slot, Floor, VehicleType)

├── repository # Spring Data JPA Repositories

├── service # Business Logic Services

└── ParkingLotReservationApplication.java # Main Spring Boot Application.

The app will start on-
http://localhost:8080
