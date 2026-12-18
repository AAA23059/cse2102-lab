# Lab 06 Architecture: Spring Boot REST Endpoints

## Tech stack

| Component | Version |
|-----------|---------|
| Java | 17 |
| Spring Boot | 4.1.2 (`spring-boot-starter-parent`) |
| Web layer | `spring-boot-starter-webmvc` (embedded server) |
| Build tool | Maven 3.10.0, through the Maven Wrapper `./mvnw` |
| Tests | JUnit 5 via `spring-boot-starter-webmvc-test` |

Server port: 8081, set in `application.properties`.

## Diagram

```mermaid
flowchart LR
    Client["Client<br/>curl or browser"] -->|"HTTP on :8081"| Boot["Spring Boot<br/>embedded web server"]
    Boot --> RC["MyRestController<br/>@RestController"]
    RC -->|"GET /"| A["Good day!"]
    RC -->|"POST /say-hi-back?data="| B["Echo: data"]
    RC -->|"POST /email-address-valid?email="| C["contains @ and . ?<br/>Valid or Invalid"]
    RC -->|"POST /password-quality?password="| D["evaluatePassword()<br/>score out of 6 gives<br/>Weak, Medium or Strong"]
    A --> R["Plain-text response"]
    B --> R
    C --> R
    D --> R
    R --> Client
    T["MyRestControllerTest<br/>10 JUnit tests"] -.->|"calls controller methods"| RC
```

## How it fits together

`DemoApplication` starts Spring Boot, which finds `MyRestController` and maps its methods to URLs. Each POST endpoint takes its input as a query parameter and returns text. `evaluatePassword` is a static method that gives one point each for length of at least 8, length of at least 12, a lowercase letter, an uppercase letter, a digit and a special character. A score of 0 to 2 is Weak, 3 to 4 is Medium, and 5 to 6 is Strong. The email check accepts an address if it contains both `@` and `.`.

## Pattern discussion

- **REST controller.** Each endpoint is a URL handled by one annotated method, and Spring turns the return value into the HTTP response and status code (200 for GET, 201 for the POST endpoints).
- **Stateless request handling.** Every call depends only on its input, so there is no session or database.
- **Inversion of control.** Spring builds the controller and routes requests to it, and the lab code only supplies the behavior.
- **Logic kept in a plain method.** `evaluatePassword` has no Spring dependencies, so it can be tested directly.

**Trade-offs:** the email check is deliberately simple, so a string like `a@.` would count as valid. The tests call the controller methods directly and don't send HTTP requests, so URL mapping and content-type handling are checked only manually with `curl`. Adding `MockMvc` tests would cover them.

## Testing

Run with `./mvnw clean test` from `lab06/demo`. `MyRestControllerTest` has 10 tests: weak, medium and strong passwords, an empty password, valid and invalid emails (missing dot, missing `@`), the root greeting and the echo endpoint. `DemoApplicationTests` checks that the Spring context loads.
