# AbhiHall — Marriage Hall Booking Management System

A full-stack **Marriage Hall Booking Management System** built using **Spring Boot, Spring Data JPA, MySQL, and Bootstrap 5**. Inspired by the AbhiBus booking experience, AbhiHall simplifies marriage hall reservations through real-time availability checking, secure authentication, venue management, and an interactive admin dashboard.

The application supports customer bookings, guest booking flow, admin management, reporting, and validation to prevent duplicate reservations.

---

## Features

### User Interface
- AbhiBus-inspired booking experience with a clean and responsive design.
- Light/Dark mode toggle.
- City and marriage hall autocomplete search.
- Indian wedding heritage-inspired venue showcase.
- Responsive interface built using Bootstrap 5.

### Booking Management
- Real-time marriage hall availability checking.
- Prevents double bookings for the same hall and event date.
- Conflict detection with `409 Conflict` responses.
- Customer registration and login.
- Guest booking without mandatory account registration.
- Booking receipt generation.

### Admin Dashboard
- Complete booking management (CRUD operations).
- Add, edit, cancel, and permanently delete bookings.
- Formatted booking IDs such as `ABHIN001`.
- Marriage hall venue management.
- Add, update, and delete venues.
- Live synchronization of venues with the user-facing pages.
- Interactive reporting and filtering.

### Reports
- Filter bookings by event date range.
- Filter bookings by minimum hall capacity.
- Filter bookings by booking status.
- Print-friendly reports.

### Validation & Security
- Client-side and server-side validation.
- Customer names restricted to alphabetic characters.
- Event dates restricted to future dates.
- Hall capacity must be greater than 50.
- Rent amount must be greater than 0.
- Role-based access control for customers and administrators.
- SweetAlert2 confirmation dialogs for important actions.

---

## Tech Stack

| Layer | Technologies |
|---|---|
| Backend | Java 21, Spring Boot 4.1.2, Spring Web |
| Persistence | Spring Data JPA, Hibernate |
| Validation | Bean Validation |
| Database | MySQL 8 |
| Frontend | HTML5, CSS3, Bootstrap 5.3 |
| UI Components | Bootstrap Icons, SweetAlert2 |
| Scripting | Vanilla JavaScript |
| Build Tool | Maven |
| IDE | Eclipse IDE for Enterprise Java and Web Developers |
| Utilities | Lombok |

---

## Project Structure

```text
marriage-hall-booking/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/example/marriagehall/
│       │       ├── config/
│       │       │   └── DataInitializer.java
│       │       ├── controller/
│       │       │   ├── MarriageHallController.java
│       │       │   ├── AuthController.java
│       │       │   └── VenueController.java
│       │       ├── dto/
│       │       │   └── HallBookingDTO.java
│       │       ├── entity/
│       │       │   ├── MarriageHallBooking.java
│       │       │   ├── MarriageHall.java
│       │       │   └── User.java
│       │       ├── exception/
│       │       │   ├── BookingConflictException.java
│       │       │   ├── BookingNotFoundException.java
│       │       │   └── GlobalExceptionHandler.java
│       │       ├── repository/
│       │       │   ├── MarriageHallRepository.java
│       │       │   ├── MarriageHallVenueRepository.java
│       │       │   └── UserRepository.java
│       │       └── service/
│       │            ├── MarriageHallService.java
│       │            └── MarriageHallServiceImpl.java
│       │
│       └── resources/
│           ├── application.properties
│           └── static/
│               ├── css/
│               │   └── style.css
│               ├── js/
│               │   └── common.js
│               ├── index.html
│               ├── login.html
│               ├── halls.html
│               ├── hall-details.html
│               ├── booking.html
│               └── admin.html
│
└── pom.xml
```

---

## Database Schema

**Database Name:** `marriage_hall_db`

Hibernate automatically creates and updates the database tables based on the entity classes.

### Tables

| Table | Description |
|---|---|
| `marriage_hall_bookings` | Stores booking details, customer information, event dates, hall capacity, rent, and booking status. |
| `marriage_halls` | Stores marriage hall venue information, capacity, rent, time slots, and amenities. |
| `users` | Stores customer and administrator accounts with their respective roles. |

### Booking Table Fields

- `bookingid`
- `customer_name`
- `hall_name`
- `event_date`
- `hall_capacity`
- `rent_amount`
- `booking_status`

---

## REST API Endpoints

### Booking Management

Base URL:

```text
/api/v1/hall-bookings
```

| Method | Endpoint | Description |
|---|---|---|
| `POST` | `/api/v1/hall-bookings` | Create a new booking |
| `GET` | `/api/v1/hall-bookings` | Retrieve all bookings |
| `GET` | `/api/v1/hall-bookings/{id}` | Retrieve a booking by ID |
| `PUT` | `/api/v1/hall-bookings/{id}` | Update an existing booking |
| `DELETE` | `/api/v1/hall-bookings/{id}` | Soft-delete a booking (cancel) |
| `DELETE` | `/api/v1/hall-bookings/{id}/permanent` | Permanently delete a booking |

### Booking Reports

| Method | Endpoint | Description |
|---|---|---|
| `GET` | `/api/v1/hall-bookings/reports/dates?start=&end=` | Filter bookings by event date range |
| `GET` | `/api/v1/hall-bookings/reports/capacity?minCapacity=` | Filter bookings by minimum capacity |
| `GET` | `/api/v1/hall-bookings/reports/status?status=` | Filter bookings by status |

### Authentication

Base URL:

```text
/api/v1/auth
```

| Method | Endpoint | Description |
|---|---|---|
| `POST` | `/api/v1/auth/register` | Register a new customer |
| `POST` | `/api/v1/auth/login` | Authenticate a customer or administrator |

### Venue Management

Base URL:

```text
/api/v1/venues
```

| Method | Endpoint | Description |
|---|---|---|
| `GET` | `/api/v1/venues` | Retrieve all marriage hall venues |
| `POST` | `/api/v1/venues` | Add a new venue (Admin) |
| `PUT` | `/api/v1/venues/{id}` | Update a venue (Admin) |
| `DELETE` | `/api/v1/venues/{id}` | Delete a venue (Admin) |

---

## Installation & Setup

### Prerequisites

Make sure you have the following installed:

- Java 21
- Maven
- MySQL 8
- Eclipse IDE (or any Java IDE)

### 1. Clone the Repository

```bash
git clone https://github.com/IrannaMadiwalappaWarad/marriage-hall-booking.git
cd marriage-hall-booking
```

### 2. Create the Database

Open MySQL and execute:

```sql
CREATE DATABASE marriage_hall_db;
```

### 3. Configure Database Credentials

Open:

```text
src/main/resources/application.properties
```

Configure your MySQL connection:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/marriage_hall_db
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
```

> Replace `YOUR_PASSWORD` with your MySQL password.

### 4. Run the Application

#### Using Eclipse

1. Import the project as a Maven project.
2. Wait for Maven dependencies to download.
3. Locate `MarriageHallBookingApplication.java`.
4. Run it as a Java Application.

#### Using Terminal

```bash
mvn spring-boot:run
```

### 5. Access the Application

Open your browser and visit:

```text
http://localhost:8080/index.html
```

---

## Booking Workflow

```text
Customer
   |
   v
Search Marriage Halls
   |
   v
Select Hall & Event Date
   |
   v
Check Availability
   |
   +---- Hall Available ----> Confirm Booking
   |
   +---- Hall Unavailable -> Select Another Date
   |
   v
Booking Confirmation & Receipt
```

---

## Validation Rules

| Field | Validation |
|---|---|
| Customer Name | Alphabetic characters only |
| Event Date | Must be a future date |
| Hall Capacity | Must be greater than 50 |
| Rent Amount | Must be greater than 0 |
| Booking Availability | Prevents duplicate active bookings for the same hall and date |

---

## Future Enhancements

- Online payment integration.
- Email and SMS booking notifications.
- Advanced venue search and filtering.
- Calendar-based booking visualization.
- JWT-based authentication.
- Customer booking history.
- Deployment to cloud platforms.

---
Demo-Screenshort-my-website.
<img width="1887" height="915" alt="main1" src="https://github.com/user-attachments/assets/66f66f80-56e7-4bbb-8a6a-c1addc1d5d1a" />
<img width="1786" height="752" alt="main2" src="https://github.com/user-attachments/assets/59ddff7e-72d2-47ac-9242-5fed205938d2" />
<img width="1347" height="640" alt="Booking_page" src="https://github.com/user-attachments/assets/aea14d4c-4362-42bc-ab26-d5faa56d46c9" />
<img width="1407" height="857" alt="Marriage_hall" src="https://github.com/user-attachments/assets/72730d17-d8a6-4d73-b42c-35a2f4ce0d58" />
<img width="627" height="741" alt="Login_page" src="https://github.com/user-attachments/assets/c89a1c1e-4c41-42d0-ad8a-c64875c18b7e" />

https://github.com/IrannaMadiwalappaWarad/Marriage-Hall-Booking-Management-System/blob/main/main1.png
https://github.com/IrannaMadiwalappaWarad/Marriage-Hall-Booking-Management-System/blob/main/main2.png
https://github.com/IrannaMadiwalappaWarad/Marriage-Hall-Booking-Management-System/blob/main/Marriage_hall.png
https://github.com/IrannaMadiwalappaWarad/Marriage-Hall-Booking-Management-System/blob/main/Admin_dashboard.png

## Developer

**Iranna Madiwalappa Warad**

Computer Science & Engineering Student | Java | Spring Boot | Full-Stack Development
- LinkedIn: [Iranna Warad](https://linkedin.com/in/iranna-m-warad)

---

<p align="center">
  Built with Java, Spring Boot, MySQL, and Bootstrap.
</p>
