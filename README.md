# 🎓 Student Management System

> A Java-based console application to manage student records efficiently with database integration.

---

## 📌 Overview

The Student Management System is a Java-based application designed to manage student data such as personal details and course information. This project was developed as part of the BYOP assignment to apply core programming concepts in a real-world scenario.

The system provides a menu-driven interface where users can perform operations like adding, viewing, searching, updating, and deleting student records. The data is stored permanently using a MySQL database through JDBC.

---

## 🚀 Features

* ➕ Add new student records
* 📋 View all students
* 🔍 Search student by ID
* ✏️ Update student details
* ❌ Delete student records
* 💾 Data stored permanently using MySQL database
* ⚙️ Automatic database table creation (no manual table setup required)
* 🧭 User-friendly menu-driven interface
* 🔐 Input validation for better stability

---

## 🛠️ Technologies Used

* Java
* Object-Oriented Programming (OOP)
* Java Collections Framework
* Exception Handling
* JDBC (Java Database Connectivity)
* MySQL Database

---

## 📂 Project Structure

Student-Management-System/
│
├── lib/
│   └── mysql-connector-j-9.6.0.jar
│
├── src/
│   ├── model/
│   │   └── Student.java
│   │
│   ├── service/
│   │   └── StudentService.java
│   │
│   ├── util/
│   │   └── DBConnection.java
│   │
│   ├── main/
│   │   └── Main.java
│
├── README.md

---

## ▶️ How to Run

1. Navigate to the src folder:
   cd src

2. Compile:
   javac -cp ".;../lib/mysql-connector-j-9.6.0.jar" model/*.java service/*.java util/*.java main/*.java

3. Run:
   java -cp ".;../lib/mysql-connector-j-9.6.0.jar" main.Main

---

## 🗄️ Database Setup

The application automatically creates the required table if it does not exist.

You only need to create the database once:

```sql
CREATE DATABASE student_db;
```

---

## 🧠 Concepts Applied

* Object-Oriented Programming (OOP)
* Encapsulation using getters/setters
* Collections Framework
* Exception Handling
* JDBC for database connectivity
* Modular programming using packages

---

## ⚠️ Limitations

* Console-based interface (no GUI)
* Requires MySQL setup
* No authentication system

---

## 🛠️ Troubleshooting

### ❌ Database Connection Failed

* Ensure MySQL service is running (MySQL80)

### ❌ ClassNotFoundException: com.mysql.cj.jdbc.Driver

* Check if mysql-connector-j-9.6.0.jar is in lib folder
* Verify classpath during compile and run

### ❌ Access Denied Error

* Check MySQL password in DBConnection.java

---

## 🔮 Future Improvements

* Add GUI using JavaFX or Swing
* Implement login/authentication system
* Add advanced filtering and sorting
* Deploy as a full-stack application

---

## 🙋‍♂️ Author

**Aditya Saini**
BTech CSE (AI & ML)
VIT Bhopal

---

## ⭐ Conclusion

This project demonstrates how Java concepts can be applied to build a real-world application with database integration and error handling.
