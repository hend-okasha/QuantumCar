
public class Main {
    public static void main(String[] args) {
        CarFactory factory = new CarFactory();

        System.out.println("=== Gasoline Car ===");
        Car gasolineCar = factory.createCar("gasoline");
        gasolineCar.start();
        gasolineCar.accelerate();
        gasolineCar.accelerate();
        gasolineCar.brake();
        gasolineCar.brake();
        gasolineCar.stop();

        System.out.println("\n=== Electric Car ===");
        Car electricCar = factory.createCar("electric");
        electricCar.start();
        electricCar.accelerate();
        electricCar.accelerate();
        electricCar.brake();
        electricCar.brake();
        electricCar.stop();

        System.out.println("\n=== Hybrid Car ===");
        Car hybridCar = factory.createCar("hybrid");
        hybridCar.start();
        hybridCar.accelerate();
        hybridCar.accelerate();
        hybridCar.accelerate();
        hybridCar.brake();
        hybridCar.brake();
        hybridCar.brake();
        hybridCar.stop();

        System.out.println("\n=== Engine Replacement ===");
        Car replacementCar = factory.createCar("gasoline");
        replacementCar.start();
        replacementCar.accelerate();
        replacementCar.brake();
        replacementCar.stop();
        factory.replaceEngine(replacementCar, "electric");
        replacementCar.start();
        replacementCar.accelerate();
        replacementCar.brake();
        replacementCar.stop();

        System.out.println("\n=== Stop While Moving ===");
        Car movingCar = factory.createCar("electric");
        movingCar.start();
        movingCar.accelerate();
        movingCar.stop();
        movingCar.brake();
        movingCar.stop();

        System.out.println("\n=== Replace Engine While Running ===");
        Car runningCar = factory.createCar("gasoline");
        runningCar.start();
        try {
            factory.replaceEngine(runningCar, "electric");
        } catch (IllegalStateException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        runningCar.brake();
        runningCar.stop();

        System.out.println("\n=== Unknown Engine Type ===");
        try {
            factory.createCar("steam");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }
}