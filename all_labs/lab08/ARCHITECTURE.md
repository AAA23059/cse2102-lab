# Lab 08 Architecture: QuickQuiz (React)

## Diagram

```mermaid
flowchart TB
    subgraph View["View: src/pages"]
        QP["QuizPage<br/>radio buttons, progress"]
        RP["ResultsPage<br/>score, review, retake"]
    end
    APP["App.js<br/>holds page, answers and result state"]
    subgraph Ctrl["Controller: src/controller"]
        GQ["gradeQuiz(questions, answers)"]
        RM["getResultMessage(percentage)"]
    end
    subgraph Model["Model: src/model"]
        QM["QuizModel.js<br/>getCorrectAnswer, calculateScore,<br/>getQuestionCount"]
        JSON[("basic_questions.json")]
    end
    JSON --> APP
    APP --> QP
    APP --> RP
    QP -->|"select answer, submit"| APP
    RP -->|retake| APP
    APP --> GQ
    GQ --> QM
    RP --> RM
```

## How it fits together

`App.js` loads the questions and keeps the current page, the selected answers and the graded result in state. `QuizPage` renders controlled radio buttons, so changing an answer replaces the old one and can't add extra points. On submit, `App` calls `gradeQuiz`, which uses the model to compute the score and builds the result details (totals, percentage, per-question review). `ResultsPage` shows them with a feedback message and a retake button.

## Pattern discussion

- **Model-View-Controller.** Scoring rules are in `QuizModel.js` (pure functions with no React), result preparation is in `quizController.js`, and the pages only render. The same split is used in lab 07 on the server.
- **Unidirectional data flow.** State lives in one place (`App`) and flows down to the pages as props. Pages report events upward.
- **Controlled components.** The radio inputs always display what is in state, so the UI and the data can't disagree.
- **Pure functions for logic.** The model and controller take data in and return data out, which is why they are easy to unit test.

**Testing:** model unit tests (correct-answer lookup, scoring, unanswered questions), controller unit tests (totals, percentages, review details, feedback message), and functional tests with React Testing Library that render `App`, answer the questions, submit, read the results, and retake. Run all 12 with `npm run test:ci`.
