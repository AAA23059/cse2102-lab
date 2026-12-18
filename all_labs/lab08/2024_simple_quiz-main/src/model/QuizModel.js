/** Returns the zero-based index of the correct answer for a question. */
export function getCorrectAnswer(question) {
  if (!question || !Array.isArray(question.answers)) return -1;
  return question.answers.findIndex((answer) => answer.isCorrect === true);
}

/** Counts each question at most once, based on its selected answer index. */
export function calculateScore(questions, answers = {}) {
  if (!Array.isArray(questions)) return 0;
  return questions.reduce((score, question) => {
    const selectedIndex = answers[question.id];
    return score + (selectedIndex !== undefined && selectedIndex === getCorrectAnswer(question) ? 1 : 0);
  }, 0);
}

export function getQuestionCount(questions) {
  return Array.isArray(questions) ? questions.length : 0;
}