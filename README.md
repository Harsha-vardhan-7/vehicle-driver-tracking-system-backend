# Vehicle Driver Tracking System Backend

A console-based Driver Management System built using Java, JDBC, and MySQL for managing vehicle driver records. The application follows a layered architecture and implements CRUD operations, input validation, custom exception handling, and database integration.

## Tech Stack

* Java 17
* Core JDBC
* MySQL
* Maven
* Eclipse / STS
* Git & GitHub

## Features

### Driver Operations

* Add new driver
* Update driver details
* Delete driver by ID
* View driver by ID
* View drivers by category
* Count drivers by category
* Find the driver with maximum travel distance

### Validation & Exception Handling

Input validations implemented for:

* Invalid driver ID
* Empty or null values
* Invalid category values
* Duplicate IDs
* Negative travel distance

Custom exceptions:

* DriverNotFoundException
* InvalidDriverDataException
* DatabaseOperationException

## Project Structure

```
vehicle-driver-tracking-system-backend
│
├── src/main/java/com
│   ├── constants
│   │   └── Constants.java
│   │
│   ├── entity
│   │   └── Driver.java
│   │
│   ├── exception
│   │   ├── DatabaseOperationException.java
│   │   ├── DriverNotFoundException.java
│   │   └── InvalidDriverDataException.java
│   │
│   ├── main
│   │   └── Application.java
│   │
│   ├── service
│   │   └── DriverService.java
│   │
│   └── util
│       └── DatabaseConnection.java
│
├── pom.xml
├── README.md
└── .gitignore
```

## Database Implementation

* JDBC connection using DriverManager
* PreparedStatement for SQL execution
* Try-with-resources for automatic resource handling
* ResultSet mapping helper method
* SQL Injection-safe query execution

## Database Schema

| Column | Type |
|----------|------|
| driver_id | INT |
| driver_name | VARCHAR |
| category | VARCHAR |
| total_distance | INT |

## How to Run

### Clone Repository

```bash
git clone https://github.com/Harsha-vardhan-7/vehicle-driver-tracking-system-backend.git
```
1. Clone repository
2. Create MySQL database and driver table
3. Update database credentials inside `Constants.java`
4. Build project:

```bash
mvn clean install
```
5. Run `Application.java`

## Learning Outcomes

This project strengthened understanding of:

* JDBC fundamentals
* SQL operations
* Exception design
* Validation strategies
* Layered project structure
* Resource management
* Git and GitHub workflow
* Clean code practices
