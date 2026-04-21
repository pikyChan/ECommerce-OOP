public class EWallet implements Pembayaran {
    private String vendor;
    private String nomorHP;

    public EWallet(String vendor, String nomorHP) {
        this.vendor = vendor;
        this.nomorHP = nomorHP;
    }

    @Override
    public void otorisasi(double jumlah) {
        System.out.println("[" + vendor + "] Memverifikasi saldo untuk akun: " + nomorHP);
    }

    @Override
    public void prosesTransaksi() {
        System.out.println("[" + vendor + "] Transaksi berhasil! Saldo telah dipotong otomatis.");
    }

    @Override
    public String getStatus() {
        return "PEMBAYARAN_SUKSES";
    }
}