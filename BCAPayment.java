public class BCAPayment extends Payment {
    public BCAPayment(double amount) {
        super(amount); 
    }

    @Override
    public void processPayment() {

        System.out.println("Processing BCA Virtual Account...");
        this.status = "SUCCESS";
        System.out.println("BCA Payment Successful!");
    }
}