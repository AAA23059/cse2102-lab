# Lab 6: REST endpoints (Spring Boot)

1. Generate a project at https://start.spring.io/ (Maven, Java, Spring Boot,
   group `com.example`, artifact `demo`, dependencies: Spring Web, HTTP Client).

2. Unzip it, then copy the contents of this submission's `code/src/` folder over
   the generated `src/` folder.
  
Build and test:
    ./mvnw clean test

Run
    ./mvnw spring-boot:run

The server listens on http://localhost:8081.

Try:
    curl.exe http://localhost:8081/
    curl.exe -X POST -H "Content-Type: application/json" "http://localhost:8081/email-address-valid?email=alan@ias.edu"
    curl.exe -X POST -H "Content-Type: application/json" "http://localhost:8081/password-quality?password=Abc123!xyzABC"

