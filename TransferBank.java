// Pembayaran lewat transfer bank tanpa biaya admin
public class TransferBank implements MetodePembayaran {
    @Override
    public String getNama() {
        return "Transfer Bank";
    }

    @Override
    public double hitungTotal(double jumlah) {
        return jumlah;
    }
}
