# Student Management System

This is Spring Boot project for managing students and courses.  
The project was created as a backend assignment and uses role-based access for Admin and Student users.

## Technologies Used

- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- Spring Security
- H2 Database
- PostgreSQL (optional)
- Lombok
- Swagger / OpenAPI
- JUnit and Mockito

## Features

### Admin
- Add a student
- Search students by name
- Add a course
- Assign courses to a student
- View students enrolled in a course

### Student
- View profile
- Update profile
- View enrolled courses
- Leave a course

## Project Structure

src/main/java/com/company/studentManagementSystem

- controller
- service
- repository
- entity
- dto
- security
- exception

## Run the Project

Open the project in IntelliJ and run:

StudentManagementSystemApplication.java

The application starts on:

http://localhost:8080

## H2 Database

The project is configured with H2 by default, so no database installation is required.

H2 Console:

http://localhost:8080/h2-console

Use:

- JDBC URL: jdbc:h2:file:./data/smsdb
- Username: sa
- Password: leave empty

## Swagger

API documentation is available at:

http://localhost:8080/swagger-ui.html

## Default Admin Login

- Username: admin
- Password: admin123

## Main APIs

### Admin

POST /students  
GET /students/search?name=abc  
POST /courses  
POST /courses/assign  
GET /courses/{id}/students

### Student

GET /students/me  
PUT /students/me  
GET /students/me/courses  
DELETE /students/me/courses/{courseId}

## Testing

Run tests using:

mvn test

## Build

Create JAR file:

mvn clean package

Run the JAR:

java -jar target/studentManagementSystem-0.0.1-SNAPSHOT.jar

## Notes

- DTOs are used for request and response objects.
- Business logic is placed in the service layer.
- Database operations are handled by JPA repositories.
- Security is configured using Spring Security.
