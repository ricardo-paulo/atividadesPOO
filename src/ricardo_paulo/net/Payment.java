package ricardo_paulo.net;

abstract class Payment {

    protected double value;
    protected String payer;
    protected boolean status = false;

    public Payment (String payer, double value) {
        this.payer = payer;
        this.value = value;
    }

    abstract void processPayment();

    public void showReceipt() {
        System.out.printf("Pagador: %s\n", payer);
        System.out.printf("Valor: R$ %.2f\n", value);
    }

    public void showStatus() {
        System.out.printf("Processado: %b\n", status);
    }

}
