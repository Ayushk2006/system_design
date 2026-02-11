package behavioral_patterns.strategy.solution;

public class Main {
    public static void main(String[] args) {
        Vechile vechile = new PassengerVechile(new NormalDriveStrategy());
        vechile.drive();

        Vechile vechile2 = new SportVechile(new SportDriveStrategy());
        vechile2.drive();

        Vechile vechile3 = new OffRoadVechile(new SportDriveStrategy());
        vechile3.drive();
    }
}
