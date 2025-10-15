DROP PROCEDURE IF EXISTS get_products_above_price;
CREATE PROCEDURE get_products_above_price(IN min_price DECIMAL(10,2))
BEGIN
    SELECT id, name, price FROM products WHERE price > min_price;
END;

DROP PROCEDURE IF EXISTS count_products_above_price;
CREATE PROCEDURE count_products_above_price(IN min_price DECIMAL(10,2), OUT total_count INT)
BEGIN
    SELECT COUNT(*) INTO total_count FROM products WHERE price > min_price;
END;
