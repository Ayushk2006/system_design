package structueral_patterns.decorator_design;

// it has base pizza and it will implement base pizza
public abstract class Topping implements BasePizza {
    BasePizza pizza;

    public Topping(BasePizza pizza) {
        this.pizza = pizza;
    }
}
