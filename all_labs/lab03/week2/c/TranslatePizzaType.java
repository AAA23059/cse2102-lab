package lab03.week2.c;

public class TranslatePizzaType {
    public static String fromPizzaTypeEnumToString(PizzaType theTypeofPizza) {

        switch (theTypeofPizza) {

            case CHEESE:
                return "Cheese";


            case GREEK:
                return "Greek";
            
            case PEPPERONI:
                return "Pepperoni";

            case GLUTEN_FREE:
                return "Gluten free";
            
            default:
                return "Unknown";
        }

    } 



}
