REM Steve Gray
REM Chapter 11

REM Hands-On #1
SELECT COUNT(*) "Cooking Books" FROM books WHERE category = 'COOKING';

REM Hands-On #3
SELECT MAX(pubdate) "Newest Book" FROM books;

REM Hands-On #5
SELECT MIN(retail) "Least Expensive Computer Book" FROM books WHERE category = 'COMPUTER';

REM Hands-On #7
SELECT customer#, COUNT(*) "Num of Orders" FROM orders GROUP BY customer#;

REM Hands-On #9
SELECT customer#, order#, '$' || SUM(paideach*quantity) Amount FROM customers JOIN orders USING (customer#) JOIN orderitems USING (order#) JOIN books USING (isbn)
WHERE state IN ('FL', 'GA')
GROUP BY order#, customer#
HAVING SUM(paideach * quantity) > 80;

REM Advanced Challenge
SELECT title, COUNT(*) "Times Ordered" FROM books JOIN orderitems USING(isbn) WHERE (retail-cost)/cost*100 < 55 GROUP BY title;