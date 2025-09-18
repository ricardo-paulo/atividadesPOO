package ricardo_paulo.net;

public class PremiumRide extends Ride {

    public PremiumRide (String driver, String passenger, double fare) {
        super(driver, passenger, fare);
    }

    @Override
    void startRide() {
        System.out.printf("Bom dia, sr(a). %s! Sua corrida premium está sendo iniciada.\n", passenger);
        status = true;
    }

    @Override
    void finishRide() {
        System.out.printf("Sr(a). %s, sua corrida premium está sendo finalizada. Foi um prazer!\n", passenger);
        fare *= 1.5;
        System.out.printf("O valor total da corrida premium ficou em: R$ %.2f\n", fare);
        status = false;
    }
}
