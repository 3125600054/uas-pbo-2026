// Layanan VPS dengan jumlah CPU dan RAM yang bisa di-upgrade
public class VPS extends Layanan implements Upgradeable {
    private static final double HARGA_PER_CPU = 30000;
    private static final double HARGA_PER_GB_RAM = 20000;

    private int cpu;
    private int ramGB;

    // Paket standar: 1 CPU dan 1 GB RAM
    public VPS(String id, Pelanggan pemilik) {
        this(id, pemilik, 1, 1);
    }

    public VPS(String id, Pelanggan pemilik, int cpu, int ramGB) {
        super(id, pemilik);
        if (cpu <= 0 || ramGB <= 0) {
            throw new IllegalArgumentException("CPU dan RAM harus lebih dari 0");
        }
        this.cpu = cpu;
        this.ramGB = ramGB;
    }

    @Override
    public double hitungBiaya() {
        return cpu * HARGA_PER_CPU + ramGB * HARGA_PER_GB_RAM;
    }

    @Override
    public String getSpesifikasi() {
        return "VPS " + cpu + " CPU, " + ramGB + " GB RAM";
    }

    @Override
    public void upgrade(int tambahanRam) {
        if (tambahanRam <= 0) {
            throw new IllegalArgumentException("Tambahan RAM harus lebih dari 0");
        }
        ramGB += tambahanRam;
    }
}
