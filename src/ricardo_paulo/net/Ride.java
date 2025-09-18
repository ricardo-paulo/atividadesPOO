package ricardo_paulo.net;

public abstract class Ride {

    protected String driver;
    protected String passenger;
    protected double fare;
    protected boolean status;

    public Ride(String driver, String passenger, double fare) {
        this.driver = driver;
        this.passenger = passenger;
        this.fare = fare;
    }

    abstract void startRide ();
    abstract void finishRide ();

    public void showReceipt () {
        System.out.printf("Motorista: %s\nPassageiro (a): %s\nValor: %.2f\nEm andamento: %b\n",
                driver, passenger, fare, status);
    }

    public void rateDriver (int rate) {
        System.out.printf("Você recebeu uma avaliação de %d estrelas!\n", rate);
        if (rate <= 2) System.out.println("MELHORE!!!");
    }
}