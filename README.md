# Java Full Stack Backend – Authentication Project

This project is a backend application developed using **Java and Spring Boot** as part of my internship learning experience.

The main focus of this project is to understand **backend development**, **APIs**, **authentication**, and **database integration** using MySQL.

---

## Technologies Used
- Java 17
- Spring Boot
- Spring Security
- JWT (JSON Web Token)
- MySQL
- Maven
- Postman
- Git & GitHub

---

## Project Features
- User Registration
- User Login
- Role-based users (User / Recruiter / Job Seeker)
- Password encryption using BCrypt
- REST APIs using Spring Boot
- MySQL database integration
- API testing using Postman

---

## Project Structure
src/main/java
└── com.zidio_connection
├── Controller
├── DTO
├── Entity
├── Enum
├── Repository
├── Security
└── Service

---

## Authentication Flow
1. User registers with username, email, password, and role
2. Password is encrypted using BCrypt
3. User logs in using credentials
4. JWT token is generated after successful login
5. Token is used to access secured APIs

---

## API Testing
- APIs were tested using **Postman**
- POST requests were used for login and registration
- Unauthorized access returns **401 error**, which is handled by Spring Security

---

## Database
- MySQL is used as the backend database
- Hibernate/JPA is used for ORM
- User details are stored securely in the database

---

## How to Run the Project
1. Clone the repository
2. Open the project in IntelliJ IDEA
3. Configure MySQL details in `application.properties`
4. Run the Spring Boot main application
5. Test APIs using Postman on `http://localhost:8080`

---

## Learning Outcomes
- Understanding Spring Boot project structure
- Working with REST APIs
- Implementing authentication and authorization
- Integrating MySQL with Spring Boot
- Using GitHub for version control

---

## Note
This project was developed for learning purposes to gain hands-on experience in Java backend development.
