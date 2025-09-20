package car;

public class CarFactory {
    private final CarAbstractFactory factory;

    public CarFactory(CarAbstractFactory factory) {
        this.factory = factory;
    }

    public Car buildSedan() {
        return factory.createSedan();
    }

    public Car buildSUV() {
        return factory.createSUV();
    }
}
