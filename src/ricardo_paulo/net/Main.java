package ricardo_paulo.net;

public class Main {
    public static void main(String[] args) {
        Order newOrder = new Order("Francisco Juarez");
        newOrder.addItem(120);
        newOrder.addItem(10);
        newOrder.addItem(64);
        newOrder.addItem(123.40);
        newOrder.showResume();
        newOrder.cancelOrder();
        newOrder.showResume();
    }
}
