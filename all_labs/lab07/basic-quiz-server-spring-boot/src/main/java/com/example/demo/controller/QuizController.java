package com.example.demo.controller;

import java.util.Collections;
import java.util.List;
import java.util.Random;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.demo.model.QuizSession;
import com.example.demo.model.questions.ArrayQuestionsTrueFalse;
import com.example.demo.model.questions.QuestionTrueFalse;

import jakarta.servlet.http.HttpSession;

/**
 * The quiz flow: start -> question loop -> results with answer review.
 * Every POST redirects (Post/Redirect/Get) so refreshing a page never re-submits an answer.
 */
@Controller
public class QuizController {

    static final String SESSION_KEY = "quizSession";

    private final ArrayQuestionsTrueFalse bank = new ArrayQuestionsTrueFalse();
    private final Random random = new Random();

    @PostMapping("/quiz/start")
    public String start(@RequestParam(defaultValue = "All") String category,
                        @RequestParam(defaultValue = "false") boolean shuffle,
                        HttpSession session) {
        List<QuestionTrueFalse> questions = bank.byCategory(category);
        String chosen = category;
        if (questions.isEmpty()) {           // unknown category -> fall back to everything
            questions = bank.byCategory(ArrayQuestionsTrueFalse.ALL);
            chosen = ArrayQuestionsTrueFalse.ALL;
        }
        if (shuffle) {
            Collections.shuffle(questions, random);
        }
        session.setAttribute(SESSION_KEY, new QuizSession(chosen, questions));
        return "redirect:/quiz";
    }

    @GetMapping("/quiz")
    public String question(HttpSession session, Model model) {
        QuizSession quiz = current(session);
        if (quiz == null) {
            return "redirect:/";
        }
        if (quiz.isFinished()) {
            return "redirect:/quiz/results";
        }
        model.addAttribute("quiz", quiz);
        return "question";   // may contain an "error" flash attribute
    }

    @PostMapping("/quiz/answer")
    public String answer(@RequestParam(required = false) Boolean answer,
                         HttpSession session, RedirectAttributes redirect) {
        QuizSession quiz = current(session);
        if (quiz == null) {
            return "redirect:/";
        }
        if (quiz.isFinished()) {
            return "redirect:/quiz/results";
        }
        if (answer == null) {
            redirect.addFlashAttribute("error", "Please choose True or False.");
            return "redirect:/quiz";
        }
        quiz.submit(answer);
        return quiz.isFinished() ? "redirect:/quiz/results" : "redirect:/quiz";
    }

    @GetMapping("/quiz/results")
    public String results(HttpSession session, Model model) {
        QuizSession quiz = current(session);
        if (quiz == null) {
            return "redirect:/";
        }
        if (!quiz.isFinished()) {
            return "redirect:/quiz";
        }
        model.addAttribute("quiz", quiz);
        return "results";
    }

    @PostMapping("/quiz/restart")
    public String restart(HttpSession session) {
        session.removeAttribute(SESSION_KEY);
        return "redirect:/";
    }

    private QuizSession current(HttpSession session) {
        return (QuizSession) session.getAttribute(SESSION_KEY);
    }
}
