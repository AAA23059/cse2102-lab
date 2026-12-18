package com.example.demo.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.example.demo.model.questions.QuestionTrueFalse;

/**
 * State of one player's run through a quiz: which question is current,
 * the score so far, and the history of answers. Plain Java, no Spring
 * dependencies, so it is easy to unit test.
 */
public class QuizSession {
    private final String category;
    private final List<QuestionTrueFalse> questions;
    private final List<AnswerResult> results = new ArrayList<>();
    private int currentIndex = 0;

    public QuizSession(String category, List<QuestionTrueFalse> questions) {
        if (questions == null || questions.isEmpty()) {
            throw new IllegalArgumentException("A quiz needs at least one question");
        }
        this.category = category;
        this.questions = new ArrayList<>(questions);
    }

    public String getCategory() { return category; }

    public int getTotal() { return questions.size(); }

    public int getAnswered() { return results.size(); }

    public boolean isFinished() { return currentIndex >= questions.size(); }

    /** The question waiting for an answer. */
    public QuestionTrueFalse getCurrent() {
        if (isFinished()) {
            throw new IllegalStateException("Quiz is already finished");
        }
        return questions.get(currentIndex);
    }

    /** 1-based number of the question being shown (never more than the total). */
    public int getCurrentNumber() { return Math.min(currentIndex + 1, questions.size()); }

    /** Records an answer, advances to the next question and returns the graded result. */
    public AnswerResult submit(boolean response) {
        QuestionTrueFalse q = getCurrent();
        AnswerResult result = new AnswerResult(q.getQuestion(), response, q.getAnswer(), q.getExplanation());
        results.add(result);
        currentIndex++;
        return result;
    }

    public int getScore() {
        int score = 0;
        for (AnswerResult r : results) {
            if (r.isCorrect()) {
                score++;
            }
        }
        return score;
    }

    /** Percent of the whole quiz already completed (for the progress bar). */
    public int getProgressPercent() { return results.size() * 100 / questions.size(); }

    /** Percent of all questions answered correctly. */
    public int getPercentCorrect() { return getScore() * 100 / questions.size(); }

    public List<AnswerResult> getResults() { return Collections.unmodifiableList(results); }

    /** Short message for the results page. */
    public String getGrade() {
        int pct = getPercentCorrect();
        if (pct == 100) return "Perfect score!";
        if (pct >= 80) return "Great job!";
        if (pct >= 60) return "Good effort.";
        return "Keep practicing.";
    }
}
