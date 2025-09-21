package ricardo_paulo.net;

public class Hospitalization extends Treatment {

    private int daysHospitalized;

    public Hospitalization(String patientName, String date, double baseValue, int daysHospitalized) {
        super(patientName, date, baseValue);
        this.daysHospitalized = daysHospitalized;
    }

    @Override
    protected void registerTreatment() {
        System.out.println("Registro de hospitalização realizado!");
        status = true;
    }

    @Override
    protected void finishTreatment() {
        double total = baseValue * daysHospitalized;
        System.out.printf("Valor total da internação é R$ %.2f\n", total);
        status = false;
    }
}