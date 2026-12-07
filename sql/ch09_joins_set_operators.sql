REM Steve Gray
REM Chapter 9

REM Hands-On #1
SELECT b.title, p.contact, p.phone FROM books b, publisher p WHERE b.pubid = p.pubid;
SELECT b.title, p.contact, p.phone FROM books b JOIN publisher p USING (pubid);

REM Hands-On #2
SELECT c.firstname, c.lastname, o.order# FROM customers c, orders o WHERE c.customer# = o.customer# AND o.shipdate IS NULL ORDER BY o.orderdate;
SELECT c.firstname, c.lastname, o.order# FROM customers c JOIN orders o USING (customer#) WHERE o.shipdate IS NULL ORDER BY o.orderdate;

REM Hands-On #3
SELECT c.customer#, c.firstname, c.lastname FROM books b, orders o, orderitems oi, customers c WHERE c.state = 'FL' AND b.category = 'COMPUTER' AND c.customer# = o.customer# AND o.order# = oi.order# AND b.isbn = oi.isbn;
SELECT c.customer#, c.firstname, c.lastname FROM customers c JOIN orders o ON (o.customer# = c.customer#) JOIN orderitems oi ON (o.order# = oi.order#) JOIN books b ON (b.isbn = oi.isbn) WHERE c.state = 'FL' AND b.category = 'COMPUTER';

REM Hands-On #7
SELECT p.gift FROM books b, promotion p WHERE b.title = 'SHORTEST POEMS' AND b.retail BETWEEN p.minretail AND p.maxretail;
SELECT p.gift FROM books b JOIN promotion p ON b.retail BETWEEN p.minretail AND p.maxretail WHERE b.title = 'SHORTEST POEMS';

REM Hands-On #8
SELECT a.lname, a.fname, b.title FROM books b, orders o, orderitems oi, customers c, bookauthor ba, author a
WHERE c.customer# = o.customer# AND o.order# = oi.order# AND oi.isbn = b.isbn AND b.isbn = ba.isbn AND ba.authorid = a.authorid AND c.firstname = 'BECCA' AND c.lastname = 'NELSON';

SELECT a.lname, a.fname, b.title FROM customers c JOIN orders o USING (customer#) JOIN orderitems oi USING (order#) JOIN books b USING (isbn) JOIN bookauthor ba USING (isbn) JOIN author a USING (authorid)
WHERE c.firstname = 'BECCA' AND c.lastname = 'NELSON';

REM Advanced Challenge
SELECT b.title, pu.name, b.retail-b.cost "PROFIT", p.gift FROM books b JOIN publisher pu USING (pubid) JOIN promotion p ON (b.retail BETWEEN p.minretail AND p.maxretail) ORDER BY profit;

REM Advanced Challenge Part 2
SELECT DISTINCT isbn FROM books MINUS
SELECT DISTINCT isbn FROM books JOIN orderitems USING (isbn);