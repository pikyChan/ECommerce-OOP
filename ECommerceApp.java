public class ECommerceApp {
    public static void main(String[] args) {

        double totalBelanja = 450000.0;
        String userID = "USR-2026-001";
        String nomorVABank = "887700214455"; 

        System.out.println("--- PORTAL PEMBAYARAN PELANGGAN ---");
        System.out.println("Customer ID : " + userID);
        System.out.println("Total Bayar : Rp" + totalBelanja);
        System.out.println("==============================================");

        // Contoh 1: Checkout menggunakan Transfer Bank
        System.out.println("\n[METODE: TRANSFER BANK]");
        Pembayaran bank = new TransferBank("Bank Mandiri", nomorVABank);
        Checkout checkout1 = new Checkout(bank, totalBelanja);
        checkout1.konfirmasiPembayaran();

        System.out.println("\n----------------------------------------------");

        // Contoh 2: Checkout menggunakan E-Wallet
        System.out.println("\n[METODE: E-WALLET]");
        Pembayaran dana = new EWallet("DANA", "081255443322");
        Checkout checkout2 = new Checkout(dana, totalBelanja);
        checkout2.konfirmasiPembayaran();
        
        System.out.println("\n==============================================");
        System.out.println("Selesai memproses transaksi untuk: " + userID);
    }
}