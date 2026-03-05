📘 Spring Boot REST API Practice
📌 Project Overview

This project was created to learn and practice Spring Boot REST API development.
It includes two simple backend APIs:

Student Management API

Hospital Patient Management API

The goal of this project is to understand the Spring Boot architecture, including:

Controller Layer

Repository Layer

Entity Layer

REST API creation

Database integration using Spring Data JPA

Testing APIs using Postman

🛠️ Technologies Used

Java 17

Spring Boot

Spring Web

Spring Data JPA

MySQL

Maven

Postman

IntelliJ IDEA

📂 Project Structure
src/main/java/com/example/demo
│
├── controller
│   ├── StudentController.java
│   └── PatientController.java
│
├── entity
│   ├── Student.java
│   └── Patient.java
│
├── repository
│   ├── StudentRepository.java
│   └── PatientRepository.java
│
└── DemoApplication.java
🧑‍🎓 Student API

This API allows basic operations on student data.

Endpoints
Get All Students
GET /students
Add Student
POST /students

Example Request Body:

{
  "name": "Rahul",
  "age": 21,
  "course": "Computer Science"
}
🏥 Hospital Patient API

This API manages patient information in a hospital system.

Endpoints
Get All Patients
GET /patients
Add Patient
POST /patients

Example Request Body:

{
  "name": "Anita",
  "age": 45,
  "disease": "Fever",
  "doctor": "Dr. Sharma"
}
🗄️ Database Configuration

The project connects to a MySQL database using Spring Data JPA.

Example configuration in application.properties:

spring.datasource.url=jdbc:mysql://localhost:3306/demo_db
spring.datasource.username=root
spring.datasource.password=yourpassword

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
🚀 How to Run the Project

Clone the repository

git clone https://github.com/yourusername/your-repository-name.git

Open the project in IntelliJ IDEA

Configure your MySQL database

Run the application

DemoApplication.java

Test APIs using Postman

🎯 Learning Outcome

Through this project I learned:

How to build REST APIs using Spring Boot

How Controller, Entity, and Repository layers interact

How to connect Spring Boot with MySQL

How to test APIs using Postman

Basic backend project structure

👩‍💻 Author

Pragathi Vaishnavi
Aspiring Developer | Spring Boot Learner
