-- schema.sql contents
DROP TABLE IF EXISTS products;
CREATE TABLE products (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    price DECIMAL(10,2),
    stock INT
);

-- data.sql contents
INSERT INTO products (name, price, stock) VALUES ('Laptop', 1200.00, 10);
INSERT INTO products (name, price, stock) VALUES ('Mouse', 20.00, 100);
INSERT INTO products (name, price, stock) VALUES ('Keyboard', 55.00, 50);
INSERT INTO products (name, price, stock) VALUES ('Monitor', 220.00, 30);

-- procedures.sql contents
DROP PROCEDURE IF EXISTS get_products_above_price;
CREATE PROCEDURE get_products_above_price(IN min_price DECIMAL(10,2))
BEGIN
    SELECT id, name, price
    FROM products
    WHERE price > min_price;
END;


DROP PROCEDURE IF EXISTS count_products_above_price;
CREATE PROCEDURE count_products_above_price(IN min_price DECIMAL(10,2), OUT total_count INT)
BEGIN
    SELECT COUNT(*) INTO total_count FROM products WHERE price > min_price;
END;


