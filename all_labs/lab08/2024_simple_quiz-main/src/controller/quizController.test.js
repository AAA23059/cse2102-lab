import { gradeQuiz, getResultMessage } from './quizController';

const questions = [
  { id: 1, question: 'Capital?', answers: [{ answer: 'Stamford', isCorrect: false }, { answer: 'Hartford', isCorrect: true }] },
  { id: 2, question: 'Square root?', answers: [{ answer: '4', isCorrect: true }, { answer: '8', isCorrect: false }] }
];

describe('quizController', () => {
  test('returns score, percentage, and answer review details', () => {
    const result = gradeQuiz(questions, { 1: 1, 2: 1 });
    expect(result.correct).toBe(1);
    expect(result.total).toBe(2);
    expect(result.percentage).toBe(50);
    expect(result.details[0].selectedAnswer).toBe('Hartford');
    expect(result.details[1].correctAnswer).toBe('4');
  });

  test('handles unanswered questions', () => {
    const result = gradeQuiz(questions, {});
    expect(result.correct).toBe(0);
    expect(result.answered).toBe(0);
    expect(result.details[0].selectedAnswer).toBeNull();
  });

  test('provides feedback based on percentage', () => {
    expect(getResultMessage(100)).toMatch(/Perfect score/);
    expect(getResultMessage(75)).toMatch(/Great job/);
    expect(getResultMessage(50)).toMatch(/Good effort/);
    expect(getResultMessage(20)).toMatch(/Keep going/);
  });
});