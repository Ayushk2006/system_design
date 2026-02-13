package structueral_patterns.decorator_design;

public class PannerTopping extends Topping {
    public PannerTopping(BasePizza pizza) {
        super(pizza);
    }

    @Override
    public int getCost() {
        return pizza.getCost() + 30;
    }

    @Override
    public void getDescription() {
        pizza.getDescription();
        System.out.println("Panner Topping");
    }

}
