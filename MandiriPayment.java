public class MandiriPayment extends Payment {
    public MandiriPayment(double amount) {
        super(amount);
    }

    @Override
    public void processPayment() {

        System.out.println("Connecting to Mandiri API...");
        this.status = "SUCCESS";
        System.out.println("Mandiri Payment Successful!");
    }
}