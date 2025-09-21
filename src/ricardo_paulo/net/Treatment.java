package ricardo_paulo.net;

public abstract class Treatment {

    protected String patientName;
    protected String date;
    protected double baseValue;
    protected boolean status;

    public Treatment(String patientName, String date, double baseValue) {
        this.patientName = patientName;
        this.date = date;
        this.baseValue = baseValue;
    }

    protected abstract void registerTreatment ();
    protected abstract void finishTreatment ();

    protected void issueInvoice () {

    }
}
