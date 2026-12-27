# Day 20 — Employee Management REST API

Java 17, Spring Boot, Maven and layered architecture.

`Controller → Service → Repository → In-memory data store`

- Controller maps REST requests and HTTP status codes.
- Service handles rules and validation; dependencies use constructor injection.
- Repository stores immutable Employee records in a ConcurrentHashMap.
- Data is cleared on application restart. No database or credentials are needed.

## Run separately

This is a standalone Maven project because Day 17 has its own employee API.

From the repository root:

```shell
cd spring-boot/day20-employee-api
mvn test
mvn spring-boot:run
```

Base URL: `http://localhost:8081/api/employees`.

| Method | Path | Success status |
|---|---|---|
| POST | /api/employees | 201 Created |
| GET | /api/employees | 200 OK |
| GET | /api/employees/{id} | 200 OK |
| PUT | /api/employees/{id} | 200 OK |
| DELETE | /api/employees/{id} | 204 No Content |
| GET | /api/employees/search?department=IT | 200 OK |

Missing employees return 404; invalid data returns 400.

## Sample API requests

Create an employee using Postman with Content-Type: application/json.

```json
{"name":"Amar","department":"IT","salary":45000}
```

Expected status: 201 Created, sample response on a fresh run:

```json
{"id":1,"name":"Amar","department":"IT","salary":45000.0}
```

For a negative salary, e.g. `{"name":"Amar","department":"IT","salary":-100}`, expected status: 400 Bad Request.

```json
{"message":"Salary must be positive"}
```

The examples are expected responses, not recorded run results. MockMvc integration tests cover CRUD, search, missing employees and invalid salary. Run `mvn test` to verify locally.
