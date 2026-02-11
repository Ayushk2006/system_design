package behavioral_patterns.strategy.solution;

public class Vechile {
    DriveStrategy driveStrategy;

    public Vechile(DriveStrategy driveStrategy) {
        this.driveStrategy = driveStrategy;
    }

    public void drive() {
        this.driveStrategy.drive();
    }
}
