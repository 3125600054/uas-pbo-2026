import java.util.ArrayList;

// Menyimpan data pelanggan beserta daftar layanan yang dimilikinya
public class Pelanggan {
    private String nama;
    private ArrayList<Layanan> daftarLayanan;

    public Pelanggan(String nama) {
        if (nama == null || nama.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama pelanggan tidak boleh kosong");
        }
        this.nama = nama.trim();
        this.daftarLayanan = new ArrayList<Layanan>();
    }

    public void tambahLayanan(Layanan layanan) {
        daftarLayanan.add(layanan);
    }

    public String getNama() {
        return nama;
    }

    public ArrayList<Layanan> getDaftarLayanan() {
        return new ArrayList<Layanan>(daftarLayanan);
    }
}
