CREATE DATABASE IF NOT EXISTS fsd2;
USE fsd2;

CREATE TABLE IF NOT EXISTS course (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL UNIQUE
);

CREATE TABLE IF NOT EXISTS course_student (
    id INT AUTO_INCREMENT PRIMARY KEY,
    roll_no VARCHAR(20) NOT NULL UNIQUE,
    name VARCHAR(100) NOT NULL,
    course_id INT NOT NULL,
    status VARCHAR(20) NOT NULL,  -- Active, Completed or Dropped
    FOREIGN KEY (course_id) REFERENCES course(id)
);

INSERT IGNORE INTO course (id, name) VALUES (1, 'BCA'), (2, 'BSc CS'), (3, 'MCA');

INSERT IGNORE INTO course_student (roll_no, name, course_id, status) VALUES
('101', 'Aarav Sharma', 1, 'Active'),
('102', 'Diya Patel', 2, 'Completed'),
('103', 'Rohan Kulkarni', 1, 'Dropped'),
('104', 'Sneha Joshi', 3, 'Active');
