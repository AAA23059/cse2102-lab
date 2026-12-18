import React, { useMemo, useState } from 'react';
import './App.css';
import questions from './model/basic_questions.json';
import { gradeQuiz } from './controller/quizController';
import QuizPage from './pages/QuizPage';
import ResultsPage from './pages/ResultsPage';

function App() {
  const [page, setPage] = useState('quiz');
  const [answers, setAnswers] = useState({});
  const [result, setResult] = useState(null);

  const answeredCount = useMemo(
    () => Object.keys(answers).filter((id) => answers[id] !== undefined).length,
    [answers]
  );

  const handleAnswer = (questionId, answerIndex) => {
    setAnswers((current) => ({ ...current, [questionId]: answerIndex }));
  };

  const handleSubmit = () => {
    const nextResult = gradeQuiz(questions, answers);
    setResult(nextResult);
    setPage('results');
  };

  const handleRetake = () => {
    setAnswers({});
    setResult(null);
    setPage('quiz');
  };

  return (
    <div className="app-shell">
      <header className="topbar">
        <a className="brand" href="#home" onClick={(event) => { event.preventDefault(); setPage('quiz'); }}>
          <span className="brand-mark">Q</span>
          <span>Quick<span className="brand-accent">Quiz</span></span>
        </a>
        <nav className="main-nav" aria-label="Main navigation">
          <button className={page === 'quiz' ? 'nav-link active' : 'nav-link'} onClick={() => setPage('quiz')}>Take quiz</button>
          <button className={page === 'results' ? 'nav-link active' : 'nav-link'} onClick={() => result && setPage('results')} disabled={!result}>Results</button>
        </nav>
      </header>

      <main className="main-content">
        {page === 'quiz' ? (
          <QuizPage
            questions={questions}
            answers={answers}
            answeredCount={answeredCount}
            onAnswer={handleAnswer}
            onSubmit={handleSubmit}
          />
        ) : (
          <ResultsPage result={result} onRetake={handleRetake} />
        )}
      </main>

      <footer className="footer">
        <span>QUICKQUIZ</span>
        <span>Learn something new, one question at a time.</span>
      </footer>
    </div>
  );
}

export default App;