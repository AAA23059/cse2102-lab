package com.example.demo.model.questions;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/**
 * The question bank.
 * NOTE: the original version stored the list in a static field, so every
 * "new ArrayQuestionsTrueFalse()" appended five more copies of the questions.
 * The list is now per-instance.
 */
public class ArrayQuestionsTrueFalse {
    public static final String ALL = "All";
    public static final String PLANETS = "Planets";
    public static final String JAVA_SPRING = "Java & Spring";

    private final List<QuestionTrueFalse> arrayListQuestionsTF = new ArrayList<QuestionTrueFalse>();
    private int totalQuestions = 0;

    public ArrayQuestionsTrueFalse() {
        // Original starter questions (grammar fixed), now with categories and explanations.
        add(PLANETS, "The earth is the 3rd planet from its star", true,
                "Earth is the third planet from the Sun, after Mercury and Venus.");
        add(PLANETS, "The earth and mars have the same atmosphere", false,
                "Earth's air is mostly nitrogen and oxygen; Mars has a thin atmosphere that is mostly carbon dioxide.");
        add(PLANETS, "Saturn is the largest planet", false,
                "Jupiter is the largest planet. Saturn is second.");
        add(PLANETS, "Jupiter is the largest planet", true,
                "Jupiter is larger than all the other planets combined in mass.");
        add(PLANETS, "No planets are retrograde in our solar system", false,
                "From Earth, planets appear to move backward (retrograde) periodically, and Venus even rotates backward.");

        // Course-related questions.
        add(JAVA_SPRING, "Spring Boot includes an embedded Tomcat server by default in spring-boot-starter-web", true,
                "spring-boot-starter-web pulls in Tomcat, so you can run the app as a plain jar.");
        add(JAVA_SPRING, "Thymeleaf templates are normally placed in src/main/resources/templates", true,
                "That is the default location Spring Boot searches for Thymeleaf views.");
        add(JAVA_SPRING, "In Spring MVC, a method annotated with @GetMapping handles HTTP POST requests", false,
                "@GetMapping handles GET requests; use @PostMapping for POST.");
        add(JAVA_SPRING, "Java interfaces can declare default methods since Java 8", true,
                "Default methods were added in Java 8 to evolve interfaces without breaking implementers.");
        add(JAVA_SPRING, "A Java class can extend more than one class", false,
                "Java has single inheritance for classes; a class can implement many interfaces though.");
        add(JAVA_SPRING, "In Thymeleaf, th:text escapes HTML in the value it inserts", true,
                "th:text escapes by default; th:utext is the unescaped variant.");

        totalQuestions = arrayListQuestionsTF.size();
    }

    private void add(String category, String text, boolean answer, String explanation) {
        arrayListQuestionsTF.add(new QuestionTrueFalse(text, answer, category, explanation));
    }

    /** Wrap-around access, as in the original starter code. */
    public QuestionTrueFalse nextQuestion(int i) {
        return arrayListQuestionsTF.get(Math.floorMod(i, totalQuestions));
    }

    public int size() {
        return totalQuestions;
    }

    /** All questions (read-only view). */
    public List<QuestionTrueFalse> getAll() {
        return Collections.unmodifiableList(arrayListQuestionsTF);
    }

    /** Distinct category names in insertion order. */
    public List<String> getCategories() {
        Set<String> names = new LinkedHashSet<>();
        for (QuestionTrueFalse q : arrayListQuestionsTF) {
            names.add(q.getCategory());
        }
        return new ArrayList<>(names);
    }

    /** Questions in a category; "All" (or null) returns everything. Unknown category gives an empty list. */
    public List<QuestionTrueFalse> byCategory(String category) {
        if (category == null || ALL.equalsIgnoreCase(category)) {
            return new ArrayList<>(arrayListQuestionsTF);
        }
        List<QuestionTrueFalse> out = new ArrayList<>();
        for (QuestionTrueFalse q : arrayListQuestionsTF) {
            if (q.getCategory().equalsIgnoreCase(category)) {
                out.add(q);
            }
        }
        return out;
    }
}
