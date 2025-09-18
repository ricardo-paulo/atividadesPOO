package ricardo_paulo.net;

public class MotorcycleRide extends Ride {

    public MotorcycleRide (String driver, String passenger, double fare) {
        super(driver, passenger, fare);
    }

    @Override
    public void startRide () {
        System.out.println("A corrida de moto foi iniciada!");
        status = true;
    }

    @Override
    public void finishRide () {
        System.out.println("A corrida de moto foi finalizada!");
        fare *= 0.9; // Valor referente a ao total menos 10%.
        System.out.printf("Valor final da corrida: R$ %.2f\n", fare);
        status = false;
    }

}
