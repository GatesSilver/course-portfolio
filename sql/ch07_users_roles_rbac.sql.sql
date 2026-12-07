REM Steve Gray
REM Chapter 7

REM Hands-On #1
CONNECT admin/someSys1some AS SYSDBA;
CREATE USER sgray IDENTIFIED BY somePassword1;

REM Hands-On #2
REM Error, need session privilege
CONNECT sgray/somePassword1;

REM Hands-On #3
CONNECT admin/someSys1some AS SYSDBA;
GRANT CREATE SESSION, CREATE ANY TABLE, ALTER ANY TABLE TO sgray;

REM Hands-On #4
CREATE ROLE CUSTOMERREP;
GRANT INSERT, DELETE ON orders TO customerrep;
GRANT INSERT, DELETE ON orderitems TO customerrep;

REM Hands-On #5
GRANT customerrep TO sgray;

REM Hands-On #6
CONNECT sgray/somePassword1;
REM SELECT * FROM user_sys_privs, user_role_privs, user_tab_privs, role_tab_privs;
SELECT * FROM session_privs;

REM Hands-On #7
CONNECT admin/someSys1some AS SYSDBA;
REVOKE DELETE ON orders FROM customerrep;
REVOKE DELETE ON orderitems FROM customerrep;

REM Hands-On #8
REVOKE customerrep FROM sgray;

REM Hands-On #9
DROP ROLE customerrep;

REM Hands-On #10
DROP USER sgray;

REM Advanced Challenge
REM Account managers will need access to all tables (SELECT) since their promos are based on reading all data. However, they manage promos, so they can write to that table too.
REM It's best to practice the principle of least privilege.
REM Entry clerks will need access to the relevant book inventory tables (books, author, bookauthor, publisher) (SELECT, INSERT, DELETE, UPDATE).
REM Customer representatives need access to customer info tables (customers, orders, orderitems) (SELECT, INSERT, DELETE, UPDATE).

REM Account managers can belong to a role called "account_manager_role" while data-entry clerks and customer service reps can belong to "data_entry_role" and "customer_service_role" respectively.
CREATE ROLE account_manager_role;
GRANT SELECT ON books TO account_manager_role;
GRANT SELECT ON customers TO account_manager_role;
GRANT SELECT ON orders TO account_manager_role;
GRANT SELECT ON orderitems TO account_manager_role;
GRANT SELECT ON author TO account_manager_role;
GRANT SELECT ON bookauthor TO account_manager_role;
GRANT SELECT ON publisher TO account_manager_role;
GRANT SELECT, INSERT, DELETE, UPDATE ON promotion TO account_manager_role;
CREATE ROLE data_entry_role;
GRANT SELECT, INSERT, DELETE, UPDATE ON books TO data_entry_role;
GRANT SELECT, INSERT, DELETE, UPDATE ON author TO data_entry_role;
GRANT SELECT, INSERT, DELETE, UPDATE ON bookauthor TO data_entry_role;
GRANT SELECT, INSERT, DELETE, UPDATE ON publisher TO data_entry_role;
CREATE ROLE customer_service_role;
GRANT SELECT, INSERT, DELETE, UPDATE ON customers TO customer_service_role;
GRANT SELECT, INSERT, DELETE, UPDATE ON orders TO customer_service_role;
GRANT SELECT, INSERT, DELETE, UPDATE ON orderitems TO customer_service_role;
DROP ROLE account_manager_role;
DROP ROLE data_entry_role;
DROP ROLE customer_service_role;