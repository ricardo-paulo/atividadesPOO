package ricardo_paulo.net;

public class Exam extends Treatment {

    private double additionalFee;

    public Exam(String patientName, String date, double baseValue, double additionalFee) {
        super(patientName, date, baseValue);
        this.additionalFee = additionalFee;
    }

    @Override
    protected void registerTreatment() {
        System.out.println("Registro de exame realizado!");
        status = true;
    }

    @Override
    protected void finishTreatment() {
        double total = baseValue + additionalFee;
        System.out.printf("O valor final do exame foi de R$ %.2f.\n", total);
        status = false;
    }
}
