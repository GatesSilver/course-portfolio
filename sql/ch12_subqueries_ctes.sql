REM Steve Gray
REM Chapter 12

REM Hands-On #1
SELECT title, retail FROM books WHERE retail < (SELECT AVG(retail) FROM books);

REM Hands-On #2
SELECT title, b.category, cost FROM books b, (SELECT AVG(cost) ac, category FROM books GROUP BY category) s WHERE b.category = s.category AND b.cost < s.ac;

REM Hands-On #7
SELECT shipcity, shipstate FROM orders WHERE (NVL(shipdate, sysdate)-orderdate) = (SELECT MAX(NVL(shipdate, sysdate)-orderdate) FROM orders);

REM Hands-On #8
SELECT customer#, lastname, firstname FROM customers JOIN orders USING(customer#) JOIN orderitems USING(order#) JOIN books USING(isbn) WHERE retail = (SELECT MIN (retail) FROM books);

REM Hands-On #9
SELECT COUNT(DISTINCT customer#) "Customer Count" FROM orderitems JOIN orders USING (order#) WHERE isbn IN
(SELECT isbn FROM orderitems JOIN bookauthor USING (isbn) JOIN author USING (authorid) WHERE author.fname = 'JAMES' AND author.lname = 'AUSTIN');

REM Hands-On #10
SELECT title FROM books WHERE title != 'THE WOK WAY TO COOK' AND pubid = (SELECT pubid FROM books WHERE title = 'THE WOK WAY TO COOK');

REM Advanced Challenge Q1
SELECT SUM(paideach*quantity)*0.015 Surcharge FROM orderitems;
REM With a subquery: SELECT SUM(Surcharge) Surcharge FROM (SELECT paideach*quantity*0.015 Surcharge FROM orderitems);

REM Advanced Challenge Q2
WITH ordertotals AS (SELECT SUM(paideach*quantity) Total from orderitems GROUP BY order#),
ordertotalsavg AS (SELECT AVG(Total) Avg FROM ordertotals)
SELECT SUM(Total*0.04) Uncollectible from ordertotals, ordertotalsavg WHERE Total > Avg;