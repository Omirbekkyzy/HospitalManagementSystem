public class Patient extends Person implements Billable {
    private String diagnosis;
    private double outstandingBalance;

    public Patient() {
        super();
        this.diagnosis = "Not assigned";
        this.outstandingBalance = 0.0;
    }

    public Patient(String name, int age, String diagnosis, double outstandingBalance) {
        super(name, age);
        this.diagnosis = isValidDiagnosis(diagnosis) ? diagnosis.trim() : "Not assigned";
        this.outstandingBalance = isValidBalance(outstandingBalance) ? outstandingBalance : 0.0;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public double getOutstandingBalance() {
        return outstandingBalance;
    }

    public void setDiagnosis(String diagnosis) {
        if (isValidDiagnosis(diagnosis)) {
            this.diagnosis = diagnosis.trim();
        }
    }

    private boolean isValidDiagnosis(String value) {
        return Person.isNonBlank(value);
    }

    private boolean isValidBalance(double value) {
        return Person.isFiniteNonNegative(value);
    }

    private boolean isValidTransactionAmount(double amount) {
        return Double.isFinite(amount) && amount > 0.0;
    }

    @Override
    public boolean addCharge(double amount) {
        if (!isValidTransactionAmount(amount)) {
            return false;
        }
        double updated = this.outstandingBalance + amount;
        if (!Double.isFinite(updated)) {
            return false;
        }
        this.outstandingBalance = updated;
        return true;
    }

    @Override
    public boolean payBill(double amount) {
        if (!isValidTransactionAmount(amount) || amount > this.outstandingBalance) {
            return false;
        }
        double updated = this.outstandingBalance - amount;
        if (!isValidBalance(updated)) {
            return false;
        }
        this.outstandingBalance = updated;
        return true;
    }

    @Override
    public void displayInfo() {
        System.out.println(
                "Patient [ID=" + id +
                        ", Name=" + getName() +
                        ", Age=" + getAge() +
                        ", Diagnosis=" + diagnosis +
                        ", Balance=" + outstandingBalance + "]"
        );
    }

    @Override
    public String toString() {
        return "Patient{id=" + id +
                ", name='" + getName() + '\'' +
                ", age=" + getAge() +
                ", diagnosis='" + diagnosis + '\'' +
                ", outstandingBalance=" + outstandingBalance + "}";
    }
}