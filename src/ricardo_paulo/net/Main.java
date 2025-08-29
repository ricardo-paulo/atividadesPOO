package ricardo_paulo.net;

public class Main {
    public static void main(String[] args) {
        Ticket ticket1 = new Ticket();
        Ticket ticket2 = new Ticket("Flávia Portella", "Babaçulândia", 15.90);

        ticket1.setPrice(100);
        ticket1.applyDiscount(10);
        ticket2.applyDiscount(25);

        ticket1.showDetails();
        ticket2.showDetails();
    }
}
