package ricardo_paulo.net;

public class Main {
    public static void main(String[] args) {
        Consultation consult = new Consultation("Joana", "21/04/2025", 400, true);
        Exam exam = new Exam("Mário", "10/04/2025", 100, 20);
        Hospitalization hospitalization = new Hospitalization("Bruno", "20/05/2025", 500, 10);
        Surgery surgery = new Surgery("Patrícia", "12/02/2025", 12000, 5000);

        consult.registerTreatment();
        consult.finishTreatment();
        consult.issueInvoice();

        exam.registerTreatment();
        exam.finishTreatment();
        exam.issueInvoice();

        hospitalization.registerTreatment();
        hospitalization.finishTreatment();
        hospitalization.issueInvoice();

        surgery.registerTreatment();
        surgery.finishTreatment();
        surgery.issueInvoice();
    }
}
