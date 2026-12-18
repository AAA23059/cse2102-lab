import React from 'react';
import { render, screen } from '@testing-library/react';
import userEvent from '@testing-library/user-event';
import App from './App';

describe('QuickQuiz functional tests', () => {
  test('shows the quiz title and all questions', () => {
    render(<App />);
    expect(screen.getByRole('heading', { name: /test what you know/i })).toBeInTheDocument();
    expect(screen.getAllByText(/capital of connecticut/i).length).toBeGreaterThan(0);
    expect(screen.getAllByText(/square root of 16/i).length).toBeGreaterThan(0);
    expect(screen.getAllByText(/type of number is 101/i).length).toBeGreaterThan(0);
  });

  test('keeps the score button disabled until every question is answered', async () => {
    render(<App />);
    const submit = screen.getByRole('button', { name: /check my score/i });
    expect(submit).toBeDisabled();
    await userEvent.click(screen.getByRole('radio', { name: /hartford/i }));
    await userEvent.click(screen.getByRole('radio', { name: /^4$/i }));
    await userEvent.click(screen.getByRole('radio', { name: /prime/i }));
    expect(submit).toBeEnabled();
  });

  test('submits answers and displays the results page', async () => {
    render(<App />);
    await userEvent.click(screen.getByRole('radio', { name: /hartford/i }));
    await userEvent.click(screen.getByRole('radio', { name: /^4$/i }));
    await userEvent.click(screen.getByRole('radio', { name: /prime/i }));
    await userEvent.click(screen.getByRole('button', { name: /check my score/i }));
    expect(screen.getByRole('heading', { name: /your results are in/i })).toBeInTheDocument();
    expect(screen.getByText('100%')).toBeInTheDocument();
    expect(screen.getAllByText(/^\/\s*3$/).length).toBeGreaterThan(0);
  });

  test('retake resets answers and returns to quiz page', async () => {
    render(<App />);
    await userEvent.click(screen.getByRole('radio', { name: /hartford/i }));
    await userEvent.click(screen.getByRole('radio', { name: /^4$/i }));
    await userEvent.click(screen.getByRole('radio', { name: /prime/i }));
    await userEvent.click(screen.getByRole('button', { name: /check my score/i }));
    await userEvent.click(screen.getByRole('button', { name: /take the quiz again/i }));
    expect(screen.getByRole('button', { name: /check my score/i })).toBeDisabled();
    expect(screen.getByRole('radio', { name: /hartford/i })).not.toBeChecked();
  });
});