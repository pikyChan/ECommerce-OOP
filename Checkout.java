public class Checkout {
    private double totalAmount;

    public Checkout(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public void processOrder(Payment paymentMethod) {
        System.out.println("Memulai proses checkout sebesar: IDR " + totalAmount);

        if (paymentMethod.amount == this.totalAmount) {
            paymentMethod.processPayment();
            paymentMethod.logTransaction();
            System.out.println("Pesanan sedang disiapkan!");
        } else {
            System.out.println("Gagal: Nominal pembayaran tidak sesuai dengan tagihan.");
        }
    }
}