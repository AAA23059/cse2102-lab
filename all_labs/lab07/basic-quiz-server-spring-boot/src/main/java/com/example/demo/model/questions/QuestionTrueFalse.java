package com.example.demo.model.questions;

/**
 * A single True/False question.
 * The original two-argument constructor is kept so existing code keeps working;
 * category and explanation are optional extras.
 */
public class QuestionTrueFalse {
    public static final String DEFAULT_CATEGORY = "General";

    private String question;
    private Boolean answer;
    private String category;
    private String explanation;

    public QuestionTrueFalse(String question, Boolean answer) {
        this(question, answer, DEFAULT_CATEGORY, "");
    }

    public QuestionTrueFalse(String question, Boolean answer, String category, String explanation) {
        this.question = question;
        this.answer = answer;
        this.category = (category == null || category.isBlank()) ? DEFAULT_CATEGORY : category;
        this.explanation = explanation == null ? "" : explanation;
    }

    public void setQuestion(String q) {
        question = q;
    }

    public String getQuestion() {
        return question;
    }

    public void setAnswer(Boolean a) {
        answer = a;
    }

    public Boolean getAnswer() {
        return answer;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getExplanation() {
        return explanation;
    }

    public void setExplanation(String explanation) {
        this.explanation = explanation;
    }

    /** True when the given response matches this question's correct answer. */
    public boolean isCorrect(boolean response) {
        return answer != null && answer.booleanValue() == response;
    }
}
