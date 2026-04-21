public abstract class Payment {
    protected double amount;
    protected String status;

    public Payment(double amount) {
        this.amount = amount;
        this.status = "PENDING";
    }

    public void logTransaction() {
        System.out.println("[LOG] Transaction of IDR " + amount + " is " + status);
    }

    public abstract void processPayment();
}