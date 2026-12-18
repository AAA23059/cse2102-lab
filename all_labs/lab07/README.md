Lab 7: Thymeleaf Quiz

The starter app asked the same few True/False questions forever, kept its state in a shared counter, never
scored anything, and had unstyled pages. I kept the Spring Boot & Thymeleaf structure and the starter
classes, and extended it:

Model changes and unit tests
  `QuestionTrueFalse` now has a category, an explanation and `isCorrect(boolean)`. The original two-argument constructor still works.
  `ArrayQuestionsTrueFalse` had a bug: the list was `static`, so every `new` added the same
  questions again. It is now per-instance, and it supports categories (`byCategory`, `getCategories`).
  New model classes: `QuizSession` (current question, score, history, progress) and `AnswerResult`. They are plain Java so they are easy to test.
  Unit tests (JUnit 5) are in `src/test/java/com/example/demo/model/`: 41 tests covering scoring, perfect and
  all-wrong runs, finishing a quiz, empty and null input, wrap-around, categories, and the original starter classes.

Functional tests
`QuizControllerTest` starts the real Spring context and uses `MockMvc` to check the HTML the Thymeleaf
templates produce: the home page, starting a quiz, submitting with no choice, a
full playthrough to the results page, the results review, shuffle, unknown
category, restart, and redirect behaviour when there is no session.

New features
  Categories: Planets, Java & Spring, or All (11 questions total).
  Shuffle option for question order.
  Progress bar and running score.
  Answer review: the results page lists every question with Correct/Wrong, your answer, the right answer and an explanation.

The app now scores the quiz, uses Post/Redirect/Get on every form so refreshing never re-submits an answer

How to run

Requires Java 17+.


./mvnw spring-boot:run        # Windows: mvnw.cmd spring-boot:run


Then open http://localhost:8080

Run the tests:


./mvnw test




| URL | Purpose |
|-----|---------|
| `/` | Choose category and shuffle, start |
| `/quiz` | Current question with progress bar |
| `/quiz/results` | Score and answer review |
| `/greeting` | Original starter form demo (kept) |
