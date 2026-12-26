-- Day 10: Employee Salary Analytics (MySQL 8+)
CREATE DATABASE IF NOT EXISTS challenge_day10;
USE challenge_day10;
CREATE TABLE IF NOT EXISTS employees (
 id INT PRIMARY KEY, name VARCHAR(100) NOT NULL, department VARCHAR(50) NOT NULL,
 salary DECIMAL(12,2) NOT NULL CHECK(salary>=0)
);
INSERT INTO employees VALUES (1,'Aarav','IT',65000),(2,'Neha','HR',45000),
 (3,'Rohan','IT',65000),(4,'Priya','IT',50000),(5,'Dev','HR',55000)
ON DUPLICATE KEY UPDATE name=VALUES(name),department=VALUES(department),salary=VALUES(salary);
-- Employees earning above the overall average
SELECT * FROM employees WHERE salary>(SELECT AVG(salary) FROM employees) ORDER BY id;
-- Department average via CTE
WITH dept_avg AS (SELECT department,AVG(salary) AS avg_salary FROM employees GROUP BY department)
SELECT e.name,e.department,e.salary,ROUND(d.avg_salary,2) AS dept_average
FROM employees e JOIN dept_avg d ON e.department=d.department ORDER BY e.id;
-- Rank salaries within each department
SELECT name,department,salary,
 ROW_NUMBER() OVER(PARTITION BY department ORDER BY salary DESC,id) AS row_num,
 RANK() OVER(PARTITION BY department ORDER BY salary DESC) AS salary_rank,
 DENSE_RANK() OVER(PARTITION BY department ORDER BY salary DESC) AS dense_salary_rank
FROM employees ORDER BY department,row_num;
