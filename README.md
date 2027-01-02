# 30 Days Java Backend Developer Challenge

One Java 17 learning project with separate packages and one launcher.

| Day | Project | Concepts |
|---|---|---|
| 01 | Employee Management | OOP, inheritance, overriding |
| 02 | Payment System | Interface, polymorphism |
| 03 | Student Management | HashMap, ArrayList, CRUD, sorting |
| 04 | Banking Application | Custom exceptions, BigDecimal |
| 05 | Employee Data Analysis | Streams, filtering, sorting, grouping |
| 06 | Product Filtering | Lambda expressions, Predicate, sorting |
| 07 | Ticket Booking | Threads, synchronization, join |
| 08 | Employee Database | MySQL CRUD, aggregate queries |
| 09 | E-Commerce Orders | SQL joins, relationships |
| 10 | Salary Analytics | CTEs, subqueries, window functions |
| 11 | Employee CRUD | JDBC, PreparedStatement |
| 12 | Bank Transfer | JDBC transactions, commit, rollback |
| 13 | Employee Mapping | Hibernate entity, Session |
| 14 | Product CRUD | Hibernate persistence |
| 15 | Student REST API | Spring Boot, Spring Data JPA |
| 16 | Exception Handling & DI | try/catch/finally, constructor injection |
| 17 | Employee REST API | Pagination, sorting, filtering |
| 18 | Global Exception Handling | REST advice, HTTP status codes |
| 19 | Input Validation | Jakarta Bean Validation, field errors |
| 20 | [Employee Management REST API](spring-boot/day20-employee-api/README.md) | Controller, Service, Repository, CRUD, validation |
| 21 | [Employee API Pagination](spring-boot/day21-23-backend-api/README.md#day-21--pagination-sorting-and-search) | Spring Data JPA, pagination, sorting, name search |
| 22 | [Transaction Management](spring-boot/day21-23-backend-api/README.md#day-22--transaction-management) | @Transactional, commit, rollback |
| 23 | [Global Exception Handling](spring-boot/day21-23-backend-api/README.md#day-23--global-exception-handling) | @RestControllerAdvice, HTTP 404, JSON errors |
| 24 | [Role-Based Secure REST API](spring-boot/day24-security-api/README.md) | Spring Security, HTTP Basic, BCrypt, role-based authorization |
| 25 | [Employee SQL JOINs](database/day25/employee_joins.sql) | INNER JOIN, LEFT JOIN, finding unassigned employees |
| 26 | [SQL Duplicate Detection](database/day26/duplicate_detection.sql) | DISTINCT, GROUP BY, HAVING, COUNT, read-only deduplication |

## Eclipse
1. Extract ZIP.
2. File > Import > General > Existing Projects into Workspace.
3. Select the extracted project root. Finish.
4. Make sure JavaSE-17 is configured. Open `src/main/java/com/amar/challenge/Main.java` and Run As > Java Application.

## VS Code / terminal
Open the extracted project folder with Java extensions installed. Or compile with JDK 17+ (PowerShell):

```powershell
$files = Get-ChildItem src/main/java -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac --release 17 -d out $files
java -cp out com.amar.challenge.Main
```

## Days 08–19
See [DAY08-19.md](DAY08-19.md) for module setup, run commands, and sample API requests. SQL scripts are in `database/`; standalone Maven projects are in `jdbc/`, `hibernate/`, and `spring-boot/`. The original launcher still runs Days 01–07; Day 16 also has a standalone Core Java example.

Day 07 is a simulation using one shared booking object; the thread execution order and final available tickets can vary. It is not a distributed production booking system.

## Notes
The payment and banking examples are educational simulations, no real money or payment APIs. Student and bank data remain in memory during a run and are lost on exit. Day 01 and 02 use double for simple teaching examples, not production monetary calculations. Days 01–07 have no external dependencies. Source is compiled with `--release 17`; tests are in `tests/SmokeTest.java`.

## Test (PowerShell, after compilation)
```powershell
javac --release 17 -cp out -d out tests/SmokeTest.java
java -cp out SmokeTest
```

## GitHub
Use one repository. Commit each completed package. Do not upload bin/out directories or credentials. Add your own actual screenshots when you run the code.

## Upload to existing GitHub repository
Extract the ZIP and open the inner project folder. Drag the `src` folder itself (not just its contents) into the repository root via Add file > Upload files. Also upload the updated README.md and tests folder; retain the Eclipse configuration files. Do not upload the ZIP itself as a substitute for source files.
