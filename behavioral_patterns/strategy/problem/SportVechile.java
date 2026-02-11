package behavioral_patterns.strategy.problem;

public class SportVechile extends Vechile {
    @Override()
    public void drive() {
        System.out.println("\n" + this.getClass().getSimpleName() + ":");
        System.out.println("Driving Capablity: Sports");
    }
}
