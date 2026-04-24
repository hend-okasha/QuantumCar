public class MixedHybridEngine implements Engine{

    private static final int ELECTRIC_THRESHOLD = 50;

    private final ElectronicEngine electricEngine = new ElectronicEngine();
    private final GasolineEngine gasolineEngine = new GasolineEngine();

    private int currentSpeed = 0;

    @Override
    public void increase() {
        currentSpeed++;
        activeEngine().increase();
    }

    @Override
    public void decrease() {
        if (currentSpeed > 0) {
            currentSpeed--;
        }
        activeEngine().decrease();
    }

    private Engine activeEngine() {
        return currentSpeed < ELECTRIC_THRESHOLD ? electricEngine : gasolineEngine;
    }
}
