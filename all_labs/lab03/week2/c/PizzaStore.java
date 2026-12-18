package week2.c;

public class PizzaStore {

    private PizzaFactory pizzaFactory;

    public PizzaStore() {
        pizzaFactory = new PizzaFactory();
    }

    public Pizza pizzaOrder(PizzaType type) {

        Pizza pizza = pizzaFactory.pizzaOrder(type);

        pizza.prepare();
        pizza.bake();
        pizza.cut();
        pizza.box();

        return pizza;
    }
    public static void main(String[] args) {
        // your main code here
         PizzaStore store = new PizzaStore();

         Pizza pizza = store.pizzaOrder(PizzaType.CHEESE);

         System.out.println("Pizza order complete!");



    }
}