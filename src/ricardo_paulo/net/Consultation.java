package ricardo_paulo.net;

public class Consultation extends Treatment {

    private boolean hasHealthPlan;

    public Consultation(String patientName, String date, double baseValue, boolean hasHealthPlan) {
        super(patientName, date, baseValue);
        this.hasHealthPlan = hasHealthPlan;
    }

    @Override
    protected void registerTreatment() {
        System.out.println("Registro de consulta realizado!");
        status = true;
    }

    @Override
    protected void finishTreatment() {
        if (hasHealthPlan) baseValue *= 0.8; // Valor referente ao total menos 20%.
        status = false;
    }
}
