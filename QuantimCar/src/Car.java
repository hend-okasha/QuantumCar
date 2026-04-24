public class Car {
    private static final int MAX_SPEED = 200;
private static final int SPEED_STEP = 20;

    private Engine engine;
    private int speed = 0;
    private boolean running = false;

    public Car(Engine engine) {
        this.engine = engine;
    }


    public void setEngine(Engine engine) {
        if (running) {
            throw new IllegalStateException("Cannot replace engine while the car is running.");
        }
        this.engine = engine;
        System.out.println("Engine replaced: " + engine.getClass().getSimpleName());
    }

    public void start() {
        if (running) {
            System.out.println("Car is already running.");
            return;
        }
        running = true;
        speed = 0;
        System.out.println("Car started at 0 km/h.");
    }

    public void stop() {
        if (!running) {
            System.out.println("Car is already stopped.");
            return;
        }
        if (speed != 0) {
            System.out.println("Cannot stop: speed must be 0 first (current: " + speed + " km/h).");
            return;
        }
        running = false;
        System.out.println("Car stopped.");
    }

    public void accelerate() {
        if (!running) {
            System.out.println("Cannot accelerate: car is not running.");
            return;
        }
        if (speed >= MAX_SPEED) {
            System.out.println("Already at max speed (" + MAX_SPEED + " km/h).");
            return;
        }
        for (int i = 0; i < SPEED_STEP; i++) {
            speed++;
            engine.increase();
        }
        System.out.println("Car speed: " + speed + " km/h");
    }

    public void brake() {
        if (!running) {
            System.out.println("Cannot brake: car is not running.");
            return;
        }
        if (speed == 0) {
            System.out.println("Already at 0 km/h.");
            return;
        }
        int steps = Math.min(SPEED_STEP, speed);
        for (int i = 0; i < steps; i++) {
            speed--;
            engine.decrease();
        }
        System.out.println("Car speed: " + speed + " km/h");
    }

    public int getSpeed() {
        return speed;
    }

}
