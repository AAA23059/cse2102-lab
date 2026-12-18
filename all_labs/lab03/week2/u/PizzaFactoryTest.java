package lab03.week2.u;

import static org.junit.Assert.*;
import org.junit.Test;

import week2.c.Pizza;
import week2.c.PizzaFactory;
import week2.c.PizzaType;
import week2.c.CheesePizza;
import week2.c.GreekPizza;
import week2.c.PepperoniPizza;
import week2.c.GlutenFreePizza;

public class PizzaFactoryTest {

    @Test
    public void testCheesePizza() {
        PizzaFactory factory = new PizzaFactory();

        Pizza pizza = factory.pizzaOrder(PizzaType.CHEESE);

        assertTrue(pizza instanceof CheesePizza);
    }

    @Test
    public void testGreekPizza() {
        PizzaFactory factory = new PizzaFactory();

        Pizza pizza = factory.pizzaOrder(PizzaType.GREEK);

        assertTrue(pizza instanceof GreekPizza);
    }

    @Test
    public void testPepperoniPizza() {
        PizzaFactory factory = new PizzaFactory();

        Pizza pizza = factory.pizzaOrder(PizzaType.PEPPERONI);

        assertTrue(pizza instanceof PepperoniPizza);
    }

    @Test
    public void testGlutenFreePizza() {
        PizzaFactory factory = new PizzaFactory();

        Pizza pizza = factory.pizzaOrder(PizzaType.GLUTEN_FREE);

        assertTrue(pizza instanceof GlutenFreePizza);
    }
}