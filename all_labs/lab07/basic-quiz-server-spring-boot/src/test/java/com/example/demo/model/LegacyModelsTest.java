package com.example.demo.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import com.example.demo.model.questions.CurrentQuestionTrueFalse;

/** Tests for the small classes that came with the starter project. */
class LegacyModelsTest {

    @Test
    void countStartsAtZero() {
        assertEquals(0, new Count().getCount());
    }

    @Test
    void countFieldCanBeIncremented() {
        Count c = new Count();
        c.count = c.count + 1;
        assertEquals(1, c.getCount());
    }

    @Test
    void greetingGettersAndSetters() {
        Greeting g = new Greeting();
        g.setId(7L);
        g.setContent("hello");
        assertEquals(7L, g.getId());
        assertEquals("hello", g.getContent());
    }

    @Test
    void myStringGetterAndSetter() {
        MyString s = new MyString();
        assertNull(s.getMyString());
        s.setMyString("abc");
        assertEquals("abc", s.getMyString());
    }

    @Test
    void getQuestionDelegatesToTheBankAndWraps() {
        GetQuestion gq = new GetQuestion();
        assertNotNull(gq.nextQuestion(0));
        assertSame(gq.nextQuestion(1), gq.nextQuestion(1 + 11));   // 11 questions in the bank
    }

    @Test
    void currentQuestionHolderStoresValue() {
        int original = CurrentQuestionTrueFalse.getCurrentTFquestion();
        try {
            CurrentQuestionTrueFalse.setCurrentTFquestion(3);
            assertEquals(3, CurrentQuestionTrueFalse.getCurrentTFquestion());
        } finally {
            CurrentQuestionTrueFalse.setCurrentTFquestion(original);
        }
    }
}
