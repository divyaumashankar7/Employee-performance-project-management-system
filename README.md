# Employee Performance and Project Management System (EPPMS)

## Overview

Employee Performance and Project Management System (EPPMS) is a Spring Boot application developed to manage employees, departments, projects, and performance reviews within an organization.

The application provides REST APIs for performing CRUD operations, managing entity relationships, handling exceptions, and executing custom database queries.

---

## Technologies Used

* Java 17
* Spring Boot
* Spring Data JPA
* Hibernate
* MySQL
* Maven
* JUnit 5
* Mockito
* Postman
* Git & GitHub

---

## Modules

### Department Management

* Create Department
* View Department Details
* Update Department
* Delete Department

### Employee Management

* Create Employee
* View Employee Details
* Update Employee
* Delete Employee
* Assign Employees to Departments

### Performance Review Management

* Create Performance Reviews
* View Reviews
* Update Reviews
* Delete Reviews
* Search Reviews by Rating
* Search Reviews Between Dates

### Project Management

* Create Project
* View Project Details
* Update Project
* Delete Project
* Search Projects by Status

---

## Entity Relationships

### Department ↔ Employee

* One Department can have Multiple Employees
* One Employee belongs to One Department

### Employee ↔ Performance Review

* One Employee can have Multiple Performance Reviews
* One Performance Review belongs to One Employee

### Employee ↔ Project

* Many-to-Many Relationship
* One Employee can work on Multiple Projects
* One Project can have Multiple Employees

---

## Project Architecture

Controller Layer
↓
Service Layer
↓
Repository Layer
↓
MySQL Database

The application follows a layered architecture to separate API handling, business logic, and data access operations.

---

## Features

* RESTful API Development
* CRUD Operations
* DTO Layer Implementation
* Entity Mapping using JPA/Hibernate
* Custom Repository Query Methods
* Input Validation using Jakarta Validation
* Global Exception Handling using @RestControllerAdvice
* Custom Exception Classes
* Unit Testing using JUnit 5 and Mockito
* Database Integration with MySQL

---

## Custom Repository Queries

### Employee Queries

* Find Employees by Name
* Find Employees by Designation
* Find Employees by Salary Range
* Find Employees by Department Name

### Project Queries

* Find Projects by Status

### Performance Review Queries

* Find Reviews with Rating Greater Than a Given Value
* Find Reviews Between Two Dates

---

## Testing

JUnit 5 and Mockito were used to test the Service Layer.

### Covered Modules

* Department Service
* Employee Service
* Project Service
* Performance Review Service

### Testing Scope

* CRUD Operations
* Exception Scenarios
* Business Logic Validation
* Repository Query Methods

---

## API Testing

All REST APIs were tested using Postman.

### Sample Operations

* Create Employee
* Update Employee
* Delete Employee
* Create Department
* Create Project
* Create Performance Review
* Search Operations

---

## Database Configuration

Update your database credentials in:

src/main/resources/application.properties

Example:

spring.datasource.url=jdbc:mysql://localhost:3306/eppmsDb

spring.datasource.username=root

spring.datasource.password=your_password

---

## How to Run

1. Clone the repository.
2. Open the project in Eclipse/STS.
3. Create a MySQL database:

CREATE DATABASE eppmsDb;

4. Update application.properties with your database credentials.
5. Run EppmsApplication.java.
6. Test APIs using Postman.

---

## Future Enhancements

* Spring Security & JWT Authentication
* Swagger API Documentation
* Pagination & Sorting

---

## Author

Divya U

BE, Electronics and Communication Engineering (2025)

Dr. Ambedkar Institute of Technology, Bengaluru

Aspiring Software Developer | Java | Spring Boot | SQL | REST APIs
