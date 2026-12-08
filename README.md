
# Employee Management System

## Project Overview
The Employee Management System is a backend REST API application developed using Java and Spring Boot. It helps manage employees, departments, and user authentication.

The application provides CRUD operations, input validation, exception handling, JWT authentication, and role-based authorization.

## Technologies Used
- Java 21
- Spring Boot 4.1.2
- Spring Data JPA
- Spring Security
- JWT (JSON Web Token)
- PostgreSQL
- Maven
- Postman
- Eclipse IDE

## Features

### Employee Management
- Add new employees
- View all employees
- Search employee by ID
- Update employee details
- Partially update employee details
- Delete employee records

### Department Management
- Add departments
- View all departments
- Search department by ID
- Update department details
- Delete departments
- Prevent deletion when employees are assigned to a department

### Authentication and Authorization
- User registration and login
- BCrypt password encryption
- JWT token generation and validation
- Role-based access control (ADMIN and USER)
- Protected REST APIs

### Exception Handling and Validation
- Input validation
- Duplicate email checking
- Custom exception handling
- Global exception handling
- Appropriate HTTP status codes

## Project Structure

```text
employee-management/
├── src/
│   ├── main/
│   │   ├── java/com/employee/employee_management/
│   │   │   ├── config/
│   │   │   ├── controller/
│   │   │   ├── dto/
│   │   │   ├── entity/
│   │   │   ├── exception/
│   │   │   ├── repository/
│   │   │   └── service/
│   │   └── resources/
│   └── test/
├── pom.xml
└── README.md
```

## Database Configuration

This project uses PostgreSQL.

1. Create a database named `employee_management`.
2. Configure your database username and password.
3. Configure the JWT secret.
4. Keep sensitive configuration in your local `application.properties` file.

Do not upload database passwords or JWT secrets to GitHub.

## How to Run the Project

1. Clone the repository:

```bash
git clone https://github.com/switijinde/employee-management-system.git
```

2. Open the project in Eclipse or IntelliJ IDEA.
3. Configure PostgreSQL and application properties.
4. Update Maven dependencies.
5. Run `EmployeeManagementApplication.java`.

The application runs on:

```text
http://localhost:8080
```

## API Testing

APIs can be tested using Postman.

Main API modules:
- Employee APIs
- Department APIs
- Authentication APIs

## Authentication Flow

1. Register a user.
2. Login using email and password.
3. Receive a JWT access token.
4. Send the token in the Authorization header.

```text
Authorization: Bearer <your-token>
```

## GitHub Repository

https://github.com/switijinde/employee-management-system

## Author

Switi Jinde
