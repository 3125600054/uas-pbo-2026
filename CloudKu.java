import java.util.ArrayList;

// Sistem pusat CloudKu yang menyimpan semua data dan menjalankan proses bisnis
public class CloudKu {
    private ArrayList<Pelanggan> daftarPelanggan;
    private ArrayList<Layanan> daftarLayanan;
    private ArrayList<Tagihan> daftarTagihan;

    public CloudKu() {
        daftarPelanggan = new ArrayList<Pelanggan>();
        daftarLayanan = new ArrayList<Layanan>();
        daftarTagihan = new ArrayList<Tagihan>();
    }

    public Pelanggan registrasiPelanggan(String nama) {
        Pelanggan pelanggan = new Pelanggan(nama);
        for (Pelanggan p : daftarPelanggan) {
            if (p.getNama().equalsIgnoreCase(pelanggan.getNama())) {
                throw new IllegalArgumentException("Nama pelanggan sudah terdaftar");
            }
        }
        daftarPelanggan.add(pelanggan);
        return pelanggan;
    }

    public Layanan pesanSharedHosting(Pelanggan pelanggan, String domain, int storageGB) {
        Layanan layanan = new SharedHosting(buatId("SH-"), pelanggan, domain, storageGB);
        daftarLayanan.add(layanan);
        pelanggan.tambahLayanan(layanan);
        return layanan;
    }

    // overloading: VPS paket standar (1 CPU, 1 GB RAM)
    public Layanan pesanVPS(Pelanggan pelanggan) {
        Layanan layanan = new VPS(buatId("VPS-"), pelanggan);
        daftarLayanan.add(layanan);
        pelanggan.tambahLayanan(layanan);
        return layanan;
    }

    public Layanan pesanVPS(Pelanggan pelanggan, int cpu, int ramGB) {
        Layanan layanan = new VPS(buatId("VPS-"), pelanggan, cpu, ramGB);
        daftarLayanan.add(layanan);
        pelanggan.tambahLayanan(layanan);
        return layanan;
    }

    private String buatId(String prefix) {
        return prefix + (daftarLayanan.size() + 1);
    }

    public int buatTagihan() {
        int jumlahDibuat = 0;
        for (Layanan layanan : daftarLayanan) {
            // layanan yang tagihan sebelumnya belum lunas tidak ditagih lagi
            if (punyaTagihanBelumLunas(layanan)) {
                continue;
            }
            // new Tagihan(layanan) memicu dynamic dispatch hitungBiaya() sesuai jenis layanan
            daftarTagihan.add(new Tagihan(layanan));
            jumlahDibuat++;
        }
        return jumlahDibuat;
    }

    private boolean punyaTagihanBelumLunas(Layanan layanan) {
        for (Tagihan tagihan : daftarTagihan) {
            if (tagihan.getLayanan() == layanan && !tagihan.isLunas()) {
                return true;
            }
        }
        return false;
    }

    public double bayarTagihan(Tagihan tagihan, MetodePembayaran metode) {
        tagihan.tandaiLunas();
        return metode.hitungTotal(tagihan.getJumlah());
    }

    public boolean upgradeLayanan(Layanan layanan, int tambahanRam) {
        // hanya VPS yang mengimplementasikan Upgradeable
        if (layanan instanceof Upgradeable) {
            Upgradeable u = (Upgradeable) layanan;
            u.upgrade(tambahanRam);
            return true;
        }
        return false;
    }

    public ArrayList<Pelanggan> getDaftarPelanggan() {
        return new ArrayList<Pelanggan>(daftarPelanggan);
    }

    public ArrayList<Layanan> getDaftarLayanan() {
        return new ArrayList<Layanan>(daftarLayanan);
    }

    public ArrayList<Tagihan> getDaftarTagihan() {
        return new ArrayList<Tagihan>(daftarTagihan);
    }
}
