# Global Class Offering Booking System

A Spring Boot backend system to manage courses, offerings (batches), sessions, and bookings.
The system supports timezone-aware session scheduling and prevents booking conflicts.

---

## Project Overview

This application allows teachers to create course offerings and sessions.
Parents can view offerings and book complete offerings.

Main features:

* Create and manage offerings
* Add sessions to offerings
* Book a full offering
* Prevent overlapping bookings
* Timezone-aware scheduling

---

## Tech Stack Used

* Java 17
* Spring Boot
* Spring Data JPA
* Hibernate
* PostgreSQL
* Maven
* Swagger / OpenAPI
* Lombok

---

## Project Structure

```text
booking-system/
│── src/main/java/com/sudheer/booking_system
│   ├── controller
│   ├── service
│   ├── repository
│   ├── entity
│   ├── dto
│   ├── mapper
│   ├── exception
│   └── util
│
│── src/main/resources
│   └── application.properties
│
│── pom.xml
│── README.md
```

---

## Features

### Teacher Features

* Create offerings
* Add sessions to offerings
* View offerings
* Update offerings
* Delete offerings

### Parent Features

* View offerings
* Book a complete offering
* View booking history
* Prevent overlapping bookings

---

## Core Entities

### Course

Stores course information:

* Course name
* Description
* Category

### Offering

Represents a course batch:

* Batch name
* Teacher ID
* Linked course

### Session

Stores class timing:

* Start time
* End time
* Teacher ID
* Linked offering

### Booking

Stores parent booking details:

* Parent ID
* Offering ID
* Booking time

---

## Database Schema Overview

Tables used in PostgreSQL:

* `course`
* `offering`
* `session`
* `booking`

Relationships:

* One Course → Many Offerings
* One Offering → Many Sessions
* One Offering → Many Bookings

---

## Timezone Handling Approach

The application uses `ZonedDateTime` for session timings.

This helps:

* Store timezone-aware timestamps
* Handle global schedules correctly
* Avoid timezone conflicts

---

## Concurrency Handling Approach

The booking process uses `@Transactional`.

This helps:

* Prevent inconsistent bookings
* Handle multiple booking requests safely
* Maintain database consistency

---

## Booking Rules

### Rule 1: Full Offering Booking

Parents book the complete offering, not individual sessions.

### Rule 2: Conflict Detection

The system checks session timing conflicts before booking.

### Rule 3: Safe Booking

The application prevents overlapping bookings.

---

## Assumptions Made

* Parents book complete offerings only.
* Sessions belong to one offering.
* One teacher can manage multiple offerings.
* Session timings are timezone-aware.
* Parent ID is provided during booking.

---

## Environment Variables Required

Update `application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/booking_db
spring.datasource.username=postgres
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

server.port=8081
```

---

## Setup Instructions

### 1. Clone Repository

```bash
git clone <repository-url>
cd booking-system
```

### 2. Create PostgreSQL Database

```sql
CREATE DATABASE booking_db;
```

### 3. Configure Database

Update database username and password in:

```text
src/main/resources/application.properties
```

### 4. Install Dependencies

```bash
mvn clean install
```

### 5. Run Application

```bash
mvn spring-boot:run
```

---

## API Documentation

Swagger UI:

```text
http://localhost:8081/swagger-ui/index.html
```

Available APIs:

* Teacher APIs
* Offering APIs
* Session APIs
* Booking APIs

---

## API Endpoints

### Teacher APIs

```http
POST   /teacher/offerings
GET    /teacher/offerings
GET    /teacher/offerings/{id}
PUT    /teacher/offerings/{id}
DELETE /teacher/offerings/{id}
```

### Offering APIs

```http
GET  /offerings
POST /offerings
GET  /offerings/{id}
```

### Session APIs

```http
POST /offerings/{offeringId}/sessions
GET  /offerings/{offeringId}/sessions
```

### Booking APIs

```http
POST /bookings
GET  /bookings/{parentId}
```
