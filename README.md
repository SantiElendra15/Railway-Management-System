# Railway Management System

## Overview

Railway Management System is a Spring Boot based web application developed to manage railway operations efficiently. The system provides functionalities for managing trains, passengers, and railway-related records through REST APIs.

## Features

### Train Management

* Add new trains
* View train details
* Update train information
* Delete train records

### Passenger Management

* Add passenger details
* View passenger information
* Update passenger records
* Delete passenger records

### Additional Features

* REST API Based Architecture
* MySQL Database Integration
* Spring Data JPA & Hibernate

## Technologies Used

* Java
* Spring Boot
* Spring Data JPA
* Hibernate
* MySQL
* Maven
* REST APIs

## Project Structure

```text
src/main/java
├── Controller
│   ├── PassengerController
│   └── TrainController
├── Entity
│   ├── Passenger
│   └── Train
├── Repository
│   ├── PassengerRepository
│   └── TrainRepository
└── Service
    ├── PassengerService
    ├── PassengerServiceImpl
    ├── TrainService
    └── TrainServiceImpl
```

## Prerequisites

* Java 17+
* MySQL Server
* Maven
* Spring Tool Suite (STS) / IntelliJ IDEA

## Run the Project

### Clone the Repository

```bash
git clone https://github.com/SantiElendra15/Railway-Management-System.git
```

### Configure Database

Update the MySQL configuration in `application.properties`.

### Run the Application

```bash
mvn spring-boot:run
```

## API Testing

Use any API testing tool:

* Postman
 

## Author

**Santi Elendra**

GitHub: https://github.com/SantiElendra15

LinkedIn: https://linkedin.com/in/santielendra
