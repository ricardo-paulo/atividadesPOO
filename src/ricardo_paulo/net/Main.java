package ricardo_paulo.net;

public class Main {
    public static void main(String[] args) {
        Ingress myIngress = new Ingress("Todas as suas apostas", 2, 15.90);
        myIngress.showIngress();
        myIngress.applyDiscount(30);
        myIngress.showIngress();
        myIngress.applyDiscount(2, true);
        myIngress.showIngress();
    }
}
