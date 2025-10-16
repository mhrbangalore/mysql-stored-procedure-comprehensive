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

DROP PROCEDURE IF EXISTS reduce_product_stock;

CREATE PROCEDURE reduce_product_stock(IN p_product_id BIGINT, IN p_qty INT)
BEGIN
    DECLARE v_stock INT;
    DECLARE v_message TEXT;

    IF p_qty <= 0 THEN
        SIGNAL SQLSTATE '45000'
            SET MESSAGE_TEXT = 'Quantity must be greater than zero',
                MYSQL_ERRNO = 1001;
    END IF;

    SELECT stock INTO v_stock FROM products WHERE id = p_product_id;
    IF v_stock IS NULL THEN
        SET v_message = CONCAT('Product ID ', p_product_id, ' not found');
        SIGNAL SQLSTATE '45000'
            SET MESSAGE_TEXT = v_message,
                MYSQL_ERRNO = 1002;
    END IF;

    IF v_stock < p_qty THEN
        SET v_message = CONCAT('Insufficient stock: only ', v_stock, ' left');
        SIGNAL SQLSTATE '45000'
            SET MESSAGE_TEXT = v_message,
                MYSQL_ERRNO = 1003;
    END IF;

    UPDATE products
    SET stock = stock - p_qty
    WHERE id = p_product_id;
END;



