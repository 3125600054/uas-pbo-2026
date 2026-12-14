import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

// Menu konsol untuk menjalankan simulasi CloudKu
public class Main {
    private CloudKu cloudKu;
    private Scanner input;

    public Main() {
        cloudKu = new CloudKu();
        input = new Scanner(System.in);
    }

    public static void main(String[] args) {
        new Main().jalankan();
    }

    private void jalankan() {
        boolean selesai = false;
        while (!selesai) {
            System.out.println();
            System.out.println("=== CloudKu ===");
            System.out.println("1. Daftar pelanggan");
            System.out.println("2. Pesan layanan");
            System.out.println("3. Lihat semua layanan");
            System.out.println("4. Buat tagihan bulan ini");
            System.out.println("5. Bayar tagihan");
            System.out.println("6. Upgrade layanan");
            System.out.println("0. Keluar");
            int pilihan = bacaAngka("Pilih menu: ");
            try {
                switch (pilihan) {
                    case 1:
                        menuDaftarPelanggan();
                        break;
                    case 2:
                        menuPesanLayanan();
                        break;
                    case 3:
                        menuLihatLayanan();
                        break;
                    case 4:
                        menuBuatTagihan();
                        break;
                    case 5:
                        menuBayarTagihan();
                        break;
                    case 6:
                        menuUpgrade();
                        break;
                    case 0:
                        System.out.println("Terima kasih sudah memakai CloudKu. Sampai jumpa!");
                        selesai = true;
                        break;
                    default:
                        System.out.println("Pilihan tidak valid");
                        break;
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Gagal: " + e.getMessage());
            } catch (IllegalStateException e) {
                System.out.println("Gagal: " + e.getMessage());
            }
        }
    }

    private void menuDaftarPelanggan() {
        String nama = bacaTeks("Nama: ");
        Pelanggan pelanggan = cloudKu.registrasiPelanggan(nama);
        System.out.println("Pelanggan terdaftar: " + pelanggan.getNama());
    }

    private void menuPesanLayanan() {
        Pelanggan pelanggan = pilihPelanggan();
        if (pelanggan == null) {
            return;
        }
        System.out.println("1. Shared Hosting");
        System.out.println("2. VPS");
        int jenis = bacaAngka("Pilih jenis layanan: ");
        Layanan layanan;
        if (jenis == 1) {
            String domain = bacaTeks("Domain: ");
            int storage = bacaAngka("Storage (GB): ");
            layanan = cloudKu.pesanSharedHosting(pelanggan, domain, storage);
        } else if (jenis == 2) {
            System.out.println("1. Paket standar (1 CPU, 1 GB RAM)");
            System.out.println("2. Custom");
            int paket = bacaAngka("Pilih paket VPS: ");
            if (paket == 1) {
                layanan = cloudKu.pesanVPS(pelanggan);
            } else if (paket == 2) {
                int cpu = bacaAngka("CPU: ");
                int ram = bacaAngka("RAM (GB): ");
                layanan = cloudKu.pesanVPS(pelanggan, cpu, ram);
            } else {
                System.out.println("Paket VPS tidak valid");
                return;
            }
        } else {
            System.out.println("Jenis layanan tidak valid");
            return;
        }
        System.out.println("Layanan dibuat: " + layanan.getInfo());
        System.out.println("Biaya: " + rupiah(layanan.hitungBiaya()) + "/bulan");
    }

    private void menuLihatLayanan() {
        ArrayList<Pelanggan> daftarPelanggan = cloudKu.getDaftarPelanggan();
        if (daftarPelanggan.isEmpty()) {
            System.out.println("Belum ada pelanggan");
            return;
        }
        for (Pelanggan pelanggan : daftarPelanggan) {
            System.out.println(pelanggan.getNama() + ":");
            ArrayList<Layanan> daftarLayanan = pelanggan.getDaftarLayanan();
            if (daftarLayanan.isEmpty()) {
                System.out.println("  (belum punya layanan)");
                continue;
            }
            double total = 0;
            for (Layanan layanan : daftarLayanan) {
                System.out.println("  " + layanan.getInfo() + " | " + rupiah(layanan.hitungBiaya()) + "/bulan");
                total += layanan.hitungBiaya();
            }
            System.out.println("  Total: " + rupiah(total) + "/bulan");
        }
    }

    private void menuBuatTagihan() {
        int jumlah = cloudKu.buatTagihan();
        if (jumlah == 0) {
            System.out.println("Tidak ada tagihan baru. Belum ada layanan, atau tagihan sebelumnya belum lunas");
        } else {
            System.out.println(jumlah + " tagihan dibuat");
        }
    }

    private void menuBayarTagihan() {
        ArrayList<Tagihan> belumLunas = new ArrayList<Tagihan>();
        for (Tagihan t : cloudKu.getDaftarTagihan()) {
            if (!t.isLunas()) {
                belumLunas.add(t);
            }
        }
        if (belumLunas.isEmpty()) {
            System.out.println("Tidak ada tagihan yang belum lunas");
            return;
        }
        for (int i = 0; i < belumLunas.size(); i++) {
            Tagihan t = belumLunas.get(i);
            System.out.println((i + 1) + ". " + t.getLayanan().getInfo() + " | " + rupiah(t.getJumlah()));
        }
        int nomor = bacaAngka("Pilih tagihan: ");
        if (nomor < 1 || nomor > belumLunas.size()) {
            System.out.println("Nomor tagihan tidak valid");
            return;
        }
        Tagihan tagihan = belumLunas.get(nomor - 1);
        System.out.println("1. Transfer Bank");
        System.out.println("2. E-Wallet");
        int pilihanMetode = bacaAngka("Pilih metode: ");
        MetodePembayaran metode;
        if (pilihanMetode == 1) {
            metode = new TransferBank();
        } else if (pilihanMetode == 2) {
            metode = new EWallet();
        } else {
            System.out.println("Metode pembayaran tidak valid");
            return;
        }
        double total = cloudKu.bayarTagihan(tagihan, metode);
        System.out.println("Metode: " + metode.getNama());
        System.out.println("Total dibayar: " + rupiah(total));
    }

    private void menuUpgrade() {
        Layanan layanan = pilihLayanan();
        if (layanan == null) {
            return;
        }
        int tambahan = bacaAngka("Tambahan RAM (GB): ");
        if (cloudKu.upgradeLayanan(layanan, tambahan)) {
            System.out.println("Upgrade berhasil: " + layanan.getInfo());
            System.out.println("Biaya baru: " + rupiah(layanan.hitungBiaya()) + "/bulan");
        } else {
            System.out.println("Upgrade ditolak: hanya VPS yang bisa di-upgrade");
        }
    }

    private Pelanggan pilihPelanggan() {
        ArrayList<Pelanggan> daftar = cloudKu.getDaftarPelanggan();
        if (daftar.isEmpty()) {
            System.out.println("Belum ada pelanggan");
            return null;
        }
        for (int i = 0; i < daftar.size(); i++) {
            System.out.println((i + 1) + ". " + daftar.get(i).getNama());
        }
        int nomor = bacaAngka("Pilih pelanggan: ");
        if (nomor < 1 || nomor > daftar.size()) {
            System.out.println("Nomor pelanggan tidak valid");
            return null;
        }
        return daftar.get(nomor - 1);
    }

    private Layanan pilihLayanan() {
        ArrayList<Layanan> daftar = cloudKu.getDaftarLayanan();
        if (daftar.isEmpty()) {
            System.out.println("Belum ada layanan");
            return null;
        }
        for (int i = 0; i < daftar.size(); i++) {
            System.out.println((i + 1) + ". " + daftar.get(i).getInfo());
        }
        int nomor = bacaAngka("Pilih layanan: ");
        if (nomor < 1 || nomor > daftar.size()) {
            System.out.println("Nomor layanan tidak valid");
            return null;
        }
        return daftar.get(nomor - 1);
    }

    private int bacaAngka(String pesan) {
        while (true) {
            System.out.print(pesan);
            if (!input.hasNextLine()) {
                return 0;
            }
            String baris = input.nextLine().trim();
            try {
                return Integer.parseInt(baris);
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka");
            }
        }
    }

    private String bacaTeks(String pesan) {
        System.out.print(pesan);
        if (!input.hasNextLine()) {
            return "";
        }
        return input.nextLine().trim();
    }

    private static String rupiah(double nominal) {
        return "Rp" + String.format(Locale.US, "%,.0f", nominal).replace(',', '.');
    }
}
