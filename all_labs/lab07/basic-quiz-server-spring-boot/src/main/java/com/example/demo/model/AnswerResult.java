package com.example.demo.model;

/** Immutable record of one answered question (used for feedback and the results review). */
public class AnswerResult {
    private final String question;
    private final boolean userAnswer;
    private final boolean correctAnswer;
    private final String explanation;

    public AnswerResult(String question, boolean userAnswer, boolean correctAnswer, String explanation) {
        this.question = question;
        this.userAnswer = userAnswer;
        this.correctAnswer = correctAnswer;
        this.explanation = explanation == null ? "" : explanation;
    }

    public String getQuestion() { return question; }
    public boolean isUserAnswer() { return userAnswer; }
    public boolean isCorrectAnswer() { return correctAnswer; }
    public String getExplanation() { return explanation; }

    /** True when the user's answer matched the correct answer. */
    public boolean isCorrect() { return userAnswer == correctAnswer; }

    public String getUserAnswerLabel() { return userAnswer ? "True" : "False"; }
    public String getCorrectAnswerLabel() { return correctAnswer ? "True" : "False"; }
}
