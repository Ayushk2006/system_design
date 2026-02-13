package structueral_patterns.decorator_design;

public class PannerPizza implements BasePizza {
    @Override
    public int getCost() {
        return 100;
    }

    @Override
    public void getDescription() {
        System.out.println("Panner Pizza");
    }
}
