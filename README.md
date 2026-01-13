# Employee Management System (Backend)

This is a mini project of an **Employee Management System** built using **Java Spring Boot** and **MySQL**. It supports full CRUD operations, database auditing with triggers, and stored procedures.

##  Features
* **Employee Management**: Add, update, delete, and list employees.
* **Database Constraints**: Ensures data integrity (Unique emails, Salary > 0).
* **Auditing**: Automatically tracks employee insertions using **MySQL Triggers**.
* **Stored Procedures**: Custom SQL procedures for high-level data retrieval.
* **REST API**: Ready-to-use endpoints for frontend integration.

## Technologies Used
* **Backend:** Java, Spring Boot, Spring Data JPA
* **Database:** MySQL Workbench
* **Tools:** Maven, Lombok, Postman (for testing)

## Database Setup
1. Open MySQL Workbench.
2. Run the following commands to create the database:
   ```sql
   CREATE DATABASE EmployeeMS;
