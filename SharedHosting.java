// Layanan hosting bersama dengan kapasitas storage dalam GB
public class SharedHosting extends Layanan {
    private static final double HARGA_PER_GB = 5000;

    private String domain;
    private int storageGB;

    public SharedHosting(String id, Pelanggan pemilik, String domain, int storageGB) {
        super(id, pemilik);
        if (domain == null || domain.trim().isEmpty()) {
            throw new IllegalArgumentException("Domain tidak boleh kosong");
        }
        if (storageGB <= 0) {
            throw new IllegalArgumentException("Storage harus lebih dari 0 GB");
        }
        this.domain = domain;
        this.storageGB = storageGB;
    }

    @Override
    public double hitungBiaya() {
        return storageGB * HARGA_PER_GB;
    }

    @Override
    public String getSpesifikasi() {
        return "Shared Hosting " + domain + ", " + storageGB + " GB";
    }
}
