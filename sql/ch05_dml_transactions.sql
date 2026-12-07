REM Steve Gray
REM Chapter 5

REM Hands-On #1
INSERT INTO orders (order#, customer#, orderdate) VALUES (1021, 1009, '20-JUL-09');
SELECT * FROM orders WHERE order# = 1021;
ROLLBACK;


REM Hands-On #6
UPDATE books SET cost = '&Cost' WHERE isbn = '&ISBN';

REM Hands-On #9
DELETE FROM orderitems WHERE order# = '&Order';
DELETE FROM orders WHERE order# = '&Order';

REM Problem 9A
INSERT INTO orders VALUES ('&ORDERNO', '&CUSTOMER', '&ORDERDATE', '&SHIPDATE', '&SHIPSTREET', '&SHIPCITY', '&SHIPSTATE', '&SHIPZIP', '&SHIPCOST');

REM Hands-On #10
ROLLBACK;

REM Advanced Challenge

REM a
CREATE TABLE category (catcode VARCHAR(3) PRIMARY KEY, catdesc VARCHAR(30));
DESC category;
INSERT INTO category VALUES ('BUS', 'BUSINESS');
INSERT INTO category VALUES ('CHN', 'CHILDREN');
INSERT INTO category VALUES ('COK', 'COOKING');
INSERT INTO category VALUES ('COM', 'COMPUTER');
INSERT INTO category VALUES ('FAL', 'FAMILY LIFE');
INSERT INTO category VALUES ('FIT', 'FITNESS');
INSERT INTO category VALUES ('SEH', 'SELF HELP');
INSERT INTO category VALUES ('LIT', 'LITERATURE');
SELECT * FROM category;
REM COMMIT;

REM b
ALTER TABLE books ADD (catcode VARCHAR(3), CONSTRAINT books_catcode_fk FOREIGN KEY (catcode) REFERENCES category (catcode));
DESCRIBE books;
SELECT * from user_constraints WHERE table_name = 'BOOKS';

REM c
UPDATE books SET catcode = 'BUS' WHERE category = 'BUSINESS';
UPDATE books SET catcode = 'CHN' WHERE category = 'CHILDREN';
UPDATE books SET catcode = 'COK' WHERE category = 'COOKING';
UPDATE books SET catcode = 'COM' WHERE category = 'COMPUTER';
UPDATE books SET catcode = 'FAL' WHERE category = 'FAMILY LIFE';
UPDATE books SET catcode = 'FIT' WHERE category = 'FITNESS';
UPDATE books SET catcode = 'SEH' WHERE category = 'SELF HELP';
UPDATE books SET catcode = 'LIT' WHERE category = 'LITERATURE';

REM d
SELECT title, catcode FROM books;
REM COMMIT;

REM e
REM DELETE category FROM books;

REM f
ROLLBACK;
ALTER TABLE books DROP CONSTRAINT books_catcode_fk;
DROP TABLE category;
ALTER TABLE books DROP COLUMN catcode;
