package lab03.week2.u;

import static org.junit.Assert.*;
import org.junit.Test;

import week2.c.PizzaType;
import week2.c.TranslatePizzaType;

public class TranslatePizzaTypeTest {

    @Test
    public void testCheeseTranslation() {
        assertEquals(
            "Cheese",
            TranslatePizzaType.fromPizzaTypeEnumToString(PizzaType.CHEESE)
        );
    }

    @Test
    public void testGreekTranslation() {
        assertEquals(
            "Greek",
            TranslatePizzaType.fromPizzaTypeEnumToString(PizzaType.GREEK)
        );
    }

    @Test
    public void testPepperoniTranslation() {
        assertEquals(
            "Pepperoni",
            TranslatePizzaType.fromPizzaTypeEnumToString(PizzaType.PEPPERONI)
        );
    }

    @Test
    public void testGlutenFreeTranslation() {
        assertEquals(
            "Gluten free",
            TranslatePizzaType.fromPizzaTypeEnumToString(PizzaType.GLUTEN_FREE)
        );
    }
}