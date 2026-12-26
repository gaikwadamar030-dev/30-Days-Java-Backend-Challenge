-- Day 09: E-Commerce Order Management (MySQL 8+)
CREATE DATABASE IF NOT EXISTS challenge_day09;
USE challenge_day09;
CREATE TABLE IF NOT EXISTS customers (
 id INT PRIMARY KEY, name VARCHAR(100) NOT NULL
);
CREATE TABLE IF NOT EXISTS products (
 id INT PRIMARY KEY, name VARCHAR(100) NOT NULL,
 price DECIMAL(10,2) NOT NULL CHECK(price>=0)
);
CREATE TABLE IF NOT EXISTS orders (
 id INT PRIMARY KEY, customer_id INT NOT NULL,
 product_id INT NOT NULL, quantity INT NOT NULL CHECK(quantity>0),
 FOREIGN KEY(customer_id) REFERENCES customers(id),
 FOREIGN KEY(product_id) REFERENCES products(id)
);
INSERT INTO customers VALUES (1,'Aarav'),(2,'Neha'),(3,'Rohan')
ON DUPLICATE KEY UPDATE name=VALUES(name);
INSERT INTO products VALUES (1,'Keyboard',2000),(2,'Mouse',800),(3,'Monitor',12000)
ON DUPLICATE KEY UPDATE name=VALUES(name),price=VALUES(price);
INSERT INTO orders VALUES (101,1,1,2),(102,1,2,1),(103,2,2,3)
ON DUPLICATE KEY UPDATE customer_id=VALUES(customer_id),product_id=VALUES(product_id),quantity=VALUES(quantity);
-- Orders with customer and product details
SELECT o.id,c.name AS customer,p.name AS product,o.quantity,p.price*o.quantity AS total
FROM orders o JOIN customers c ON c.id=o.customer_id JOIN products p ON p.id=o.product_id ORDER BY o.id;
-- Keep customers without orders
SELECT c.name,o.id FROM customers c LEFT JOIN orders o ON c.id=o.customer_id ORDER BY c.id,o.id;
-- Keep products without orders
SELECT p.name,o.id FROM orders o RIGHT JOIN products p ON p.id=o.product_id ORDER BY p.id,o.id;
SELECT c.name AS customer,p.name AS product FROM customers c CROSS JOIN products p ORDER BY c.id,p.id;
SELECT c.name,COALESCE(SUM(p.price*o.quantity),0) AS revenue
FROM customers c LEFT JOIN orders o ON o.customer_id=c.id
LEFT JOIN products p ON p.id=o.product_id GROUP BY c.id,c.name ORDER BY c.id;
