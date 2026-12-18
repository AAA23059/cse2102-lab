package com.example.demo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyRestController {

  @GetMapping(path = "/")
  @ResponseStatus(HttpStatus.OK)
  public String getRoot() {
    return "Good day!";
  }

  // curl.exe -X POST -H "Content-Type: application/json" "http://localhost:8081/say-hi-back?data=Hi_there"
  @PostMapping(path = "/say-hi-back", consumes = "application/json")
  @ResponseStatus(HttpStatus.CREATED)
  public String say_hi_back(@RequestParam(value = "data",
      defaultValue = "Enjoy your day!\n") String data) {
    return "Echo: " + data;
  }

  // curl.exe -X POST -H "Content-Type: application/json" "http://localhost:8081/email-address-valid?email=alan@ias.edu"
  // curl.exe -X POST -H "Content-Type: application/json" "http://localhost:8081/email-address-valid?email=alan@iasedu"
  @PostMapping(path = "/email-address-valid", consumes = "application/json")
  @ResponseStatus(HttpStatus.CREATED)
  public String isEmailValid(@RequestParam(value = "email") String email) {
    String data;
    if (email.contains("@") && email.contains(".")) {
      data = "Valid email address.";
    } else {
      data = "Invalid email address.";
    }
    return "Email check: " + email + " is " + data + "\n";
  }

  // curl.exe -X POST -H "Content-Type: application/json" "http://localhost:8081/password-quality?password=Abc123!xyzABC"
  @PostMapping(path = "/password-quality", consumes = "application/json")
  @ResponseStatus(HttpStatus.CREATED)
  public String passwordQuality(@RequestParam(value = "password") String password) {
    return "Password quality: " + evaluatePassword(password) + "\n";
  }

  /**
   * Scores a password out of 6 points: length >= 8, length >= 12, lowercase,
   * uppercase, digit, special character.
   * 0-2 = Weak, 3-4 = Medium, 5-6 = Strong.
   */
  public static String evaluatePassword(String p) {
    int score = 0;
    if (p.length() >= 8)  score++;
    if (p.length() >= 12) score++;
    if (p.chars().anyMatch(Character::isLowerCase)) score++;
    if (p.chars().anyMatch(Character::isUpperCase)) score++;
    if (p.chars().anyMatch(Character::isDigit))     score++;
    if (p.chars().anyMatch(c -> !Character.isLetterOrDigit(c))) score++;
    if (score <= 2) return "Weak";
    if (score <= 4) return "Medium";
    return "Strong";
  }
}
