public class TransferBank implements Pembayaran {
    private String namaBank;
    private String nomorVA;

    public TransferBank(String namaBank, String nomorVA) {
        this.namaBank = namaBank;
        this.nomorVA = nomorVA;
    }

    @Override
    public void otorisasi(double jumlah) {
        System.out.println("[BANK] Menyiapkan tagihan " + namaBank + " sebesar Rp" + jumlah);
    }

    @Override
    public void prosesTransaksi() {
        System.out.println("[BANK] Silahkan transfer ke Virtual Account: " + nomorVA);
    }

    @Override
    public String getStatus() {
        return "MENUNGGU_TRANSFER";
    }
}