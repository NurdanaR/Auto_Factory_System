package car;

public class Main {
    public static void main(String[] args) {
        CarFactory mercedesFactory = new CarFactory(new MercedesFactory());
        Car mercedesSedan = mercedesFactory.buildSedan();
        mercedesSedan.drive();

        CarFactory toyotaFactory = new CarFactory(new ToyotaFactory());
        Car toyotaSUV = toyotaFactory.buildSUV();
        toyotaSUV.drive();
    }
}
