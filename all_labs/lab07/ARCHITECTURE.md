# Lab 07 Architecture: Thymeleaf Quiz (Spring Boot MVC)

## Tech stack

| Component | Version |
|-----------|---------|
| Java | 17 (`java.version` in `pom.xml`; the devcontainer uses the Java 17 image) |
| Spring Boot | 3.3.5 (`spring-boot-starter-parent`) |
| Thymeleaf | 3.1.2 via `spring-boot-starter-thymeleaf` (version managed by the Spring Boot parent) |
| Spring Web (MVC) | 6.1.14 via `spring-boot-starter-web` (version managed by the Spring Boot parent) |
| Build tool | Maven 3.9.9, through the Maven Wrapper `./mvnw` |
| Tests | JUnit 5 (Jupiter) and Spring MockMvc via `spring-boot-starter-test` |

Server port: 8080, set in `application.properties`.

## Diagram

```mermaid
flowchart LR
    B["View: web browser<br/>http://localhost:8080"]
    subgraph C["Controller (Spring Boot server)"]
        QC["QuizController<br/>/quiz/start, /quiz, /quiz/answer,<br/>/quiz/results, /quiz/restart"]
        HC["HomeController<br/>/ and /greeting"]
    end
    subgraph M["Model (Spring Boot server)"]
        QS["QuizSession<br/>current question, score, history"]
        QB["ArrayQuestionsTrueFalse<br/>question bank, categories"]
        Q["QuestionTrueFalse and AnswerResult"]
    end
    subgraph V["Thymeleaf templates"]
        T["home.html, question.html, results.html<br/>sharing fragments/layout.html"]
    end
    S[("HttpSession<br/>key: quizSession")]

    B -->|"1. request"| QC
    B -->|"1. request"| HC
    QC <-->|"2. submit answer, read score"| QS
    HC --> QB
    QS --> Q
    QS --> QB
    QC <-->|"stores the quiz"| S
    QC -->|"3. model data and view name"| T
    HC --> T
    T -->|"4. rendered HTML"| B
```

## How it fits together

This follows the MVC layout from the course slides: the model lives in the Spring Boot server, the controller routes requests and calls the model, and the view is the HTML the browser shows.

1. The home page lets the user pick a category (Planets, Java & Spring, or All) and whether to shuffle.
2. `QuizController` builds a `QuizSession` from the question bank and keeps it in the HTTP session.
3. Each True/False answer is posted to the controller, scored by the session and recorded as an `AnswerResult`.
4. The controller returns a view name, and Thymeleaf fills the template with the model data.
5. The results page shows the score and a review of every question with the right answer and an explanation.

Every POST ends in a redirect to a GET (Post/Redirect/Get), so reloading a page never resubmits an answer. Validation messages, such as "Please choose True or False", travel as flash attributes.

## Pattern discussion

- **Model-View-Controller.** Controllers handle requests and choose a view. `QuizSession`, `AnswerResult` and the question classes hold the quiz logic and data. The Thymeleaf templates only render. `QuizSession` is plain Java with no Spring dependencies, so it can be unit tested without starting a server.
- **Post/Redirect/Get.** Prevents duplicate form submissions.
- **Session-scoped state.** The current quiz lives in the `HttpSession`, so each visitor has their own quiz. The starter code used one shared counter instead.
- **Template fragment layout.** Shared page structure is defined once in `fragments/layout.html` and reused by every page.

**Trade-offs:** session state is in server memory, so it is lost on restart and would not work across several servers. Questions are hard-coded in `ArrayQuestionsTrueFalse`. A database or a JSON file would remove that limit.

## Testing

Run with `./mvnw test`.

- **Unit tests for the model and model dynamics (41 tests, JUnit 5)** in `src/test/java/com/example/demo/model/`. They cover scoring, a perfect run, an all-wrong run, finishing a quiz, empty and null input, wrap-around, categories, and the original starter classes.
- **HTTP tests for the endpoints (`QuizControllerTest`, MockMvc)** start the real Spring context and check the HTML that the templates produce: the home page, starting a quiz, submitting with no choice, a full playthrough to the results page, the results review, shuffle, an unknown category, restart, and the redirect when there is no session.
- **`WebsiteApplicationTests`** checks that the application context loads.
