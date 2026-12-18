QuickQuiz — Lab 8

What I did

I updated the original React quiz and reorganized its scoring code into separate model and controller layers.

- Moved scoring calculations into `src/model/QuizModel.js`.
- Added `src/controller/quizController.js` to coordinate scoring and prepare result details.
- Replaced click-based score increments with controlled radio selections. Changing an answer no longer accidentally adds extra points.
- Added a results page with the score, percentage, answer review, and a retake option.
- Added progress tracking and a responsive visual design.
- Added unit tests for the model and controller, plus functional tests for the quiz flow.

Requirements

- Node.js (LTS recommended)
- npm

How to run

1. Extract the ZIP file.
2. Open a terminal in the project folder.
3. Install dependencies:

   ```bash
   npm install
   ```

4. Start the development server:

   ```bash
   npm start
   ```

5. Open http://localhost:3000 in your browser.

How to run tests

Run the unit and functional tests:

```bash
npm run test:ci
```

Test coverage

- **Model unit tests:** correct-answer lookup, score calculation, unanswered questions, and question counts.
- **Controller unit tests:** result totals, percentages, answer review details, unanswered questions, and result feedback.
- **Functional tests:** quiz rendering, progress/submit behavior, submitting a completed quiz, displaying results, and retaking the quiz.



