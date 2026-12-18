import React from 'react';
import { getResultMessage } from '../controller/quizController';

function ResultsPage({ result, onRetake }) {
  if (!result) {
    return <section className="empty-results"><h1>No results yet</h1><p>Complete the quiz first to see your score.</p><button className="primary-button" onClick={onRetake}>Start quiz →</button></section>;
  }

  return (
    <section className="results-layout">
      <div className="results-hero">
        <div className="eyebrow"><span className="eyebrow-dot" /> QUIZ COMPLETE</div>
        <h1>Your results<br /><span>are in.</span></h1>
        <p className="intro-copy">{getResultMessage(result.percentage)}</p>
        <div className="score-card">
          <div className="score-ring" style={{ '--score': `${result.percentage}%` }}>
            <div className="score-ring-inner">
              <strong>{result.percentage}%</strong>
              <span>YOUR SCORE</span>
            </div>
          </div>
          <div className="score-summary">
            <strong>{result.correct} <span>/ {result.total}</span></strong>
            <p>Correct answers</p>
            <small>{result.answered} of {result.total} questions answered</small>
          </div>
        </div>
        <button className="primary-button retake-button" onClick={onRetake}>Take the quiz again <span aria-hidden="true">↻</span></button>
      </div>

      <div className="review-panel">
        <span className="section-kicker">ANSWER REVIEW</span>
        <h2>Here's how you did</h2>
        <p className="review-subtitle">Review each answer and see the correct response.</p>
        <div className="review-list">
          {result.details.map((detail, index) => (
            <article className="review-item" key={detail.questionId}>
              <div className={`review-status ${detail.isCorrect ? 'correct' : 'incorrect'}`} aria-label={detail.isCorrect ? 'Correct' : 'Incorrect'}>
                {detail.isCorrect ? '✓' : '×'}
              </div>
              <div className="review-content">
                <span className="review-number">QUESTION 0{index + 1}</span>
                <h3>{detail.question}</h3>
                <p className={detail.isCorrect ? 'answer-correct' : 'answer-wrong'}>
                  Your answer: {detail.selectedAnswer || 'Not answered'}
                </p>
                {!detail.isCorrect && <p className="correct-answer">Correct answer: {detail.correctAnswer || 'Not available'}</p>}
              </div>
            </article>
          ))}
        </div>
      </div>
    </section>
  );
}

export default ResultsPage;