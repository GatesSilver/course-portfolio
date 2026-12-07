REM Steve Gray
REM Chapter 6

REM Hands-On #1
CREATE SEQUENCE customers_customer#_seq INCREMENT BY 1 START WITH 1021 NOCACHE NOCYCLE;
SELECT * FROM user_sequences;

REM Hands-On #2
INSERT INTO customers (customer#, lastname, firstname, zip) VALUES (customers_customer#_seq.NEXTVAL, 'Shoulders', 'Frank', 23567);
SELECT * FROM customers WHERE customer# = 1021;
DELETE FROM customers WHERE customer# = 1021;
DROP SEQUENCE customers_customer#_seq;

REM Hands-On #3
CREATE SEQUENCE MY_FIRST_SEQ INCREMENT BY -3 START WITH 5 MINVALUE 0 MAXVALUE 5 NOCYCLE;
SELECT * FROM user_sequences;

REM Hands-On #4
SELECT MY_FIRST_SEQ.NEXTVAL FROM DUAL;
SELECT MY_FIRST_SEQ.NEXTVAL FROM DUAL;
REM Error caused by decrementing beyond minimum value.
SELECT MY_FIRST_SEQ.NEXTVAL FROM DUAL;

REM Hands-On #5
ALTER SEQUENCE MY_FIRST_SEQ MINVALUE -1000;
SELECT * FROM user_sequences;

REM Hands-On #7
CREATE SYNONYM NUMGEN FOR MY_FIRST_SEQ;

REM Hands-On #8
SELECT NUMGEN.CURRVAL FROM DUAL;
DROP SYNONYM NUMGEN;
DROP SEQUENCE MY_FIRST_SEQ;

REM Hands-On #10
CREATE INDEX customers_lastname_idx ON customers(lastname);
SELECT * FROM user_indexes;
DROP INDEX customers_lastname_idx;

REM Hands-On #11
CREATE INDEX orders_speed_idx ON orders(shipdate-orderdate);
SELECT * FROM user_indexes;