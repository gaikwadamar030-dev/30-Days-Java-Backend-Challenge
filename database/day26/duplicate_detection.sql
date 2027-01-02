-- Day 26: SQL Duplicate Detection and Data Cleaning
-- Run once in a fresh database session (select a database in MySQL Workbench).
-- Temporary sample table avoids changing permanent data.
-- Open a new connection before running the entire script again.

CREATE TEMPORARY TABLE employees (
    id INTEGER PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    department VARCHAR(100) NOT NULL
);

INSERT INTO employees VALUES
    (101, 'Amar', 'amar@example.com', 'Engineering'),
    (102, 'Priya', 'priya@example.com', 'HR'),
    (103, 'Rahul', 'rahul@example.com', 'Engineering'),
    (104, 'Sneha', 'sneha@example.com', 'Finance'),
    (105, 'Rohan', 'rohan@example.com', 'HR'),
    (106, 'Amar', 'amar@example.com', 'Engineering'),
    (107, 'Priya', 'priya@example.com', 'HR');

-- 1. DISTINCT: Retrieve unique department names (3 rows).
SELECT DISTINCT department
FROM employees
ORDER BY department;

-- 2. GROUP BY + HAVING: Identify duplicate emails (2 groups).
SELECT email, COUNT(*) AS occurrences
FROM employees
GROUP BY email
HAVING COUNT(*) > 1
ORDER BY email;

-- 3. Deduplicated result: Keep the lowest employee ID per email (5 rows).
-- This SELECT is read-only. The original 7 records are preserved.
SELECT id, name, email
FROM employees
WHERE id IN (
    SELECT MIN(id) FROM employees
    GROUP BY email
)
ORDER BY id;

-- Expected output:
-- Unique departments: Engineering, Finance, HR
-- Duplicates: amar@example.com (2), priya@example.com (2)
-- Deduplicated employee IDs: 101, 102, 103, 104, 105
