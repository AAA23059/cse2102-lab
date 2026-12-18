import React from 'react';

function QuizPage({ questions, answers, answeredCount, onAnswer, onSubmit }) {
  return (
    <section className="quiz-layout">
      <div className="intro">
        <div className="eyebrow"><span className="eyebrow-dot" /> QUICK KNOWLEDGE CHECK</div>
        <h1>Test what<br /><span>you know.</span></h1>
        <p className="intro-copy">A few quick questions to warm up your brain. Choose one answer for each question, then check your score.</p>
        <div className="intro-stats">
          <div><strong>{questions.length}</strong><span>Questions</span></div>
          <div className="stat-divider" />
          <div><strong>~2 min</strong><span>Estimated time</span></div>
        </div>
        <div className="decorative-orbit orbit-one" />
        <div className="decorative-orbit orbit-two" />
      </div>

      <div className="quiz-panel">
        <div className="panel-heading">
          <div>
            <span className="section-kicker">YOUR QUIZ</span>
            <h2>Let's get started</h2>
          </div>
          <span className="progress-count">{answeredCount}/{questions.length} answered</span>
        </div>
        <div className="progress-track" aria-label={`${answeredCount} of ${questions.length} questions answered`}>
          <div className="progress-fill" style={{ width: `${(answeredCount / questions.length) * 100}%` }} />
        </div>

        <div className="question-list">
          {questions.map((question, index) => (
            <fieldset className="question-card" key={question.id}>
              <legend className="sr-only">{question.question}</legend>
              <div className="question-meta">
                <span className="question-number">0{index + 1}</span>
                <span className="category-tag">{question.category || 'General'}</span>
              </div>
              <h3>{question.question}</h3>
              <div className="answer-list">
                {question.answers.map((answer, answerIndex) => {
                  const inputId = `q${question.id}-a${answerIndex}`;
                  const selected = answers[question.id] === answerIndex;
                  return (
                    <label className={`answer-option ${selected ? 'selected' : ''}`} htmlFor={inputId} key={inputId}>
                      <input
                        id={inputId}
                        type="radio"
                        name={`question-${question.id}`}
                        value={answerIndex}
                        checked={selected}
                        onChange={() => onAnswer(question.id, answerIndex)}
                      />
                      <span className="custom-radio" aria-hidden="true" />
                      <span>{answer.answer}</span>
                    </label>
                  );
                })}
              </div>
            </fieldset>
          ))}
        </div>
        <button className="primary-button submit-button" onClick={onSubmit} disabled={answeredCount !== questions.length}>
          Check my score <span aria-hidden="true">→</span>
        </button>
        {answeredCount !== questions.length && <p className="submit-hint">Answer all {questions.length} questions to see your results.</p>}
      </div>
    </section>
  );
}

export default QuizPage;