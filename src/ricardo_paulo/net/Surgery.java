package ricardo_paulo.net;

public class Surgery extends Treatment {

    private double teamCost;

    public Surgery(String patientName, String date, double baseValue, double teamCost) {
        super(patientName, date, baseValue);
        this.teamCost = teamCost;
    }

    @Override
    protected void registerTreatment() {
        System.out.println("Registro de cirurgia concluído com sucesso!");
        status = true;
    }

    @Override
    protected void finishTreatment() {
        double total = baseValue + teamCost;
        System.out.println("A cirurgia a seguir possui um alto gral de complexidade!");
        System.out.printf("O valor total é R$ %.2f\n", total);
    }
}
