// Component
abstract class Pizza {
    String description = "Unknown Pizza";
    public String getDescription() { return description; }
    public abstract int getCost();
}

// Concrete Components
class Margherita extends Pizza {
    public Margherita() { description = "Margherita"; }
    public int getCost() { return 100; }
}
class FarmHouse extends Pizza {
    public FarmHouse() { description = "FarmHouse"; }
    public int getCost() { return 200; }
}

// Abstract Decorator
abstract class ToppingsDecorator extends Pizza {
    public abstract String getDescription();
}

// Concrete Decorators (Toppings)
class Cheese extends ToppingsDecorator {
    Pizza pizza;
    public Cheese(Pizza pizza) { this.pizza = pizza; }
    public String getDescription() { return pizza.getDescription() + ", Cheese"; }
    public int getCost() { return 20 + pizza.getCost(); }
}
class Tomato extends ToppingsDecorator {
    Pizza pizza;
    public Tomato(Pizza pizza) { this.pizza = pizza; }
    public String getDescription() { return pizza.getDescription() + ", Tomato"; }
    public int getCost() { return 10 + pizza.getCost(); }
}

// Client Code
Pizza pizza = new Margherita();
pizza = new Cheese(pizza);   // Add Cheese
pizza = new Tomato(pizza);   // Then add Tomato
System.out.println(pizza.getDescription() + " Cost:" + pizza.getCost());
