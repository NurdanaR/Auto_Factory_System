package car;

public class MercedesFactory implements MercedesAbstractFactory{
    @Override
    public Car createSedan() {
        return new MercedesSedan();
    }

    @Override
    public Car createSUV() {
        return new MercedesSUV();
    }
}
