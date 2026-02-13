package structueral_patterns.decorator_design;

public class Pizza {
    public static void main(String[] args) {

        Topping pizza = new ChessTopping(new PannerPizza());
        Topping pizza2 = new PannerTopping(new ChessTopping(new PannerPizza()));
        System.out.println(pizza.getCost());
        System.out.println(pizza2.getCost());
        pizza.getDescription();
        pizza2.getDescription();
    }
}
