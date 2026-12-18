package com.example.demo.model.questions;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;

class ArrayQuestionsTrueFalseTest {

    @Test
    void bankIsNotEmpty() {
        assertTrue(new ArrayQuestionsTrueFalse().size() > 0);
    }

    @Test
    void creatingASecondBankDoesNotDuplicateQuestions() {
        // Regression test: the starter code used a static list that grew on every "new".
        int first = new ArrayQuestionsTrueFalse().size();
        int second = new ArrayQuestionsTrueFalse().size();
        assertEquals(first, second);
    }

    @Test
    void firstQuestionIsTheOriginalStarterQuestion() {
        QuestionTrueFalse q = new ArrayQuestionsTrueFalse().nextQuestion(0);
        assertEquals("The earth is the 3rd planet from its star", q.getQuestion());
        assertTrue(q.getAnswer());
    }

    @Test
    void nextQuestionWrapsAround() {
        ArrayQuestionsTrueFalse bank = new ArrayQuestionsTrueFalse();
        assertSame(bank.nextQuestion(0), bank.nextQuestion(bank.size()));
        assertSame(bank.nextQuestion(2), bank.nextQuestion(bank.size() + 2));
    }

    @Test
    void nextQuestionHandlesNegativeIndexes() {
        ArrayQuestionsTrueFalse bank = new ArrayQuestionsTrueFalse();
        assertSame(bank.nextQuestion(bank.size() - 1), bank.nextQuestion(-1));
    }

    @Test
    void categoriesListIsDistinctAndContainsPlanets() {
        List<String> categories = new ArrayQuestionsTrueFalse().getCategories();
        assertTrue(categories.contains(ArrayQuestionsTrueFalse.PLANETS));
        assertTrue(categories.contains(ArrayQuestionsTrueFalse.JAVA_SPRING));
        assertEquals(categories.size(), categories.stream().distinct().count());
    }

    @Test
    void byCategoryReturnsOnlyThatCategory() {
        List<QuestionTrueFalse> planets = new ArrayQuestionsTrueFalse().byCategory(ArrayQuestionsTrueFalse.PLANETS);
        assertEquals(5, planets.size());
        assertTrue(planets.stream().allMatch(q -> q.getCategory().equals(ArrayQuestionsTrueFalse.PLANETS)));
    }

    @Test
    void byCategoryAllAndNullReturnEverything() {
        ArrayQuestionsTrueFalse bank = new ArrayQuestionsTrueFalse();
        assertEquals(bank.size(), bank.byCategory(ArrayQuestionsTrueFalse.ALL).size());
        assertEquals(bank.size(), bank.byCategory(null).size());
    }

    @Test
    void byCategoryUnknownIsEmpty() {
        assertTrue(new ArrayQuestionsTrueFalse().byCategory("Cooking").isEmpty());
    }

    @Test
    void byCategoryReturnsACopyThatCanBeShuffledWithoutChangingTheBank() {
        ArrayQuestionsTrueFalse bank = new ArrayQuestionsTrueFalse();
        QuestionTrueFalse before = bank.nextQuestion(0);
        List<QuestionTrueFalse> copy = bank.byCategory(ArrayQuestionsTrueFalse.ALL);
        copy.clear();
        assertSame(before, bank.nextQuestion(0));
    }

    @Test
    void everyQuestionHasTextAnAnswerAndAnExplanation() {
        for (QuestionTrueFalse q : new ArrayQuestionsTrueFalse().getAll()) {
            assertNotNull(q.getQuestion());
            assertFalse(q.getQuestion().isBlank());
            assertNotNull(q.getAnswer());
            assertFalse(q.getExplanation().isBlank(), "Missing explanation: " + q.getQuestion());
        }
    }

    @Test
    void getAllIsReadOnly() {
        ArrayQuestionsTrueFalse bank = new ArrayQuestionsTrueFalse();
        assertThrows(UnsupportedOperationException.class, () -> bank.getAll().clear());
    }
}
