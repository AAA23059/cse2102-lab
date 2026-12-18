# CSE 2102 Software Engineering: Lab Portfolio

## Index

| Lab | Topic | Stack | Key pattern | Tests |
|-----|-------|-------|-------------|-------|
| [lab01](lab01/) | Hybrid vehicle calculator: MPG, MPGe and cost | Java, JUnit 4 | Interface-based design (one class, two roles) | JUnit unit tests |
| [lab02](lab02/) | Pizza store | Java, Maven, JUnit 4 | Simple Factory, shared base class | JUnit unit tests |
| [lab03](lab03/week2/) | The pizza store as a clean Maven project | Java, Maven, JUnit 4 | Simple Factory | JUnit unit tests |
| [lab04](lab04/) | Flask REST service with a prime-factor endpoint | Python, Flask | Client-server, request/response | `unittest` |
| [lab05](lab05/) | Publish-subscribe over REST | Python, Flask | Publisher-Subscriber (Observer) | `unittest`, 6 tests |
| [lab06](lab06/) | Echo, email-check and password-quality endpoints | Java, Spring Boot | REST controller, stateless service | JUnit via `./mvnw clean test` |
| [lab07](lab07/basic-quiz-server-spring-boot/) | True/False quiz web app | Java, Spring Boot, Thymeleaf | MVC, Post/Redirect/Get, session state | JUnit 5 unit and functional tests |
| [lab08](lab08/2024_simple_quiz-main/) | Multiple-choice quiz front end | React, Jest | Model-View-Controller split | Unit and functional tests, 12 tests |

## Repository layout

```
lab01/  Java interfaces and inheritance (plain javac + JUnit jars)
lab02/  Pizza factory (Maven)
lab03/  Pizza factory, rebuilt as a standard Maven project
lab04/  Flask: /factors endpoint
lab05/  Flask: publisher with subscribers
lab06/  Spring Boot REST endpoints
lab07/  Spring Boot + Thymeleaf quiz
lab08/  React quiz
```

## Requirements

- Java 17+ and Maven (labs 01 to 03). Labs 06 and 07 use the bundled `./mvnw` wrapper.
- Python 3.10+ and `pip install flask` (labs 04 and 05)
- Node.js LTS and npm (lab08)

## How to build, run and test each lab

Run these from the repo root.

**Lab 01.** Needs `junit-4.13.2.jar` and `hamcrest-core-1.3.jar` in the `lab01` folder.
```bash
cd lab01
javac -cp junit-4.13.2.jar:hamcrest-core-1.3.jar c/*.java u/*.java
java -cp "junit-4.13.2.jar:hamcrest-core-1.3.jar:." org.junit.runner.JUnitCore u.HybridVehicleTest
java -cp . c.CarRunner          # demo run
```

**Lab 02 and Lab 03**
```bash
cd lab02 && mvn clean test      # lab 3: cd lab03/week2 && mvn clean test
java -cp target/classes week2.c.PizzaStore     # demo run, after mvn compile
```

**Lab 04**
```bash
pip install flask
cd lab04 && python c/app.py                 # server on :5000
cd lab04/u && python -m unittest testapp -v # tests
```

**Lab 05**
```bash
cd lab05
pip install flask
python app.py                               # terminal 1
python -m unittest -v test_app.py           # terminal 2
```

**Lab 06**
```bash
cd lab06/demo
./mvnw clean test
./mvnw spring-boot:run                      # http://localhost:8081
```

**Lab 07**
```bash
cd lab07/basic-quiz-server-spring-boot
./mvnw test
./mvnw spring-boot:run                      # http://localhost:8080
```

**Lab 08**
```bash
cd lab08/2024_simple_quiz-main
npm install
npm run test:ci
npm start                                   # http://localhost:3000
```

## Architecture and patterns at a glance

The labs build on each other:

1. **Labs 01 to 03** are about object-oriented design in Java. Lab 01 combines two interfaces in one class, and labs 02 and 03 add a Simple Factory so the store never needs to know which concrete pizza it is making.
2. **Labs 04 to 06** move to services over HTTP. Lab 04 is a plain request/response service. Lab 05 adds a publish-subscribe flow, where a publisher holds a subscriber registry and notifies it on every update. Lab 06 does the same kind of REST work in Spring Boot.
3. **Labs 07 and 08** add user interfaces with the same MVC separation. Lab 07 does it on the server with Thymeleaf, and lab 08 does it in the browser with React. In both, scoring logic lives in a model that doesn't depend on the UI, which is what makes it easy to unit test.

See each lab's `ARCHITECTURE.md` for its diagram and pattern discussion.

## Video overview

A walkthrough of the whole repo (3 minutes or less) is submitted alongside this ZIP.
