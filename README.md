# 📚 Advanced Library Management System

A desktop-based Library Management System developed using Java, Java Swing, JDBC, and MySQL.

The application provides a graphical user interface for managing books, library members, borrowing and returning transactions, dashboard statistics, and library reports.

---

## 📌 Project Overview

The Advanced Library Management System is designed to automate common library operations.

The system allows an administrator to manage books and members, issue books, return borrowed books, monitor available books, track overdue transactions, and generate useful reports.

The project demonstrates the practical implementation of Java Object-Oriented Programming, GUI development, JDBC connectivity, DAO architecture, service-layer design, validation, and relational database management.

---

## ✨ Features

- Secure administrator login
- Graphical user interface using Java Swing
- Dashboard with library statistics
- Add new books
- View available books
- Search books
- Update book information
- Delete books
- Manage book quantity and availability
- Add library members
- Search members
- Update member information
- Delete members
- Track active and inactive members
- Borrow books
- Automatic due-date generation
- Return borrowed books
- Prevent duplicate active borrowing
- Automatic book availability updates
- Track overdue books
- Generate overdue book reports
- Generate book availability reports
- MySQL database integration
- JDBC-based database communication
- Input validation
- Layered project architecture

---

## 🛠️ Technologies Used

| Technology | Purpose |
| --- | --- |
| Java | Core application development |
| Java Swing | Graphical user interface |
| JDBC | Database connectivity |
| MySQL | Relational database |
| IntelliJ IDEA | Development environment |
| Git | Version control |
| GitHub | Source code repository |

---

## 📂 Project Structure

LibraryManagementSystemAdvanced

- database
    - library_db.sql
- docs
    - Screenshots
    - Documentation.md
- src
    - com.library
        - dao
            - BookDAO.java
            - MemberDAO.java
            - TransactionDAO.java
            - UserDAO.java
        - gui
            - BookPanel.java
            - DashboardPanel.java
            - LoginFrame.java
            - MainFrame.java
            - MemberPanel.java
            - ReportPanel.java
            - TransactionPanel.java
        - model
            - Book.java
            - Member.java
            - Transaction.java
            - User.java
        - service
            - LibraryService.java
            - ReportService.java
        - util
            - DatabaseConnection.java
            - ValidationUtils.java
        - Main.java
- tests
    - BookDAOTest.java
- .gitignore
- README.md

---

## 🏗️ System Architecture

The application follows a layered architecture.

### Model Layer

Contains the application data objects.

Main models include Book, Member, Transaction, and User.

### DAO Layer

The Data Access Object layer communicates directly with the MySQL database.

It performs database operations such as inserting, retrieving, updating, deleting, and searching records.

### Service Layer

Contains the main business logic of the application.

The service layer manages borrowing, returning, availability updates, overdue calculations, and report generation.

### GUI Layer

Provides the graphical user interface using Java Swing.

The GUI contains login, dashboard, book management, member management, transaction management, and report panels.

### Utility Layer

Contains common application utilities such as database connectivity and input validation.

---

## 🗄️ Database

The application uses a MySQL database named `library_db`.

The database contains the following tables:

| Table | Description |
| --- | --- |
| users | Stores administrator login details |
| books | Stores library book information |
| members | Stores library member information |
| transactions | Stores borrowing and return records |

The complete database structure and sample data are available in the `database/library_db.sql` file.

---

## 🔐 Default Login

Username: admin

Password: admin123

Role: ADMIN

---

## 📊 Dashboard

The dashboard displays important library statistics.

It provides information about total books, total members, currently borrowed books, and overdue books.

The statistics are retrieved dynamically from the MySQL database.

---

## 📖 Book Management

The Book Management module allows administrators to manage the library book collection.

Administrators can add books, search books, update book information, delete books, and monitor book availability.

Each book contains information such as ISBN, title, author, genre, publication year, quantity, and available quantity.

---

## 👥 Member Management

The Member Management module manages registered library members.

Administrators can add members, search members, update member information, delete members, and manage member status.

Member records contain member ID, name, email, phone number, address, status, and joining date.

---

## 🔄 Borrow and Return Management

The Transaction Management module manages book borrowing and returning operations.

When a book is borrowed, the system checks book availability and member status.

The system also prevents a member from borrowing the same book multiple times while an active borrowing transaction already exists.

A due date is automatically generated fourteen days after the borrowing date.

When a book is returned, the transaction status is updated and the available book quantity is automatically increased.

---

## 📈 Reports

The application provides library reports for monitoring operations.

Available reports include:

- Library summary
- Overdue book report
- Book availability report

Reports retrieve live information directly from the MySQL database.

---

## 🚀 How to Run

1. Install Java Development Kit.
2. Install MySQL Server.
3. Open the project in IntelliJ IDEA.
4. Add the MySQL Connector/J JDBC driver.
5. Create the `library_db` database.
6. Import the `database/library_db.sql` file.
7. Configure the MySQL username and password in `DatabaseConnection.java`.
8. Build the project.
9. Run `Main.java`.
10. Login using the default administrator account.

---

## 🎯 OOP Concepts Used

The project demonstrates several Java and software development concepts.

- Encapsulation
- Abstraction
- Object-oriented class design
- Separation of concerns
- Layered architecture
- Data Access Object pattern
- Service-layer pattern
- Object composition
- Exception handling
- Collection framework
- Java Swing event handling

---

## 🔒 Security Note

The current project stores the default administrator password directly in the database for educational purposes.

In a production application, passwords should be securely hashed using a strong password hashing algorithm.

---

## 🔮 Future Enhancements

- Password hashing
- Multiple administrator accounts
- Librarian user roles
- Student login system
- Fine calculation
- Email reminders
- PDF report generation
- Book reservation system
- Barcode scanning
- QR code integration
- Cloud database support
- REST API integration
- Spring Boot backend
- Web-based frontend

---

## 👨‍💻 Author

Om Mishra

B.Tech Computer Science and Engineering

Specialization in Artificial Intelligence and Machine Learning

---

## 📄 License

This project is developed for educational and learning purposes.