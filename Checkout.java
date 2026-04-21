public class Checkout {
    private Pembayaran metodePembayaran;
    private double total;

    public Checkout(Pembayaran metode, double total) {
        this.metodePembayaran = metode;
        this.total = total;
    }

    public void konfirmasiPembayaran() {
        System.out.println("\nMemulai Proses Checkout...");
        metodePembayaran.otorisasi(total);
        metodePembayaran.prosesTransaksi();
        System.out.println("Final Status: " + metodePembayaran.getStatus());
    }
}