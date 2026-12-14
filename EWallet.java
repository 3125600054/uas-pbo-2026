// Pembayaran lewat e-wallet dengan biaya admin 1 persen
public class EWallet implements MetodePembayaran {
    private static final double BIAYA_ADMIN = 0.01;

    @Override
    public String getNama() {
        return "E-Wallet";
    }

    @Override
    public double hitungTotal(double jumlah) {
        return jumlah + jumlah * BIAYA_ADMIN;
    }
}
