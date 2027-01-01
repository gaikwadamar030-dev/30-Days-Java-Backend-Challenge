# Day 24 — Role-Based Secure REST API

Learn authentication and authorization using Java 17, Spring Boot, Spring Security,
BCrypt and HTTP Basic. The three roles are STUDENT, COMPANY and ADMIN.
This is a standalone local-only learning module and does not modify earlier API projects.

## Run in PowerShell

Open the module folder:

```powershell
cd spring-boot/day24-security-api
mvn test
$env:DEMO_STUDENT_PASSWORD = "local-student-demo"
$env:DEMO_COMPANY_PASSWORD = "local-company-demo"
$env:DEMO_ADMIN_PASSWORD = "local-admin-demo"
mvn spring-boot:run
```

Install Java 17+ and Maven first. Set your own local passwords using the same variable
names if desired. The application listens at http://localhost:8083. The passwords
above are local examples only; do not use them in any deployed application.

## Test with Postman

Use GET requests and select **Basic Auth** on the Authorization tab for protected
routes. Enter the relevant username (student, company or admin) and the local
password you configured above. The public route needs no authorization.

| Endpoint | Username / condition | Expected HTTP status |
|---|---|---|
| /api/public | No credentials | 200 |
| /api/student | student, correct password | 200 |
| /api/company | company, correct password | 200 |
| /api/admin | admin, correct password | 200 |
| /api/admin | student, correct password | 403 |
| /api/student | student, wrong password | 401 |
| /api/profile | No credentials | 401 |
| /api/profile | student, correct password | 200 |

Expected student profile:

```json
{"username":"student","roles":["ROLE_STUDENT"]}
```

The integration test class covers each row above; run `mvn test` locally to verify.
Expected responses are examples, not captured test runs.

## Concepts

- Authentication: verifying identity through HTTP Basic.
- Authorization: restricting access to role-specific routes.
- BCrypt: hashing passwords before storing them in memory.
- SecurityFilterChain: declaring public and protected paths.
- Stateless sessions: credentials are supplied for each request.

This is an educational application bound to loopback; it is not designed for
production. HTTP Basic over plaintext must not be exposed publicly. The demo has
in-memory account configuration, read-only endpoints, and no real users or data.
