package car;

public class ToyotaFactory implements ToyotaAbstractFactory{
    @Override
    public Car createSedan(){
        return new ToyotaSedan();
    }

    @Override
    public Car createSUV(){
        return new ToyotaSUV();
    }
}
