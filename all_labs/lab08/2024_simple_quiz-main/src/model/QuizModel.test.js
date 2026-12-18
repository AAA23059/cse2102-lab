import { calculateScore, getCorrectAnswer, getQuestionCount } from './QuizModel';

const questions = [
  { id: 1, question: 'Capital?', answers: [{ answer: 'A', isCorrect: false }, { answer: 'B', isCorrect: true }] },
  { id: 2, question: 'Math?', answers: [{ answer: '4', isCorrect: true }, { answer: '8', isCorrect: false }] },
  { id: 3, question: 'Number?', answers: [{ answer: 'prime', isCorrect: true }, { answer: 'other', isCorrect: false }] }
];

describe('QuizModel', () => {
  test('finds the correct answer index', () => {
    expect(getCorrectAnswer(questions[0])).toBe(1);
  });

  test('returns -1 when a question has no correct answer', () => {
    expect(getCorrectAnswer({ answers: [] })).toBe(-1);
  });

  test('counts only correct selected answers', () => {
    expect(calculateScore(questions, { 1: 1, 2: 0, 3: 0 })).toBe(3);
    expect(calculateScore(questions, { 1: 0, 2: 1, 3: 0 })).toBe(1);
  });

  test('does not count unanswered questions', () => {
    expect(calculateScore(questions, { 1: 1 })).toBe(1);
  });

  test('returns the number of questions', () => {
    expect(getQuestionCount(questions)).toBe(3);
    expect(getQuestionCount(null)).toBe(0);
  });
});