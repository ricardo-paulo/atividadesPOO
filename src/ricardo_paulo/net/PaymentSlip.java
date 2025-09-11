package ricardo_paulo.net;

import java.util.Random;

public class PaymentSlip extends Payment {

    private String barsCode = "";

    public PaymentSlip (String payer, double value) {
        super(payer, value);
        generateBarsCode();
    }

    public void processPayment() {
        System.out.println("BOLETO GERADO");
        status = true;
    }

    public void generateBarsCode() {
        Random rand = new Random();

        for (int i = 0; i < 20; i++) {
            int randomNumb = rand.nextInt(10);
            barsCode = barsCode.concat(String.valueOf(randomNumb));
        }
    }

}
