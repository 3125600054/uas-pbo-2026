// Kelas dasar untuk semua jenis layanan hosting
public abstract class Layanan {
    private String id;
    private Pelanggan pemilik;

    public Layanan(String id, Pelanggan pemilik) {
        this.id = id;
        this.pemilik = pemilik;
    }

    public abstract double hitungBiaya();

    public abstract String getSpesifikasi();

    public String getInfo() {
        return "[" + id + "] " + getSpesifikasi() + " (pemilik: " + pemilik.getNama() + ")";
    }
}
