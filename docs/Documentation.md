# 📚 Advanced Library Management System Documentation

## 1. Introduction

The Advanced Library Management System is a Java desktop application developed to automate library management operations.

Traditional library management can involve manual record maintenance, book availability tracking, member registration, and borrowing records. Managing these operations manually can become difficult as the number of books and members increases.

This application provides a centralized graphical system for managing books, members, borrowing transactions, returns, dashboard statistics, and library reports.

The system is developed using Java, Java Swing, JDBC, and MySQL.

---

## 2. Project Objective

The main objective of this project is to develop a structured Library Management System using Java and relational database technologies.

The project focuses on implementing Object-Oriented Programming concepts, graphical user interface development, JDBC database connectivity, layered software architecture, DAO design patterns, and business logic separation.

The system aims to reduce manual library operations and provide an organized method for maintaining library information.

---

## 3. Scope of the System

The system is designed for administrators responsible for managing library operations.

The application supports administrator authentication, book management, member management, borrowing operations, return operations, book availability tracking, overdue monitoring, and report generation.

The current version is a desktop application intended for educational and small-scale library management purposes.

---

## 4. Technologies Used

### Java

Java is used as the primary programming language for developing the application.

It provides Object-Oriented Programming features, exception handling, collections, and database integration capabilities.

### Java Swing

Java Swing is used to develop the graphical user interface.

The application contains multiple frames and panels for different library operations.

### JDBC

Java Database Connectivity is used to establish communication between the Java application and the MySQL database.

JDBC allows the application to execute SQL queries and process database results.

### MySQL

MySQL is used as the relational database management system.

It stores users, books, members, and transaction records.

### IntelliJ IDEA

IntelliJ IDEA is used as the development environment for creating, organizing, building, and running the project.

### Git and GitHub

Git is used for version control.

GitHub is used to store and maintain the project repository.

---

## 5. System Architecture

The project follows a layered architecture.

The major layers are Model, DAO, Service, GUI, and Utility.

### 5.1 Model Layer

The Model Layer represents the main application entities.

The Book model stores book information.

The Member model stores library member information.

The Transaction model stores borrowing and returning information.

The User model stores administrator login information.

### 5.2 DAO Layer

DAO stands for Data Access Object.

The DAO Layer manages direct communication with the MySQL database.

BookDAO manages book database operations.

MemberDAO manages member database operations.

TransactionDAO manages borrowing and return transaction operations.

UserDAO manages administrator authentication.

The DAO layer separates SQL operations from the graphical user interface and business logic.

### 5.3 Service Layer

The Service Layer contains the business logic of the application.

LibraryService manages book borrowing and returning operations.

It validates books, members, availability, and active transactions.

ReportService retrieves library statistics and generates reports.

### 5.4 GUI Layer

The GUI Layer provides the graphical interface of the application.

LoginFrame provides administrator authentication.

MainFrame acts as the main application window.

DashboardPanel displays library statistics.

BookPanel manages book operations.

MemberPanel manages library members.

TransactionPanel manages borrowing and returning.

ReportPanel displays library reports.

### 5.5 Utility Layer

The Utility Layer contains common reusable functionality.

DatabaseConnection manages the MySQL database connection.

ValidationUtils provides input validation functionality.

---

## 6. Database Design

The application uses the `library_db` MySQL database.

The database contains four primary tables.

### 6.1 Users Table

The users table stores administrator authentication information.

Main fields include ID, username, password, and role.

The default administrator account uses the username `admin`.

### 6.2 Books Table

The books table stores information about library books.

Book information includes database ID, ISBN, title, author, genre, publication year, total quantity, and available quantity.

The available quantity is updated when books are borrowed or returned.

### 6.3 Members Table

The members table stores registered library member information.

Member information includes database ID, member ID, name, email, phone number, address, account status, and joining date.

Only active members are allowed to borrow books.

### 6.4 Transactions Table

The transactions table stores book borrowing and return records.

Transaction information includes transaction ID, book ID, member ID, borrow date, due date, return date, and transaction status.

The table is connected to books and members through database relationships.

---

## 7. Authentication Module

The application starts with the Login window.

The administrator enters a username and password.

The UserDAO verifies the credentials using the users table.

If the credentials are valid, the MainFrame is opened.

If the credentials are invalid, an error message is displayed.

The default administrator credentials are:

Username: admin

Password: admin123

Role: ADMIN

---

## 8. Dashboard Module

The Dashboard provides a summary of current library information.

The dashboard displays the total number of books, total registered members, currently borrowed books, and overdue books.

ReportService retrieves these values directly from the database.

The dashboard provides administrators with a quick overview of library activity.

---

## 9. Book Management Module

The Book Management module manages the library book collection.

Administrators can add new books to the database.

Existing books can be searched using book information.

Book records can be updated when information changes.

Books can also be deleted from the system.

The application tracks both total quantity and available quantity.

This allows the system to determine whether a book can currently be borrowed.

---

## 10. Member Management Module

The Member Management module manages library users.

Administrators can register new members.

Existing members can be searched, updated, or deleted.

Each member has an account status.

The LibraryService verifies the member status before allowing a borrowing transaction.

Inactive members cannot borrow books.

---

## 11. Borrowing Process

The borrowing process begins when an administrator selects a book and a member.

The system checks whether the selected book exists.

The system checks whether the selected member exists.

The member account must be active.

The selected book must have an available quantity greater than zero.

The system also checks whether the member has already borrowed the same book in an active transaction.

If all validations are successful, a new borrowing transaction is created.

The borrowing date is set to the current date.

The due date is automatically generated fourteen days after the borrowing date.

The transaction status is set to BORROWED.

The available book quantity is decreased by one.

---

## 12. Return Process

The return process uses the borrowing transaction ID.

The system verifies that the transaction exists.

The system checks whether the book has already been returned.

If the transaction is active, the return date is updated to the current date.

The transaction status is changed to RETURNED.

The available book quantity is increased by one.

If the return date is later than the due date, the system calculates the number of overdue days.

---

## 13. Report Module

The Report Module provides useful information about library operations.

### Library Summary

The library summary displays total books, total members, borrowed books, and overdue books.

### Overdue Book Report

The overdue report displays books that have passed their due date and have not been returned.

The report includes transaction, book, member, borrowing date, and due-date information.

### Book Availability Report

The availability report displays book quantity and availability information.

It also calculates the number of borrowed copies using the total quantity and available quantity.

---

## 14. Validation

Validation is an important part of the application.

The application verifies required input fields before processing operations.

Book availability is checked before borrowing.

Member status is checked before borrowing.

Duplicate active borrowing is prevented.

Transactions are validated before returning books.

Database errors are handled using exception handling.

---

## 15. Exception Handling

The application uses Java exception handling to manage database and application errors.

SQL exceptions are handled in DAO and service classes.

Database connection errors are displayed in the application console.

Invalid operations return meaningful messages to the graphical interface.

This prevents unexpected application termination during common errors.

---

## 16. Project Structure

The project is divided into multiple packages.

The `dao` package contains database access classes.

The `gui` package contains Swing frames and panels.

The `model` package contains application entities.

The `service` package contains business logic.

The `util` package contains database and validation utilities.

The `database` directory contains the SQL database script.

The `docs` directory contains project documentation and screenshots.

The `tests` directory is reserved for application testing.

---

## 17. Advantages of the System

The system reduces manual library record management.

It provides centralized book and member information.

Book availability is automatically maintained.

Borrowing and return records are stored in a relational database.

The application provides a graphical interface for easier operation.

The layered architecture improves project organization and maintainability.

The DAO pattern separates database operations from business logic.

---

## 18. Limitations

The application currently supports a basic administrator authentication system.

Passwords are stored directly in the database for educational purposes.

The application is designed as a desktop system.

The system does not currently provide online member access.

Fine calculation and online payments are not implemented.

Email notifications are not available.

---

## 19. Future Enhancements

Future versions of the system can include password hashing and improved authentication.

Multiple user roles can be introduced for administrators, librarians, and students.

A fine calculation system can be added for overdue books.

Email notifications can remind members about due dates.

PDF and Excel report generation can be implemented.

Barcode and QR code scanning can simplify book management.

A Spring Boot REST API can replace direct desktop database communication.

A React or Angular frontend can be developed for web access.

Cloud database deployment can provide remote library access.

---

## 20. Conclusion

The Advanced Library Management System demonstrates the development of a structured Java database application.

The project integrates Java Swing, JDBC, and MySQL to provide a complete graphical library management solution.

The layered architecture separates graphical interfaces, database operations, business logic, and application models.

The system successfully manages books, members, borrowing transactions, returns, availability tracking, dashboard statistics, and reports.

The project provides practical experience with Java Object-Oriented Programming, relational databases, JDBC, GUI development, DAO architecture, service-layer design, and software project organization.

---

## Author

Om Mishra

B.Tech Computer Science and Engineering

Specialization in Artificial Intelligence and Machine Learning