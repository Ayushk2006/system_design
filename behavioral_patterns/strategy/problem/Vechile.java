package behavioral_patterns.strategy.problem;

public class Vechile {
    public void drive() {
        System.out.println("\n" + this.getClass().getSimpleName() + ":");
        System.out.println("Driving Capablity: Normal");
    }
}
