package ricardo_paulo.net;

import java.util.concurrent.TimeUnit;

public class PaymentCard extends Payment {

    private final String cardNumber;
    private final int cvv;

    public PaymentCard(String payer, double value, String cardNumber, int cvv) {
        super(payer, value);
        this.cardNumber = cardNumber;
        this.cvv = cvv;
    }

    public void processPayment() {
        System.out.println("PROCESSANDO...");

        //Simula o delay de transações envolvendo cartões de crédito.
        try {
            TimeUnit.SECONDS.sleep(3);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        if (validateCard(cardNumber))
            System.out.println("TRANSAÇÃO PERMITIDA!");
        else
            System.out.println("TRANSAÇÃO NÃO PERMITIDA!");
        status = true;
    }

    private boolean validateCard(String number) {
        return number.strip().length() == 16;
    }
}