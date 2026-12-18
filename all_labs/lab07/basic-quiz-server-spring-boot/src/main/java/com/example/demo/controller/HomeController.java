package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.SessionAttributes;

import com.example.demo.model.Count;
import com.example.demo.model.Greeting;
import com.example.demo.model.questions.ArrayQuestionsTrueFalse;

@SessionAttributes("count")
@Controller
public class HomeController {

	private final ArrayQuestionsTrueFalse bank = new ArrayQuestionsTrueFalse();

	@GetMapping("/")
	public String home(Model model) {
		model.addAttribute("categories", bank.getCategories());
		model.addAttribute("totalQuestions", bank.size());
		return "home";  // for home.html
	}

	@GetMapping("/greeting")
	public String greetingForm(Model model) {
		model.addAttribute("greeting", new Greeting());
		model.addAttribute("count", new Count());
		return "greeting";
	}

	@PostMapping("/greeting")
	public String greetingSubmit(@ModelAttribute Greeting greeting, @ModelAttribute Count count, Model model) {
		model.addAttribute("greeting", greeting);
		model.addAttribute("count", count);
		return "result";
	}

	/** Old starter URLs now send people to the new quiz. */
	@GetMapping({"/get_question", "/get-question"})
	public String legacyQuestionUrl() {
		return "redirect:/quiz";
	}
}
