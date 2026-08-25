# Microservices Practical - Question 2

This project implements the exact Question 2 flow from the supplied practical:
- Student Service on port 8081
- Course Service on port 8082
- API Gateway on port 8080
- Gateway uses Spring Cloud Gateway Server Web MVC
- Routes are configured in application.properties

## Requirements
- JDK 17 or newer
- Maven 3.9+ OR use Maven Wrapper if generated locally
- Internet access for Maven to download dependencies

## Run

Open 3 terminals.

### Terminal 1
cd student-service
mvn spring-boot:run

### Terminal 2
cd course-service
mvn spring-boot:run

### Terminal 3
cd api-gateway
mvn spring-boot:run

## Test directly
Student:
http://localhost:8081/api/students/S101

Course:
http://localhost:8082/api/courses/C101

## Final Gateway tests
Use port 8080 as required by the practical:

http://localhost:8080/api/students/S101

Expected:
{"studentId":"S101","name":"Amit","course":"Java Full Stack"}

http://localhost:8080/api/courses/C101

Expected:
{"courseId":"C101","courseName":"Java Full Stack","duration":"6 Months"}

## Important
Do not run another application on ports 8080, 8081, or 8082.
