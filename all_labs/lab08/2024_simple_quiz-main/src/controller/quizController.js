import { calculateScore, getCorrectAnswer } from '../model/QuizModel';

/**
 * Controller layer: coordinates quiz data and the scoring model.
 * Answers are stored as zero-based answer indexes, keyed by question ID.
 */
export function gradeQuiz(questions, answers) {
  const total = questions.length;
  const correct = calculateScore(questions, answers);
  const details = questions.map((question) => {
    const selectedIndex = answers[question.id];
    const correctIndex = getCorrectAnswer(question);
    return {
      questionId: question.id,
      question: question.question,
      selectedIndex: selectedIndex === undefined ? null : selectedIndex,
      correctIndex,
      isCorrect: selectedIndex === correctIndex,
      selectedAnswer: selectedIndex === undefined ? null : question.answers[selectedIndex]?.answer ?? null,
      correctAnswer: question.answers[correctIndex]?.answer ?? null
    };
  });

  return {
    correct,
    total,
    percentage: total === 0 ? 0 : Math.round((correct / total) * 100),
    answered: Object.keys(answers).length,
    details
  };
}

export function getResultMessage(percentage) {
  if (percentage === 100) return 'Perfect score. Excellent work!';
  if (percentage >= 70) return 'Great job. You know your stuff!';
  if (percentage >= 40) return 'Good effort. Keep practicing!';
  return 'Keep going. Every attempt is progress!';
}