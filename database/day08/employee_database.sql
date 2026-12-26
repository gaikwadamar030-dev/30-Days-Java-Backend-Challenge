-- Day 08: Employee Database Management System (MySQL 8+)
CREATE DATABASE IF NOT EXISTS challenge_day08;
USE challenge_day08;
CREATE TABLE IF NOT EXISTS employees (
  id INT PRIMARY KEY,
  name VARCHAR(100) NOT NULL,
  department VARCHAR(60) NOT NULL,
  salary DECIMAL(12,2) NOT NULL CHECK (salary >= 0)
);
INSERT INTO employees VALUES
 (1,'Aarav','IT',50000),(2,'Neha','HR',42000),
 (3,'Rohan','IT',65000),(4,'Priya','Finance',55000)
ON DUPLICATE KEY UPDATE name=VALUES(name),department=VALUES(department),salary=VALUES(salary);
SELECT * FROM employees ORDER BY id;
SELECT * FROM employees WHERE department='IT' ORDER BY salary DESC;
SELECT department, COUNT(*) AS employees, ROUND(AVG(salary),2) AS average_salary
FROM employees GROUP BY department ORDER BY department;
-- Practice UPDATE and DELETE without changing the seed permanently:
START TRANSACTION;
UPDATE employees SET salary=52000 WHERE id=1;
DELETE FROM employees WHERE id=4;
SELECT * FROM employees ORDER BY id;
ROLLBACK;
