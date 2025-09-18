package ricardo_paulo.net;

public class Main {
    public static void main(String[] args) {

        CarRide ride1 = new CarRide("Cleiton", "Mariana", 21.19);
        MotorcycleRide ride2 = new MotorcycleRide("Vanessa", "Eduarda", 142.00);
        VanRide ride3 = new VanRide("Adailton", "Davi", 150.42);
        PremiumRide ride4 = new PremiumRide("Luis", "Bruno", 102.00);

        ride1.startRide();
        ride1.finishRide();
        ride1.showReceipt();
        ride1.rateDriver(3);

        System.out.println("-------------------------------------------------------");

        ride2.startRide();
        ride2.finishRide();
        ride2.showReceipt();
        ride2.rateDriver(2);

        System.out.println("-------------------------------------------------------");

        ride3.startRide();
        ride3.finishRide();
        ride3.showReceipt();
        ride3.rateDriver(5);

        System.out.println("-------------------------------------------------------");

        ride4.startRide();
        ride4.finishRide();
        ride4.showReceipt();
        ride4.rateDriver(5);

    }
}
