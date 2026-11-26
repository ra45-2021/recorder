# BP2 English — Marketing Fund Management System

Open this folder in IntelliJ IDEA and select JDK 21 if prompted. The original JDBC and HikariCP libraries are included.

## Database setup (existing oracle-bp2 Docker container)
Connect as SYSTEM to localhost:1522, service FREEPDB1. Run:

```sql
CREATE USER bp2_en IDENTIFIED BY ChangeMe123;
GRANT CREATE SESSION, CREATE TABLE, CREATE VIEW, CREATE SEQUENCE, CREATE PROCEDURE, CREATE TRIGGER TO bp2_en;
ALTER USER bp2_en QUOTA UNLIMITED ON USERS;
```
Use a private password instead of the example and set BP2_DB_PASSWORD in the IntelliJ run configuration (or update ConnectionParams.java locally). Do not show credentials in the recording.
Create a new IntelliJ data source using bp2_en and the chosen password. Run resourses/tables.sql and then resourses/inserts.sql as bp2_en, once only. The original BP2 schema is not modified. Verify with SELECT * FROM FUND;

Run src/rs/ac/uns/ftn/db/jdbc/marketing/main/Application.java. Choose 2 then 1 to verify the first report. Choose 2 then 4 from the main menu to access the allocation transaction.

The original locking order, budget checks, commit/rollback and pool size (5) are retained. The transaction is now ReportDAOImpl.createActivityWithPaymentTx. No concurrency improvements or baseline tests have been added.

Validation: all Java sources compiled using JDK 21 and the main menu launched successfully. Oracle integration and SQL execution have not been tested in this environment. Original academic documents and data model diagrams are not included in this runnable English copy.
