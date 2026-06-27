# 🎓 Student Scholarship and Academic Management System (SSAMS)

## 📖 Overview

The **Student  Management System (SSAMS)** is a Java desktop application developed using **Java Swing**, **JDBC**, **MySQL**, and **Maven**.

The purpose of the system is to help educational institutions manage students, courses, scholarships, and academic records through a user-friendly graphical interface.

This project is being developed as a university Software Engineering project and follows Object-Oriented Programming (OOP) principles with a layered architecture.

---

# 🚀 Technologies Used

- Java 8+
- Java Swing (GUI)
- JDBC
- MySQL 9.x
- Maven
- VS Code
- Git
- GitHub

---

# 📂 Project Structure


### Home Page
![Project](Image/Folders.png)

```
SSAMS
│
├── src
│   └── main
│       └── java
│           └── com
│               └── ssams
│                   │
│                   ├── database
│                   │     DatabaseManager.java
│                   │
│                   ├── gui
│                   │     LoginFrame.java
│                   │     DashboardFrame.java
│                   │     StudentManagementFrame.java
│                   │     CourseManagementFrame.java
│                   │
│                   ├── model
│                   │     User.java
│                   │     Student.java
│                   │     Course.java
│                   │
│                   ├── service
│                   │     LoginService.java
│                   │     StudentService.java
│                   │     CourseService.java
│                   │
│                   └── Main.java
│
├── pom.xml
└── README.md
```

# UI Images

## Home Page
![Project](Image/homepage.png)

## Login
![Project](Image/ssamsLogin.png)

## Dashboard
![Project](Image/dashboard.png)

## Student
![Project](Image/StudentManegement.png)

## CouresManagement.png
![Project](Image/CouresManagement.png)


## Structer
![Project](Image/AssignmentManagement.png)

---




# 🗄 Database

Database Name

```
ssams
```

Current Tables

```
users
students
courses
```

---

# ✨ Features Implemented

## Authentication

- Login Screen
- Username & Password Validation
- Database Authentication

---

## Dashboard

- Main Dashboard
- Navigation Buttons
- Open Student Management
- Open Course Management

---

## Student Management

Current Features

- Add Student
- View Students
- Update Student
- Delete Student
- JTable Display
- Automatic Refresh
- Clear Form

Student Information

- Student Number
- Name
- Email
- Course ID

---

## Course Management

Current Features

- Add Course

In Progress

- View Courses
- Update Course
- Delete Course

---

## Database Connectivity

- JDBC Connection
- Connection Pooling Ready
- Automatic Close Connection
- Exception Handling

---

# 🧱 Architecture

The project follows a layered architecture.

```
GUI
 ↓
Service
 ↓
Database Manager
 ↓
MySQL Database
```

Models are used for data representation.

```
GUI
 ↓
Model
 ↓
Service
 ↓
Database
```

---

# 🛠 Development Progress

## Phase 1

✔ Project Setup

✔ Maven Configuration

✔ Package Structure

✔ Database Connection

---

## Phase 2

✔ Login System

✔ Dashboard

---

## Phase 3

✔ Student CRUD

- Create
- Read
- Update
- Delete

---

## Phase 4

🔄 Course CRUD

Completed

- Add Course

Remaining

- View Course
- Update Course
- Delete Course

---

## Future Work

- Reports
- Statistics Dashboard
- Input Validation
- UI Improvements

---

# ▶ Running the Project

Clone repository

```bash
git clone https://github.com/YOUR_USERNAME/SSAMS.git
```

Open project

```
VS Code
```

Compile

```bash
mvn clean compile
```

Run

```bash
mvn exec:java "-Dexec.mainClass=com.ssams.Main"
```

---

# 🗄 MySQL Configuration

Database

```
ssams
```

Example

```java
URL = jdbc:mysql://localhost:6630/ssams

USER = root

PASSWORD = ********
```

---

# 📷 Screenshots

Login Screen

*(Add Screenshot)*

Dashboard

*(Add Screenshot)*

Student Management

*(Add Screenshot)*

Course Management

*(Add Screenshot)*

---

# 📌 Current Status

Project Completion

Approximately **80%**

Completed

- Database Connection
- Login
- Dashboard
- Student CRUD
- Course Add

Currently Working On

- Complete Course CRUD

Next Milestones

- Reports
- Statistics Dashboard
- Validation

---

# 👨‍💻 Author

FOFANA OUMARA

Bachelor of Information Technology

Nusa Putra University

Indonesia

---

# 📄 License

This project is developed for educational purposes.