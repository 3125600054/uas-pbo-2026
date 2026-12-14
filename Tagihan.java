// Tagihan bulanan untuk satu layanan
public class Tagihan {
    private Layanan layanan;
    private double jumlah;
    private boolean lunas;

    public Tagihan(Layanan layanan) {
        this.layanan = layanan;
        // hitungBiaya() di sini adalah dynamic dispatch, versi SharedHosting atau VPS ditentukan saat runtime
        this.jumlah = layanan.hitungBiaya();
        this.lunas = false;
    }

    public void tandaiLunas() {
        if (lunas) {
            throw new IllegalStateException("Tagihan ini sudah lunas");
        }
        lunas = true;
    }

    public boolean isLunas() {
        return lunas;
    }

    public double getJumlah() {
        return jumlah;
    }

    public Layanan getLayanan() {
        return layanan;
    }
}
