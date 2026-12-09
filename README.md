# Student Management System

A simple Java-based web application that allows users to register student information and store it in a MySQL database.

## 🚀 Features

- Student registration form
- Collects student name, email, age, gender, and address
- Stores student information in a MySQL database
- Displays registration success and failure pages
- Uses JDBC for database connectivity
- Uses PreparedStatement for SQL operations

## 🛠️ Technologies Used

- **Java** – Backend development
- **Java Servlets** – Handling HTTP requests
- **JSP** – Dynamic web pages
- **HTML/CSS** – Frontend
- **JDBC** – Database connectivity
- **MySQL** – Database
- **Apache Tomcat** – Web application server
- **Eclipse IDE** – Development environment

## 📂 Project Structure

```text
StudentManagementSystem/
├── src/
│   └── com/
│       └── student/
│           ├── JdbcUtill.java
│           ├── Model.java
│           └── Register.java
├── WebContent/
│   ├── index.html
│   ├── Success.jsp
│   └── Failure.jsp
└── README.md
```

## 🗄️ Database Setup

Create a MySQL database:

```sql
CREATE DATABASE jdbclearning;

USE jdbclearning;
```

Create the students table:

```sql
CREATE TABLE students (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    email VARCHAR(100),
    age INT,
    gender VARCHAR(20),
    address VARCHAR(255)
);
```

## ⚙️ Configuration

1. Install and configure MySQL.
2. Add MySQL Connector/J to the project.
3. Configure the database URL, username, and password in `JdbcUtill.java`.
4. Configure Apache Tomcat in Eclipse.
5. Run the project on the server.

## ▶️ How to Run

1. Clone this repository:

```bash
git clone https://github.com/samarpanbhujel/Student-Management-System.git
```

2. Open the project in Eclipse IDE.
3. Configure the MySQL database.
4. Run the project using Apache Tomcat.
5. Open the application in your browser.

## 📸 Screenshots

### Registration Form
![Registration Form](screenshots/registration.png)

### Successful Registration
![Success Page](screenshots/success.png)

### Database
![Failure Page](screenshots/database.png)


## 🎯 Learning Objectives

This project was built to practice:

- Java Servlet fundamentals
- Handling HTML form submissions
- HTTP request and response handling
- JDBC database connectivity
- SQL INSERT operations
- Separating application logic using a model class

## 👨‍💻 Author

**Samarpan Bhujel**

- GitHub: [@samarpanbhujel](https://github.com/samarpanbhujel)

---

*This project is part of my journey toward becoming a Java Backend Developer.*
