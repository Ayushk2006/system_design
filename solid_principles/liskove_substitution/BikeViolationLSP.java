package solid_principles.liskove_substitution;

public interface BikeViolationLSP {
    public void turnOnEngine();

    public void turnOffEngine();

    public void accelerate();

    public void brake();
}

class Motorcycle implements BikeViolationLSP {
    @Override
    public void turnOnEngine() {
        System.out.println("Engine turned on");
    }

    @Override
    public void turnOffEngine() {
        System.out.println("Engine turned off");
    }

    @Override
    public void accelerate() {
        System.out.println("Accelerating");
    }

    @Override
    public void brake() {
        System.out.println("Braking");
    }
}

class Bicycle implements BikeViolationLSP {
    // bicycle does not have an engine so we are throwing exception and
    // violating LSP principle
    @Override
    public void turnOnEngine() {
        throw new UnsupportedOperationException("Bicycle does not have an engine");
    }

    // bicycle does not have an engine so we are throwing exception and
    // violating LSP principle
    @Override
    public void turnOffEngine() {
        throw new UnsupportedOperationException("Bicycle does not have an engine");
    }

    @Override
    public void accelerate() {
        System.out.println("Accelerating");
    }

    @Override
    public void brake() {
        System.out.println("Braking");
    }
}

class Main {
    public static void main(String[] args) {
        BikeViolationLSP motorcycle = new Motorcycle();
        motorcycle.turnOnEngine();
        motorcycle.accelerate();
        motorcycle.brake();
        motorcycle.turnOffEngine();

        BikeViolationLSP bicycle = new Bicycle();
        bicycle.accelerate();
        bicycle.brake();
        bicycle.turnOnEngine(); // it will throw exception
        bicycle.turnOffEngine(); // it will throw exception
    }
}
