I built my system by creating 9 files. They each had their own function; The pizzatype files each extended the pizza class. Pizza.java allowed for a Pizza class to be made (and to print each function of PizzaStore (prepare, bake, etc..)).  To test, we used Junit 4. To generate the class files use ("javac week2/c/*.java"), ("javac -cp ".week2/junit-4.13.2.jar:week2/hamcrest-core.1.3.jar" week2/u/*.java). I then ran the tests by using this command: "java -cp ".:week2/junit-4.13.2.jar:week2/hamcrest-core-1.3.jar" org.junit.runner.JUnitCore week2.u.PizzaFactoryTest week2.u.TranslatePizzaTypeTest" It results in a few lines that read:

JUnit version 4.13.2
.....
Time: X.XXX (editors note: it was 0.012 for me)

OK (8 tests)
