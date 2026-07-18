# 🎓 Student Placement Management System

A desktop-based **Student Placement Management System** developed using **Java Swing, JDBC, and MySQL**. The application provides separate interfaces for **Students** and **Administrators** to manage placement activities efficiently.

---

## 📌 Features

### 👨‍🎓 Student Module
- Student Registration
- Student Login
- View Companies
- View Available Jobs
- Apply for Jobs
- View My Applications
- Logout

### 👨‍💼 Admin Module
- Admin Login
- Add Company
- Delete Company
- View Companies
- Add Job
- Update Application Status
- View Placement Statistics
- Logout

---

## 🛠️ Technologies Used

- Java
- Java Swing (GUI)
- JDBC
- MySQL
- MySQL Connector/J
- VS Code

---

## 📂 Project Structure

```
StudentPlacementManagementSystem
│
├── src
│   ├── dao
│   ├── db
│   ├── gui
│   ├── model
│   ├── dashboard
│   └── Main.java
│
├── lib
│   └── mysql-connector-j-9.6.0.jar
│
├── database
│   └── placement_db.sql
│
├── screenshots
│
└── README.md
```

---

## 🗄️ Database

Database Name:

```
placement_db
```

Tables:

- Student
- Company
- Job
- Application
- Admin

---

## 🖥️ Application Screenshots

### Login Page

![Login](screenshots/login.png)

---

### Student Dashboard

![Student Dashboard](screenshots/student_dashboard.png)

---

### Admin Dashboard

![Admin Dashboard](screenshots/admin_dashboard.png)

---

### View Companies

![Companies](screenshots/companies.png)

---

### Available Jobs

![Jobs](screenshots/jobs.png)

---

### My Applications

![Applications](screenshots/my_applications.png)

---

### Placement Statistics

![Statistics](screenshots/placement_statistics.png)

---

## 🚀 How to Run

### 1. Clone the Repository

```bash
git clone https://github.com/YOUR_USERNAME/StudentPlacementManagementSystem.git
```

---

### 2. Import the Database

Open MySQL Workbench and execute:

```
database/placement_db.sql
```

---

### 3. Add JDBC Driver

Place

```
mysql-connector-j-9.6.0.jar
```

inside the **lib** folder.

---

### 4. Compile

```
javac -cp ".;lib/mysql-connector-j-9.6.0.jar" src/**/*.java
```

---

### 5. Run

```
java Main
```

---

## ✨ Future Enhancements

- Resume Upload
- Search & Filter Jobs
- Email Notifications
- Password Encryption
- Admin Analytics Dashboard
- Export Reports to PDF
- Cloud Database Support

---

## 👩‍💻 Author

**Sridurgadevi A**

---

## 📜 License

This project is developed for educational purposes.