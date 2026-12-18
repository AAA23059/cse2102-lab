package com.example.demo.controller;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class MyRestControllerTest {
  private final MyRestController c = new MyRestController();

  // Password quality
  @Test void emptyPasswordIsWeak()  { assertEquals("Weak", MyRestController.evaluatePassword("")); }
  @Test void shortPasswordIsWeak()  { assertEquals("Weak", MyRestController.evaluatePassword("abc")); }
  @Test void mediumPassword()       { assertEquals("Medium", MyRestController.evaluatePassword("Abcdefg1")); }
  @Test void strongPassword()       { assertEquals("Strong", MyRestController.evaluatePassword("Abc123!xyzABC")); }
  @Test void endpointFormatsResult() {
    assertEquals("Password quality: Strong\n", c.passwordQuality("Abc123!xyzABC"));
  }

  // Email validity
  @Test void validEmail()   { assertTrue(c.isEmailValid("alan@ias.edu").contains("Valid email address.")); }
  @Test void invalidEmailNoDot() { assertTrue(c.isEmailValid("alan@iasedu").contains("Invalid email address.")); }
  @Test void invalidEmailNoAt()  { assertTrue(c.isEmailValid("alan.ias.edu").contains("Invalid email address.")); }

  // Other endpoints
  @Test void rootSaysGoodDay() { assertEquals("Good day!", c.getRoot()); }
  @Test void echoReturnsData() { assertEquals("Echo: hello", c.say_hi_back("hello")); }
}
