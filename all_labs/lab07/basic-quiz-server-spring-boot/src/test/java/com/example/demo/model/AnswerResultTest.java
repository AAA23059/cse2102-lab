package com.example.demo.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class AnswerResultTest {

    @Test
    void matchingAnswersAreCorrect() {
        AnswerResult r = new AnswerResult("Q", true, true, "Because");
        assertTrue(r.isCorrect());
        assertEquals("True", r.getUserAnswerLabel());
        assertEquals("True", r.getCorrectAnswerLabel());
        assertEquals("Q", r.getQuestion());
        assertEquals("Because", r.getExplanation());
    }

    @Test
    void differentAnswersAreWrong() {
        AnswerResult r = new AnswerResult("Q", false, true, "");
        assertFalse(r.isCorrect());
        assertEquals("False", r.getUserAnswerLabel());
        assertEquals("True", r.getCorrectAnswerLabel());
    }

    @Test
    void nullExplanationBecomesEmptyString() {
        assertEquals("", new AnswerResult("Q", true, true, null).getExplanation());
    }
}
