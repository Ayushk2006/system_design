package solid_principles.liskove_substitution;

public interface BikeLSP {
    public void accelerate();

    public void brake();
}

class Engine {
    public void turnOnEngine() {
        System.out.println("Engine turned on");
    }

    public void turnOffEngine() {
        System.out.println("Engine turned off");
    }
}

class Motorcycle extends Engine implements BikeLSP {
    @Override
    public void accelerate() {
        System.out.println("Accelerating Bike....");
    }

    @Override
    public void brake() {
        System.out.println("Braking Bike....");
    }
}

class Bicycle implements BikeLSP {
    @Override
    public void accelerate() {
        System.out.println("Accelerating Bicycle....");
    }

    @Override
    public void brake() {
        System.out.println("Braking Bicycle....");
    }
}

class Main {
    public static void main(String[] args) {
        Motorcycle motorcycle = new Motorcycle();
        motorcycle.accelerate();
        motorcycle.brake();
        motorcycle.turnOnEngine();
        motorcycle.turnOffEngine();

        BikeLSP bicycle = new Bicycle();
        bicycle.accelerate();
        bicycle.brake();
    }
}
