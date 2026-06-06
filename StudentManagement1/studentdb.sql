CREATE DATABASE studentdb;

USE studentdb;

CREATE TABLE students(
                         id INT AUTO_INCREMENT PRIMARY KEY,
                         name VARCHAR(100),
                         email VARCHAR(100),
                         password VARCHAR(100),
                         course VARCHAR(100),
                         mobile VARCHAR(15)
);

INSERT INTO students(name,email,password,course,mobile)
VALUES
    ('Varsha Omar','varsha@gmail.com','12345','BCA','9876543210'),
    ('Rahul Sharma','rahul@gmail.com','12345','BTech','9876543211'),
    ('Priya Singh','priya@gmail.com','12345','BCA','9876543212'),
    ('Aman Verma','aman@gmail.com','12345','BSc','9876543213'),
    ('Neha Gupta','neha@gmail.com','12345','BCom','9876543214'),
    ('Hratika Verma','hratika@gmail.com','12345','BCA','9876543217');