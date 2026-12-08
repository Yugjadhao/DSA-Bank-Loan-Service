# DSA Bank Loan Service – Spring Boot + JSP + MySQL

A beginner-friendly Direct Selling Agent (DSA) loan management demo. The project uses WAR packaging for JSP compatibility with embedded Tomcat.

## Features
- Agent login and dashboard
- View personal, home, vehicle and business loan products
- Create and track loan applications
- Update application status (Pending / Approved / Rejected)
- Demo commission ledger (1% of loan amount when marked Approved)
- JSP views with a separate external CSS file
- MySQL sample records included in `src/main/resources/data.sql`

## Requirements
- JDK 17+
- Eclipse IDE for Enterprise Java and Web Developers (or Spring Tools)
- MySQL Server 8+
- Maven (Eclipse can use its embedded Maven)

## Import and run in Eclipse
1. Extract the ZIP.
2. Open Eclipse → **File → Import → Maven → Existing Maven Projects**.
3. Select the extracted `DSA_Bank_Loan_Service` folder and finish.
4. Open `src/main/resources/application.properties`.
5. Replace `YOUR_MYSQL_PASSWORD` with your local MySQL root password. If your MySQL username is not `root`, update that too.
6. Make sure MySQL Server is running. The database `dsa_bank_db` is created automatically by the JDBC URL.
7. Right-click the project → **Maven → Update Project**.
8. Run `DsaBankApplication.java` as **Spring Boot App**.
9. Open `http://localhost:8080`.

## Demo login
- Email: `agent@dsa.com`
- Password: `agent123`

Two demo agents and sample customers, loan products, applications and commission rows are inserted by `data.sql`.

## Important notes
- `spring.jpa.hibernate.ddl-auto=update` creates/updates tables. `spring.jpa.defer-datasource-initialization=true` makes sample SQL run after Hibernate creates tables.
- This is an educational project, not a production banking system. Login passwords are plain text, there is no role-based authorization or KYC/document verification, and the commission rule is illustrative. Do not use real customer or financial data.
- If you change the entity/table structure after importing, inspect the database before re-running seed scripts. `INSERT IGNORE` avoids duplicate primary-key seed rows.
