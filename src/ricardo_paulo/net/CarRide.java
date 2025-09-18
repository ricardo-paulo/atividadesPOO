package ricardo_paulo.net;

public class CarRide extends Ride {

    public CarRide (String driver, String passenger, double fare) {
        super(driver, passenger, fare);
    }

    @Override
    public void startRide () {
        System.out.println("A corrida de carro foi iniciada!");
        status = true;
    }

    @Override
    public void finishRide () {
        System.out.println("A corrida foi finalizada!");
        status = false;
    }

}
