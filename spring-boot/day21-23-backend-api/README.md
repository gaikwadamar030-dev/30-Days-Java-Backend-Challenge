# Days 21–23 — Spring Boot Backend API

A standalone Java 17 / Maven application that continues the Day 20 learning project using persistent JPA entities and a separate educational transfer simulation.
The Day 20 in-memory module and earlier days remain unchanged.

## Run

```shell
cd spring-boot/day21-23-backend-api
mvn test
mvn spring-boot:run
```

Base URL: http://localhost:8082. Default database: in-memory H2 with sample records; it resets on restart. Java 17+ and Maven are required.

For an optional PostgreSQL database, create a dedicated demo database, set DB_URL (for example jdbc:postgresql://localhost:5432/backend_demo), DB_USER, and DB_PASSWORD, and run with the postgres Spring profile. Use environment variables; never commit credentials. Persistent PostgreSQL records do not reset automatically.

## Day 21 — Pagination, sorting and search

Source: `src/main/java/com/amar/backend/day21/`

- GET /employees?page=0&size=3&sortBy=salary&direction=desc
- GET /employees?name=amar
- GET /employees/101

Expected first response (fresh demo data):

```json
{
  "employees": [
    {"id":103,"name":"Rahul","salary":55000},
    {"id":101,"name":"Amar","salary":45000},
    {"id":102,"name":"Sneha","salary":40000}
  ],
  "page":0,"pageSize":3,"totalElements":10,"totalPages":4
}
```

## Day 22 — Transaction management

Source: `src/main/java/com/amar/backend/day22/`

Check starting balances: GET /accounts. Send POST /transfers with Content-Type: application/json.

```json
{"fromId":1,"toId":2,"amount":1000,"simulateFailure":false}
```

Expected success: balances change from 10000 and 5000 to 9000 and 6000. On an independent fresh H2 run, repeat with simulateFailure set to true. The deliberately injected runtime exception occurs after the debit was flushed, and the transaction rolls back. Expect HTTP 409 and both original balances after GET /accounts. With a persistent database or after an earlier successful transfer, compare to the balances immediately before the failed transfer.

This endpoint demonstrates database transaction behavior for learning only, not a production payment service; it has no authentication or real-money access.

## Day 23 — Global exception handling

Source: `src/main/java/com/amar/backend/day23/`

GET /employees/105 returns HTTP 404 for the missing sample ID.

```json
{
  "status":404,
  "error":"Not Found",
  "message":"Employee with ID 105 not found",
  "path":"/employees/105"
}
```

The global exception handler also returns consistent responses for invalid parameters and simulated transfer failures.

Integration tests cover pagination, sorting, searching, commit, rollback, and missing employees. The examples above are expected outputs, not captured executions. Run Maven tests locally to verify.
