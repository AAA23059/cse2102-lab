package com.example.demo.model.questions;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class QuestionTrueFalseTest {

    @Test
    void twoArgConstructorStoresQuestionAndAnswerWithDefaults() {
        QuestionTrueFalse q = new QuestionTrueFalse("Water is wet", true);
        assertEquals("Water is wet", q.getQuestion());
        assertTrue(q.getAnswer());
        assertEquals(QuestionTrueFalse.DEFAULT_CATEGORY, q.getCategory());
        assertEquals("", q.getExplanation());
    }

    @Test
    void fourArgConstructorStoresCategoryAndExplanation() {
        QuestionTrueFalse q = new QuestionTrueFalse("Q", false, "Planets", "Because");
        assertEquals("Planets", q.getCategory());
        assertEquals("Because", q.getExplanation());
    }

    @Test
    void blankCategoryFallsBackToDefaultAndNullExplanationBecomesEmpty() {
        QuestionTrueFalse q = new QuestionTrueFalse("Q", true, "  ", null);
        assertEquals(QuestionTrueFalse.DEFAULT_CATEGORY, q.getCategory());
        assertEquals("", q.getExplanation());
    }

    @Test
    void isCorrectMatchesTrueAnswer() {
        QuestionTrueFalse q = new QuestionTrueFalse("Q", true);
        assertTrue(q.isCorrect(true));
        assertFalse(q.isCorrect(false));
    }

    @Test
    void isCorrectMatchesFalseAnswer() {
        QuestionTrueFalse q = new QuestionTrueFalse("Q", false);
        assertTrue(q.isCorrect(false));
        assertFalse(q.isCorrect(true));
    }

    @Test
    void isCorrectIsFalseWhenAnswerIsNull() {
        QuestionTrueFalse q = new QuestionTrueFalse("Q", null);
        assertFalse(q.isCorrect(true));
        assertFalse(q.isCorrect(false));
    }

    @Test
    void settersUpdateFields() {
        QuestionTrueFalse q = new QuestionTrueFalse("Old", true);
        q.setQuestion("New");
        q.setAnswer(false);
        q.setCategory("Other");
        q.setExplanation("Why");
        assertEquals("New", q.getQuestion());
        assertFalse(q.getAnswer());
        assertEquals("Other", q.getCategory());
        assertEquals("Why", q.getExplanation());
    }
}
