package ricardo_paulo.net;

public class PaymentPix extends Payment {

    private final String key;

    public PaymentPix(String payer, double value, String key) {
        super(payer, value);
        this.key = key;
    }

    public void processPayment() {
        System.out.println("OBTENDO DESTINATÁRIO...");
        System.out.println("PROCESSANDO...");
        System.out.println("PRONTO!");
        System.out.printf("Valor transferido para a chave %s.\n", key);
        status = true;
    }

}
