public class CarFactory {

    public Car createCar(String type) {
        Engine engine = buildEngine(type);
        return new Car(engine);
    }

    public void replaceEngine(Car car, String type) {
        Engine engine = buildEngine(type);
        car.setEngine(engine);
    }

    private Engine buildEngine(String type) {
        switch (type) {
            case "gasoline": return new GasolineEngine();
            case "electric": return new ElectronicEngine();
            case "hybrid":   return new MixedHybridEngine();
            default: throw new IllegalArgumentException("Unknown engine type: " + type);
        }

    }

}
