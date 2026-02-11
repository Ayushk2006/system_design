package behavioral_patterns.strategy.problem;

public class Main {
    public static void main(String[] args) {
        Vechile vechile = new PassengerVechile();
        vechile.drive();

        Vechile vechile2 = new SportVechile();
        vechile2.drive();

        Vechile vechile3 = new OffRoadVechile();
        vechile3.drive();
    }

}
