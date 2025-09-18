package ricardo_paulo.net;

public class VanRide extends Ride {

    public VanRide (String driver, String passenger, double fare) {
        super(driver, passenger, fare);
    }

    @Override
    public void startRide () {
        System.out.println("A corrida de van foi iniciada!");
        status = true;
    }

    @Override
    void finishRide() {
        System.out.println("A corrida de van foi finalizada!");
        fare *= 1.2; // Valor referente ao total com acréscimo de 20%.
        System.out.printf("Valor total da corrida: R$ %.2f\n", fare);
        status = false;
    }
}
