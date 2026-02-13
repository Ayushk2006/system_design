package structueral_patterns.decorator_design;

public class ChessTopping extends Topping {
    public ChessTopping(BasePizza pizza) {
        super(pizza);
    }

    @Override
    public int getCost() {
        return pizza.getCost() + 20;
    }

    @Override
    public void getDescription() {
        pizza.getDescription();
        System.out.println("Chess Topping");
    }
}
