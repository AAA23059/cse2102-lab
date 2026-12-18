# Lab 02 Architecture: Pizza Store

## Diagram

```mermaid
classDiagram
    class PizzaType {
        <<enumeration>>
        CHEESE
        GREEK
        PEPPERONI
        GLUTEN_FREE
    }
    class Pizza {
        <<abstract>>
        #name String
        +prepare()
        +bake()
        +cut()
        +box()
        +getName() String
    }
    class CheesePizza
    class GreekPizza
    class PepperoniPizza
    class GlutenFreePizza
    class PizzaFactory {
        +pizzaOrder(PizzaType) Pizza
    }
    class PizzaStore {
        -pizzaFactory PizzaFactory
        +pizzaOrder(PizzaType) Pizza
    }
    class TranslatePizzaType {
        +fromPizzaTypeEnumToString(PizzaType) String$
    }
    Pizza <|-- CheesePizza
    Pizza <|-- GreekPizza
    Pizza <|-- PepperoniPizza
    Pizza <|-- GlutenFreePizza
    PizzaStore --> PizzaFactory : delegates creation
    PizzaFactory ..> Pizza : creates
    PizzaFactory ..> PizzaType : switches on
    TranslatePizzaType ..> PizzaType
```

## How it fits together

`PizzaStore.pizzaOrder(type)` asks `PizzaFactory` for a pizza, then runs the fixed steps `prepare()`, `bake()`, `cut()`, `box()` on it. Each concrete pizza only sets its own `name`. `PizzaType` is an enum so callers can't ask for a pizza that doesn't exist. `TranslatePizzaType` converts an enum value to a display string.

## Pattern discussion

- **Simple Factory** (`PizzaFactory`). All the `new CheesePizza()` and similar calls sit in one place. `PizzaStore` depends only on the abstract `Pizza`, so adding a pizza means adding a class and one `case`, with no change to the ordering code.
- **Inheritance and polymorphism** (`Pizza` and its subclasses). The base class defines the common steps and subclasses vary the name. The store calls `pizza.bake()` without knowing which pizza it holds.
- **Fixed workflow.** `PizzaStore.pizzaOrder` always runs the same four steps in order, which resembles Template Method, although here the steps live in the store rather than in an overridable base method.

**Trade-offs:** the factory's `switch` must be edited for every new type, which breaks the open/closed principle. A full Factory Method (one store subclass per region) would avoid that but is more than this lab needs. The factory also returns `null` for an unknown type, and `PizzaStore` would then fail on `pizza.prepare()`.
