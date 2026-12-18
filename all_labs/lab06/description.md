# Lab 6: REST endpoints – Description

For this lab I used Spring Initializr (Maven, Java, Spring Boot, dependencies
Spring Web and HTTP Client, package `com.example.demo`) to generate a base
project, then added a REST controller, `MyRestController`, in
`com.example.demo.controller`.

The controller exposes four endpoints: `GET /` (greeting), `POST /say-hi-back`
(echo), `POST /email-address-valid`, and `POST /password-quality`.

Email check: an address is reported valid if it contains both `@` and `.`.
  
Password quality: `evaluatePassword` awards one point each for length >= 8,
  length >= 12, a lowercase letter, an uppercase letter, a digit, and a special
  character. 0-2 points is Weak, 3-4 is Medium, 5-6 is Strong.

I wrote JUnit 5 tests (`MyRestControllerTest`) covering weak, medium and strong
passwords, an empty password, valid and invalid emails, and the root and echo endpoints. 
The server runs on port 8081 (`application.properties`). I also tested the 
endpoints manually with `curl`. The video shows the build, the tests passing, and the curl calls.
