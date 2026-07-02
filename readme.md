# 🎓 Smart Student Assignment Submission Management System (SSAMS)

## 📖 Project Overview

The **Smart Student Assignment Submission Management System (SSAMS)** is a desktop-based application developed using **Java**, **Java Swing**, **JDBC**, **MySQL**, and **Maven**.

The system is designed to simplify academic assignment management by providing a centralized platform for administrators, lecturers, and students. It allows users to manage students, courses, assignments, submissions, reviews, and reports through a user-friendly graphical interface.

This project was developed as part of the **Object Oriented Programming** course at **Nusa Putra University**.

---

# 🚀 Technologies Used

- Java
- Java Swing
- JDBC
- MySQL
- Maven
- Git & GitHub
- iText PDF

---

# 📂 Project Structure

```
SSAMS
│
├── src
│   └── main
│       └── java
│           └── com
│               └── ssams
│                   ├── database
│                   ├── gui
│                   ├── model
│                   ├── service
│                   ├── Session.java
│                   ├── Main.java
│                   └── App.java
│
├── uploads
├── pom.xml
└── README.md
```

---

# 👥 User Roles

The system supports three different user roles:

### 👨‍💼 Administrator

- Manage Students
- Manage Courses
- Manage Assignments
- Review Submissions
- Generate Reports

### 👨‍🏫 Lecturer

- Manage Assignments
- Review Student Submissions
- Grade Assignments
- Generate Reports

### 👨‍🎓 Student

- View Assignments
- Upload Assignment Files
- View Results and Feedback

---

# ⭐ Main Features

### 🔐 Authentication

- Secure Login
- Role-Based Access Control
- Session Management

### 👨‍🎓 Student Management

- Add Student
- Update Student
- Delete Student
- View Students

### 📚 Course Management

- Add Course
- Update Course
- Delete Course
- View Courses

### 📝 Assignment Management

- Create Assignments
- Update Assignments
- Delete Assignments
- View Assignment List

### 📤 Assignment Submission

- Upload Assignment Files
- View Submitted Assignments

### 📋 Submission Review

- Open Submitted Files
- Grade Assignments
- Provide Feedback

### 📊 Reports

- Student Reports
- PDF Export
- CSV Export

---

# 🔄 System Workflow

```
User Login
     │
     ▼
Authentication
     │
     ▼
Dashboard
     │
 ┌───┼───────────────┐
 │   │               │
 ▼   ▼               ▼
Admin Lecturer    Student
 │      │             │
 ▼      ▼             ▼
Manage Review    Submit
Data   Work      Assignment
 │      │             │
 └──────┼─────────────┘
        ▼
     Database
        │
        ▼
      Reports
```

---

# 🗄 Database

**Database Name**

```
ssams
```

### Main Tables

- users
- students
- courses
- assignments
- submissions

---

# 📸 System Screenshots

## Login

> *(Insert Login Screenshot Here)*

---

## Administrator Dashboard

> *(Insert Administrator Dashboard Screenshot Here)*

---

## Student Management

> *(Insert Student Management Screenshot Here)*

---

## Course Management

> *(Insert Course Management Screenshot Here)*

---

## Assignment Management

> *(Insert Assignment Management Screenshot Here)*

---

## Reports

> *(Insert Reports Screenshot Here)*

---

## Lecturer Dashboard

> *(Insert Lecturer Dashboard Screenshot Here)*

---

## Submission Review

> *(Insert Submission Review Screenshot Here)*

---

## Student Dashboard

> *(Insert Student Dashboard Screenshot Here)*

---

## My Assignments

> *(Insert My Assignments Screenshot Here)*

---

## My Results

> *(Insert My Results Screenshot Here)*

---

# ⚙️ Installation

Clone the repository:

```bash
git clone https://github.com/Oumar2025/SSAMS.git
```

Open the project using **Visual Studio Code** or your preferred Java IDE.

Compile the project:

```bash
mvn clean compile
```

Run the application:

```bash
mvn exec:java "-Dexec.mainClass=com.ssams.Main"
```

---

# 🛠 Requirements

- Java JDK 8 or later
- Maven
- MySQL
- Visual Studio Code (or IntelliJ IDEA / Eclipse)

---

# 🚀 Future Improvements

- Email Notifications
- Cloud Storage Integration
- Mobile Application
- Online Deployment
- Analytics Dashboard
- Multi-language Support

---

# 👨‍💻 Authors

### Prepared By

- **FOFANA OUMAROU**
- **IBRAHIMA DRAME**

**Course:** Object Oriented Programming

**Lecturers:**

- ALUN SUJJADA, S.Kom., M.T
- NUGRAHA, M.Kom

**University:**

Nusa Putra University

---

# 📄 License

This project was developed for educational purposes as part of the **Object Oriented Programming** course at **Nusa Putra University**.