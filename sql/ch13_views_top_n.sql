REM Steve Gray
REM Chapter 13

REM Hands-On #1
CREATE VIEW CONTACT AS (SELECT name, contact, phone FROM publisher);
SELECT * FROM CONTACT;

REM Hands-On #2
CREATE OR REPLACE VIEW CONTACT AS (SELECT name, contact, phone FROM publisher) WITH READ ONLY;
DROP VIEW CONTACT;

REM Hands-On #5
CREATE VIEW REORDERINFO AS (SELECT title, isbn, contact, phone FROM books JOIN publisher USING(pubid));
SELECT * FROM REORDERINFO;

REM Hands-On #10
DROP VIEW REORDERINFO;

REM Advanced Challenge
SELECT title, qty, ROUND((retail-cost)/cost*100) "Profit %" FROM
(SELECT isbn, SUM(quantity) QTY FROM orderitems GROUP BY isbn ORDER BY QTY DESC) JOIN books USING (isbn) WHERE rownum <= 5;