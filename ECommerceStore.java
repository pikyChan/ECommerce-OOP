public class ECommerceStore {
    public static void main(String[] args) {
        // Simulasi Pelanggan A
        System.out.println("--- Skenario Pelanggan A (BCA) ---");
        double tagihanA = 50000;
        Checkout cartA = new Checkout(tagihanA);
        cartA.processOrder(new BCAPayment(tagihanA));

        System.out.println();

        // Simulasi Pelanggan B
        System.out.println("--- Skenario Pelanggan B (Mandiri) ---");
        double tagihanB = 75000;
        Checkout cartB = new Checkout(tagihanB);
        cartB.processOrder(new MandiriPayment(tagihanB));
    }
}