package behavioral_patterns.strategy.solution;

public interface DriveStrategy {
    public void drive();
}

class NormalDriveStrategy implements DriveStrategy {
    @Override
    public void drive() {
        System.out.println("Normal Drive Strategy");
    }
}

class SportDriveStrategy implements DriveStrategy {
    @Override
    public void drive() {
        System.out.println("Sport Drive Strategy modification");
    }
}
