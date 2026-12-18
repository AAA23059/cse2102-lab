package com.example.demo.model;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.example.demo.model.questions.QuestionTrueFalse;

class QuizSessionTest {

    private List<QuestionTrueFalse> questions;
    private QuizSession quiz;

    @BeforeEach
    void setUp() {
        questions = new ArrayList<>();
        questions.add(new QuestionTrueFalse("Q1", true, "Cat", "E1"));
        questions.add(new QuestionTrueFalse("Q2", false, "Cat", "E2"));
        questions.add(new QuestionTrueFalse("Q3", true, "Cat", "E3"));
        questions.add(new QuestionTrueFalse("Q4", false, "Cat", "E4"));
        quiz = new QuizSession("Cat", questions);
    }

    @Test
    void newQuizStartsAtTheFirstQuestionWithZeroScore() {
        assertEquals("Q1", quiz.getCurrent().getQuestion());
        assertEquals(1, quiz.getCurrentNumber());
        assertEquals(4, quiz.getTotal());
        assertEquals(0, quiz.getScore());
        assertEquals(0, quiz.getAnswered());
        assertEquals(0, quiz.getProgressPercent());
        assertFalse(quiz.isFinished());
        assertEquals("Cat", quiz.getCategory());
    }

    @Test
    void correctAnswerIncreasesScoreAndAdvances() {
        AnswerResult r = quiz.submit(true);
        assertTrue(r.isCorrect());
        assertEquals(1, quiz.getScore());
        assertEquals("Q2", quiz.getCurrent().getQuestion());
        assertEquals(2, quiz.getCurrentNumber());
        assertEquals(25, quiz.getProgressPercent());
    }

    @Test
    void wrongAnswerDoesNotIncreaseScoreButStillAdvances() {
        AnswerResult r = quiz.submit(false);   // Q1's answer is true
        assertFalse(r.isCorrect());
        assertEquals(0, quiz.getScore());
        assertEquals(1, quiz.getAnswered());
        assertEquals("Q2", quiz.getCurrent().getQuestion());
    }

    @Test
    void perfectRunFinishesWithFullScore() {
        quiz.submit(true);
        quiz.submit(false);
        quiz.submit(true);
        quiz.submit(false);
        assertTrue(quiz.isFinished());
        assertEquals(4, quiz.getScore());
        assertEquals(100, quiz.getPercentCorrect());
        assertEquals(100, quiz.getProgressPercent());
        assertEquals("Perfect score!", quiz.getGrade());
    }

    @Test
    void allWrongRunScoresZero() {
        quiz.submit(false);
        quiz.submit(true);
        quiz.submit(false);
        quiz.submit(true);
        assertTrue(quiz.isFinished());
        assertEquals(0, quiz.getScore());
        assertEquals(0, quiz.getPercentCorrect());
        assertEquals("Keep practicing.", quiz.getGrade());
    }

    @Test
    void mixedRunGivesPartialScoreAndGrade() {
        quiz.submit(true);    // right
        quiz.submit(false);   // right
        quiz.submit(true);    // right
        quiz.submit(true);    // wrong
        assertEquals(3, quiz.getScore());
        assertEquals(75, quiz.getPercentCorrect());
        assertEquals("Good effort.", quiz.getGrade());
    }

    @Test
    void currentNumberNeverExceedsTotalAfterFinishing() {
        for (int i = 0; i < 4; i++) quiz.submit(true);
        assertEquals(4, quiz.getCurrentNumber());
    }

    @Test
    void submittingAfterFinishThrows() {
        for (int i = 0; i < 4; i++) quiz.submit(true);
        assertThrows(IllegalStateException.class, () -> quiz.submit(true));
        assertThrows(IllegalStateException.class, quiz::getCurrent);
    }

    @Test
    void emptyOrNullQuestionListIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new QuizSession("Cat", new ArrayList<>()));
        assertThrows(IllegalArgumentException.class, () -> new QuizSession("Cat", null));
    }

    @Test
    void singleQuestionQuizWorks() {
        QuizSession one = new QuizSession("Cat", List.of(new QuestionTrueFalse("Only", true)));
        one.submit(true);
        assertTrue(one.isFinished());
        assertEquals(100, one.getPercentCorrect());
    }

    @Test
    void resultsKeepTheHistoryInOrder() {
        quiz.submit(true);
        quiz.submit(true);
        List<AnswerResult> results = quiz.getResults();
        assertEquals(2, results.size());
        assertEquals("Q1", results.get(0).getQuestion());
        assertEquals("Q2", results.get(1).getQuestion());
        assertTrue(results.get(0).isCorrect());
        assertFalse(results.get(1).isCorrect());
        assertEquals("E2", results.get(1).getExplanation());
    }

    @Test
    void resultsListIsReadOnly() {
        quiz.submit(true);
        assertThrows(UnsupportedOperationException.class, () -> quiz.getResults().clear());
    }

    @Test
    void changingTheOriginalListDoesNotAffectTheQuiz() {
        questions.clear();
        assertEquals(4, quiz.getTotal());
    }
}
