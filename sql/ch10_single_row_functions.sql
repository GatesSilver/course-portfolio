REM Steve Gray
REM Chapter 10

REM Hands-On #2
SELECT lastname, firstname, NVL2(referred, 'REFERRED', 'NOT REFERRED') Referred FROM customers;

REM Hands-On #4
SELECT title, retail, cost, ROUND( (retail-cost) / cost * 100) || '%' Profit FROM books;

REM Hands-On #6
SELECT title, LPAD(cost, 12, '*') FROM books;

REM Hands-On #8
SELECT title, TO_CHAR(pubdate, 'Mon DD, YYYY') Published, TRUNC(MONTHS_BETWEEN(SYSDATE, pubdate),0) Age FROM books ORDER BY pubdate DESC;

REM Advanced Challenge
SELECT title, category, TO_CHAR(cost,'999.99') "Current Price",
TO_CHAR(CASE WHEN category = 'COMPUTER' THEN cost * 1.10
WHEN category = 'FITNESS' THEN cost * 1.15
WHEN category = 'SELF HELP' THEN cost * 1.25 ELSE cost * 1.03
END, '999.99') "Revised Price" FROM books
ORDER BY category, title;