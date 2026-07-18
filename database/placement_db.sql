CREATE DATABASE placement_db;

USE placement_db;

CREATE TABLE Student (
    student_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(100) NOT NULL,
    phone VARCHAR(15),
    department VARCHAR(50),
    cgpa DECIMAL(3,2),
    graduation_year INT,
    resume_path VARCHAR(255)
);
SHOW TABLES;

CREATE TABLE Admin (
    admin_id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(100) NOT NULL
);

CREATE TABLE Company (
    company_id INT AUTO_INCREMENT PRIMARY KEY,
    company_name VARCHAR(100) NOT NULL,
    location VARCHAR(100),
    package DECIMAL(8,2)
);

CREATE TABLE Job (
    job_id INT AUTO_INCREMENT PRIMARY KEY,
    company_id INT,
    job_role VARCHAR(100),
    min_cgpa DECIMAL(3,2),
    vacancies INT,
    last_date DATE,
    FOREIGN KEY (company_id)
    REFERENCES Company(company_id)
    ON DELETE CASCADE
);

CREATE TABLE Application (
    application_id INT AUTO_INCREMENT PRIMARY KEY,
    student_id INT,
    job_id INT,
    application_date DATE,
    status VARCHAR(30),

    FOREIGN KEY(student_id)
    REFERENCES Student(student_id)
    ON DELETE CASCADE,

    FOREIGN KEY(job_id)
    REFERENCES Job(job_id)
    ON DELETE CASCADE
);

INSERT INTO Admin(username,password)
VALUES('admin','admin123');

INSERT INTO Student
(name,email,password,phone,department,cgpa,graduation_year,resume_path)
VALUES
('Rahul','rahul@gmail.com','12345','9876543210','CSE',8.45,2026,'resume/rahul.pdf'),

('Priya','priya@gmail.com','12345','9876501234','IT',9.12,2026,'resume/priya.pdf'),

('Karthik','karthik@gmail.com','12345','9876512345','ECE',7.60,2026,'resume/karthik.pdf');


INSERT INTO Company
(company_name,location,package)
VALUES
('TCS','Chennai',3.60),
('Infosys','Bangalore',4.20),
('Zoho','Chennai',7.50);
INSERT INTO Job
(company_id,job_role,min_cgpa,vacancies,last_date)
VALUES
(1,'Software Engineer',7.00,100,'2026-12-31'),

(2,'System Engineer',6.50,80,'2026-12-20'),

(3,'Java Developer',8.50,25,'2026-12-15');

INSERT INTO Application
(student_id,job_id,application_date,status)
VALUES
(1,1,CURDATE(),'Applied'),

(2,3,CURDATE(),'Shortlisted');

SELECT * FROM Student;
SELECT * FROM Company;
SELECT * FROM Job;
SELECT * FROM Application;
SELECT * FROM Admin;