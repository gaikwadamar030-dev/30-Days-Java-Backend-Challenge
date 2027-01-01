-- Day 25: SQL JOINs - Employee Management System
-- Run once in a fresh database session (select a database in MySQL Workbench).
-- Temporary tables keep the sample data separate from permanent tables.
-- Open a new connection before running the entire script again.

CREATE TEMPORARY TABLE departments (
    id INTEGER PRIMARY KEY,
    name VARCHAR(100) NOT NULL
);

CREATE TEMPORARY TABLE employees (
    id INTEGER PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    department_id INTEGER
);

-- Link employees.department_id to departments.id in the sample data.
INSERT INTO departments (id, name) VALUES
    (1, 'Engineering'),
    (2, 'HR'),
    (3, 'Finance');

INSERT INTO employees (id, name, department_id) VALUES
    (101, 'Amar', 1),
    (102, 'Priya', 2),
    (103, 'Rahul', NULL),
    (104, 'Sneha', 3),
    (105, 'Rohan', NULL);

-- 1. INNER JOIN: Employees with matching departments (3 rows).
SELECT e.name AS employee, d.name AS department
FROM employees e
INNER JOIN departments d ON e.department_id = d.id
ORDER BY e.id;

-- 2. LEFT JOIN: All employees, including unassigned employees (5 rows).
SELECT e.name AS employee, d.name AS department
FROM employees e
LEFT JOIN departments d ON e.department_id = d.id
ORDER BY e.id;

-- 3. Find employees without matching departments (2 rows).
SELECT e.name AS employee, d.name AS department
FROM employees e
LEFT JOIN departments d ON e.department_id = d.id
WHERE d.id IS NULL
ORDER BY e.id;

-- Expected results:
-- INNER JOIN: Amar / Engineering, Priya / HR, Sneha / Finance
-- LEFT JOIN: Amar / Engineering, Priya / HR, Rahul / NULL,
--            Sneha / Finance, Rohan / NULL
-- Unassigned: Rahul / NULL, Rohan / NULL
