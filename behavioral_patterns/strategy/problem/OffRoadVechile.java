package behavioral_patterns.strategy.problem;

public class OffRoadVechile extends Vechile {
    @Override()
    public void drive() {
        System.out.println("\n" + this.getClass().getSimpleName() + ":");
        System.out.println("Driving Capablity: Sports"); // OffRoadVechile is also need sport capability so code
                                                         // duplication is there.
    }
}
