CREATE DATABASE IF NOT EXISTS library_db;

USE library_db;

CREATE TABLE users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(100) NOT NULL,
    role VARCHAR(20) NOT NULL
);

CREATE TABLE books (
    id INT PRIMARY KEY AUTO_INCREMENT,
    isbn VARCHAR(50) UNIQUE NOT NULL,
    title VARCHAR(200) NOT NULL,
    author VARCHAR(150) NOT NULL,
    genre VARCHAR(100),
    year INT,
    quantity INT NOT NULL,
    available INT NOT NULL
);

CREATE TABLE members (
    id INT PRIMARY KEY AUTO_INCREMENT,
    member_id VARCHAR(20) UNIQUE NOT NULL,
    name VARCHAR(150) NOT NULL,
    email VARCHAR(150) UNIQUE NOT NULL,
    phone VARCHAR(15),
    address VARCHAR(255),
    status VARCHAR(20) DEFAULT 'Active',
    join_date DATE NOT NULL
);

CREATE TABLE transactions (
    id INT PRIMARY KEY AUTO_INCREMENT,
    book_id INT NOT NULL,
    member_id INT NOT NULL,
    borrow_date DATE NOT NULL,
    due_date DATE NOT NULL,
    return_date DATE,
    status VARCHAR(20) NOT NULL,

    FOREIGN KEY (book_id)
        REFERENCES books(id),

    FOREIGN KEY (member_id)
        REFERENCES members(id)
);

INSERT INTO users (
    username,
    password,
    role
)
VALUES (
    'admin',
    'admin123',
    'ADMIN'
);

INSERT INTO books (
    isbn,
    title,
    author,
    genre,
    year,
    quantity,
    available
)
VALUES
(
    '9780134685991',
    'Effective Java',
    'Joshua Bloch',
    'Programming',
    2018,
    10,
    10
),
(
    '9780132350884',
    'Clean Code',
    'Robert C. Martin',
    'Programming',
    2008,
    8,
    8
),
(
    '9780262033848',
    'Introduction to Algorithms',
    'Thomas Cormen',
    'Computer Science',
    2009,
    5,
    5
);

INSERT INTO members (
    member_id,
    name,
    email,
    phone,
    address,
    status,
    join_date
)
VALUES
(
    'M001',
    'Alice Johnson',
    'alice@email.com',
    '9876543210',
    'Delhi',
    'Active',
    CURRENT_DATE
),
(
    'M002',
    'Bob Wilson',
    'bob@email.com',
    '8765432109',
    'Noida',
    'Active',
    CURRENT_DATE
);