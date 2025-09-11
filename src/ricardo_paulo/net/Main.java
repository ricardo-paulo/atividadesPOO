package ricardo_paulo.net;

public class Main {
    public static void main(String[] args) {
        PaymentSlip slip = new PaymentSlip("Joel", 158.17);
        PaymentCard card = new PaymentCard("Lisa", 842.10, "1654984985419841", 147);
        PaymentPix pix = new PaymentPix("Gerson", 152.20, "ger.barb@email.com");

        System.out.println("---BOLETO---");
        slip.processPayment();
        slip.showReceipt();
        slip.showStatus();

        System.out.println("---CARTÃO---");
        card.processPayment();
        card.showReceipt();
        card.showStatus();

        System.out.println("---PIX---");
        pix.processPayment();
        pix.showReceipt();
        pix.showStatus();
    }
}
