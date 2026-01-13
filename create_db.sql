-- Create the database
CREATE DATABASE office_db;
USE office_db;

-- Create departments table first (since employees references it)
CREATE TABLE departments (
    dept_id INT PRIMARY KEY AUTO_INCREMENT,
    dept_name VARCHAR(100) NOT NULL
);

-- Create employees table
CREATE TABLE employees (
    emp_id INT PRIMARY KEY AUTO_INCREMENT,
    emp_name VARCHAR(150) NOT NULL,
    email VARCHAR(255) UNIQUE, -- Unique constraint
    city VARCHAR(100) DEFAULT 'Colombo', -- Default value
    salary DECIMAL(10, 2),
    dept_id INT,
    FOREIGN KEY (dept_id) REFERENCES departments(dept_id)
);

-- Create employee_audit table
CREATE TABLE employee_audit (
    audit_id INT PRIMARY KEY AUTO_INCREMENT,
    emp_id INT,
    action_type VARCHAR(50),
    action_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    details TEXT
);

-- Stored Procedure
DELIMITER //
CREATE PROCEDURE GetHighPaidEmployees()
BEGIN
    SELECT * FROM employees WHERE salary > 50000;
END //
DELIMITER ;
