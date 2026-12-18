package com.example.demo.controller;

import static org.hamcrest.Matchers.containsString;
import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockHttpSession;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.web.servlet.FlashMap;

import com.example.demo.model.QuizSession;

/** Functional tests: real Spring context, real Thymeleaf templates, simulated HTTP requests. */
@SpringBootTest
@AutoConfigureMockMvc
class QuizControllerTest {

    @Autowired
    private MockMvc mockMvc;

    private MockHttpSession session;

    @BeforeEach
    void setUp() {
        session = new MockHttpSession();
    }

    private void startPlanets() throws Exception {
        mockMvc.perform(post("/quiz/start").param("category", "Planets").session(session))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/quiz"));
    }

    @Test
    void homePageShowsTheStartForm() throws Exception {
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("home"))
                .andExpect(content().string(containsString("Start quiz")))
                .andExpect(content().string(containsString("Planets")));
    }

    @Test
    void oldStarterUrlsRedirectToTheQuiz() throws Exception {
        mockMvc.perform(get("/get_question")).andExpect(redirectedUrl("/quiz"));
        mockMvc.perform(get("/get-question")).andExpect(redirectedUrl("/quiz"));
    }

    @Test
    void greetingFormStillWorks() throws Exception {
        mockMvc.perform(get("/greeting"))
                .andExpect(status().isOk())
                .andExpect(view().name("greeting"));
    }

    @Test
    void quizWithoutASessionRedirectsHome() throws Exception {
        mockMvc.perform(get("/quiz").session(session)).andExpect(redirectedUrl("/"));
        mockMvc.perform(get("/quiz/results").session(session)).andExpect(redirectedUrl("/"));
        mockMvc.perform(post("/quiz/answer").param("answer", "true").session(session)).andExpect(redirectedUrl("/"));
    }

    @Test
    void startingAQuizShowsTheFirstQuestion() throws Exception {
        startPlanets();
        mockMvc.perform(get("/quiz").session(session))
                .andExpect(status().isOk())
                .andExpect(view().name("question"))
                .andExpect(content().string(containsString("The earth is the 3rd planet from its star")))
                .andExpect(content().string(containsString("Question")));
    }

    @Test
    void submittingWithoutAChoiceShowsAnErrorAndKeepsTheSameQuestion() throws Exception {
        startPlanets();
        MvcResult answered = mockMvc.perform(post("/quiz/answer").session(session))
                .andExpect(redirectedUrl("/quiz"))
                .andReturn();
        mockMvc.perform(get("/quiz").session(session).flashAttrs(answered.getFlashMap()))
                .andExpect(content().string(containsString("Please choose True or False.")))
                .andExpect(content().string(containsString("The earth is the 3rd planet from its star")));
        QuizSession quiz = (QuizSession) session.getAttribute(QuizController.SESSION_KEY);
        assertEquals(0, quiz.getAnswered());
    }

    @Test
    void resultsPageBeforeFinishingRedirectsBackToTheQuiz() throws Exception {
        startPlanets();
        mockMvc.perform(get("/quiz/results").session(session)).andExpect(redirectedUrl("/quiz"));
    }

    @Test
    void fullPlaythroughShowsScoreAndReview() throws Exception {
        startPlanets();
        // Correct answers for the five planet questions, in order.
        String[] answers = {"true", "false", "false", "true", "false"};
        for (int i = 0; i < answers.length; i++) {
            mockMvc.perform(post("/quiz/answer").param("answer", answers[i]).session(session))
                    .andExpect(status().is3xxRedirection());
        }
        // The last answer sends us straight to the results.
        mockMvc.perform(get("/quiz").session(session)).andExpect(redirectedUrl("/quiz/results"));
        mockMvc.perform(get("/quiz/results").session(session))
                .andExpect(status().isOk())
                .andExpect(view().name("results"))
                .andExpect(content().string(containsString("Perfect score!")))
                .andExpect(content().string(containsString("Review")));

        // The review list shows every answer with its explanation.
        mockMvc.perform(get("/quiz/results").session(session))
                .andExpect(content().string(containsString("Review")))
                .andExpect(content().string(containsString("Earth is the third planet")))
                .andExpect(content().string(containsString("5")));
    }

    @Test
    void shuffledQuizStillContainsEveryQuestionOfTheCategory() throws Exception {
        mockMvc.perform(post("/quiz/start").param("category", "Java & Spring").param("shuffle", "true").session(session))
                .andExpect(redirectedUrl("/quiz"));
        QuizSession quiz = (QuizSession) session.getAttribute(QuizController.SESSION_KEY);
        assertEquals(6, quiz.getTotal());
        assertEquals("Java & Spring", quiz.getCategory());
    }

    @Test
    void unknownCategoryFallsBackToAllQuestions() throws Exception {
        mockMvc.perform(post("/quiz/start").param("category", "Cooking").session(session))
                .andExpect(redirectedUrl("/quiz"));
        QuizSession quiz = (QuizSession) session.getAttribute(QuizController.SESSION_KEY);
        assertEquals(11, quiz.getTotal());
        assertEquals("All", quiz.getCategory());
    }

    @Test
    void restartClearsTheSession() throws Exception {
        startPlanets();
        mockMvc.perform(post("/quiz/restart").session(session)).andExpect(redirectedUrl("/"));
        assertNull(session.getAttribute(QuizController.SESSION_KEY));
    }
}
