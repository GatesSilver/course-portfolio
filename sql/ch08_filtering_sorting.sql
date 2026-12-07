REM Steve Gray
REM Chapter 8

REM Hands-On #4
SELECT customer#, lastname, state FROM customers WHERE state IN ('GA', 'NJ') ORDER BY lastname;
SELECT customer#, lastname, state FROM customers WHERE state = 'GA' OR state = 'NJ' ORDER BY lastname;

REM Hands-On #5
SELECT order#, orderdate FROM orders WHERE orderdate <= '01-APR-09';
Select order#, orderdate FROM orders WHERE orderdate <'02-APR-09';

REM Hands-On #6
SELECT lname, fname FROM author WHERE lname LIKE '%IN%' ORDER BY lname, fname;

REM Hands-On #7
SELECT lastname, referred FROM customers WHERE referred IS NOT NULL;

REM Hands-On #9
SELECT isbn, title FROM books WHERE title LIKE '_A_N%' ORDER BY title DESC;

REM Hands-On #10
SELECT title, pubdate FROM books WHERE category = 'COMPUTER' AND pubdate BETWEEN '01-JAN-05' AND '31-DEC-05';
SELECT title, pubdate FROM books WHERE category = 'COMPUTER' AND pubdate >= '01-JAN-05' AND pubdate <= '31-DEC-05';
SELECT title, pubdate FROM books WHERE category = 'COMPUTER' AND pubdate LIKE '______-05';

REM Advanced Challenge 1
SELECT title, retail-cost "Profit" FROM books WHERE retail-cost > 10 ORDER BY retail-cost DESC;

REM Advanced Challenge 2
SELECT * FROM books WHERE (category = 'COMPUTER' OR category = 'FAMILY LIFE') AND (PUBID = 1 OR PUBID = 3) AND retail >= 45;