// Kontrak untuk semua metode pembayaran
public interface MetodePembayaran {
    String getNama();
    double hitungTotal(double jumlah);
}
