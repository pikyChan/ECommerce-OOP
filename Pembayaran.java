public interface Pembayaran {
    void otorisasi(double jumlah);
    void prosesTransaksi();
    String getStatus();
}