package tokotoko;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;

/**
 * Program utama Sistem Manajemen Pegawai Toko.
 * Seluruh data disimpan sementara di ArrayList selama aplikasi berjalan.
 */
public class Main {
    private static final Scanner INPUT = new Scanner(System.in);
    private static final ArrayList<Pegawai> daftarPegawai = new ArrayList<>();
    private static final String RESET = "\u001B[0m";
    private static final String HIJAU = "\u001B[32;1m";
    private static final String MERAH = "\u001B[31;1m";
    private static final String CYAN = "\u001B[36;1m";
    private static final String KUNING = "\u001B[33;1m";

    public static void main(String[] args) {
        isiDataContoh();

        boolean berjalan = true;
        while (berjalan) {
            tampilkanDashboard();
            int pilihan = bacaInt("Pilih menu [0-4] : ", 0, 4);

            switch (pilihan) {
                case 1 -> menuTambahPegawai();
                case 2 -> tampilkanSemuaPegawai();
                case 3 -> cariPegawai();
                case 4 -> tampilkanLaporan();
                case 0 -> {
                    tampilkanJudul("KELUAR APLIKASI");
                    System.out.println(HIJAU + "Terima kasih telah menggunakan aplikasi." + RESET);
                    berjalan = false;
                }
                default -> pesanError("Pilihan menu tidak tersedia.");
            }

            if (berjalan) {
                jeda();
            }
        }
        INPUT.close();
    }

    private static void isiDataContoh() {
        daftarPegawai.add(new PegawaiTetap("Andi", "PG001", "Kasir", 4500000));
        daftarPegawai.add(new PegawaiTetap("Sinta", "PG002", "Admin", 4800000));
        daftarPegawai.add(new PegawaiHarian("Budi", "PG003", "Pramuniaga", 120, 20000));
        daftarPegawai.add(new PegawaiHarian("Rina", "PG004", "Gudang", 100, 18000));
    }

    private static void tampilkanDashboard() {
        garisAtas();
        System.out.println(CYAN + "              EMPLOYEE MANAGEMENT SYSTEM" + RESET);
        System.out.println("                  STORE ADMINISTRATION");
        garisTengah();
        System.out.println("  DASHBOARD");
        System.out.println("  Total Pegawai       : " + daftarPegawai.size() + " orang");
        System.out.println("  Pegawai Tetap       : " + hitungJenis(true) + " orang");
        System.out.println("  Pegawai Harian      : " + hitungJenis(false) + " orang");
        System.out.println("  Total Pengeluaran   : " + formatRupiah(totalGaji()));
        garisTengah();
        System.out.println(KUNING + "  MENU UTAMA" + RESET);
        System.out.println("  [1] Tambah Pegawai");
        System.out.println("  [2] Daftar Semua Pegawai");
        System.out.println("  [3] Cari Data Pegawai");
        System.out.println("  [4] Laporan Penggajian");
        System.out.println("  [0] Keluar Aplikasi");
        garisBawah();
    }

    private static void menuTambahPegawai() {
        boolean kembali = false;
        while (!kembali) {
            tampilkanJudul("PILIH JENIS PEGAWAI");
            System.out.println("  [1] Pegawai Tetap");
            System.out.println("  [2] Pegawai Harian");
            System.out.println("  [0] Kembali ke Menu Utama");
            garisBawah();

            int pilihan = bacaInt("Pilih jenis pegawai [0-2] : ", 0, 2);
            switch (pilihan) {
                case 1 -> {
                    tambahPegawaiTetap();
                    kembali = true;
                }
                case 2 -> {
                    tambahPegawaiHarian();
                    kembali = true;
                }
                case 0 -> kembali = true;
                default -> pesanError("Pilihan jenis pegawai tidak tersedia.");
            }
        }
    }

    private static void tambahPegawaiTetap() {
        tampilkanJudul("TAMBAH PEGAWAI TETAP");
        String nama = bacaTeks("Nama Pegawai  : ");
        String id = bacaIdUnik();
        String posisi = bacaTeks("Posisi        : ");
        double gaji = bacaDouble("Gaji Bulanan  : Rp ", 0);

        daftarPegawai.add(new PegawaiTetap(nama, id, posisi, gaji));
        pesanSukses("Pegawai tetap berhasil ditambahkan.");
    }

    private static void tambahPegawaiHarian() {
        tampilkanJudul("TAMBAH PEGAWAI HARIAN");
        String nama = bacaTeks("Nama Pegawai  : ");
        String id = bacaIdUnik();
        String posisi = bacaTeks("Posisi        : ");
        int jam = bacaInt("Jam Kerja     : ", 0, Integer.MAX_VALUE);
        double upah = bacaDouble("Upah per Jam  : Rp ", 0);

        daftarPegawai.add(new PegawaiHarian(nama, id, posisi, jam, upah));
        pesanSukses("Pegawai harian berhasil ditambahkan.");
    }

    private static void tampilkanSemuaPegawai() {
        tampilkanJudul("DAFTAR SEMUA PEGAWAI");
        if (daftarPegawai.isEmpty()) {
            System.out.println("Belum ada data pegawai.");
            return;
        }

        System.out.printf("%-9s %-16s %-16s %-18s %15s%n",
                "ID", "NAMA", "POSISI", "JENIS", "TOTAL GAJI");
        System.out.println("-------------------------------------------------------------------------------");
        for (Pegawai pegawai : daftarPegawai) {
            System.out.printf("%-9s %-16s %-16s %-18s %15s%n",
                    potong(pegawai.getIdPegawai(), 8),
                    potong(pegawai.getNama(), 15),
                    potong(pegawai.getPosisi(), 15),
                    potong(pegawai.getJenisPegawai(), 17),
                    formatRupiah(pegawai.hitungGaji()));
        }
        System.out.println("-------------------------------------------------------------------------------");
        System.out.println("Total data: " + daftarPegawai.size() + " pegawai");
    }

    private static void cariPegawai() {
        tampilkanJudul("CARI DATA PEGAWAI");
        String id = bacaTeks("Masukkan ID Pegawai: ").toUpperCase();
        Pegawai pegawai = temukanPegawai(id);

        if (pegawai == null) {
            pesanError("Pegawai dengan ID " + id + " tidak ditemukan.");
            return;
        }

        garisTengah();
        pegawai.tampilkanInfo();
        garisTengah();
    }

    private static void tampilkanLaporan() {
        tampilkanJudul("LAPORAN PENGGAJIAN");
        double gajiTetap = 0;
        double gajiHarian = 0;

        for (Pegawai pegawai : daftarPegawai) {
            if (pegawai instanceof PegawaiTetap) {
                gajiTetap += pegawai.hitungGaji();
            } else if (pegawai instanceof PegawaiHarian) {
                gajiHarian += pegawai.hitungGaji();
            }
        }

        System.out.println("RINGKASAN PEGAWAI");
        System.out.println("  Pegawai Tetap       : " + hitungJenis(true));
        System.out.println("  Pegawai Harian      : " + hitungJenis(false));
        System.out.println("  Total Pegawai       : " + daftarPegawai.size());
        garisTengah();
        System.out.println("RINCIAN PENGELUARAN");
        System.out.println("  Gaji Pegawai Tetap  : " + formatRupiah(gajiTetap));
        System.out.println("  Gaji Pegawai Harian : " + formatRupiah(gajiHarian));
        garisTengah();
        System.out.println(HIJAU + "  TOTAL PENGELUARAN   : " + formatRupiah(gajiTetap + gajiHarian) + RESET);
    }

    private static Pegawai temukanPegawai(String id) {
        for (Pegawai pegawai : daftarPegawai) {
            if (pegawai.getIdPegawai().equalsIgnoreCase(id)) {
                return pegawai;
            }
        }
        return null;
    }

    private static String bacaIdUnik() {
        while (true) {
            String id = bacaTeks("ID Pegawai    : ").toUpperCase();
            if (temukanPegawai(id) != null) {
                pesanError("ID sudah digunakan. Masukkan ID lain.");
            } else {
                return id;
            }
        }
    }

    private static String bacaTeks(String pesan) {
        while (true) {
            System.out.print(pesan);
            String nilai = INPUT.nextLine().trim();
            if (!nilai.isEmpty()) {
                return nilai;
            }
            pesanError("Input tidak boleh kosong.");
        }
    }

    private static int bacaInt(String pesan, int minimum, int maksimum) {
        while (true) {
            System.out.print(pesan);
            try {
                int nilai = Integer.parseInt(INPUT.nextLine().trim());
                if (nilai >= minimum && nilai <= maksimum) {
                    return nilai;
                }
            } catch (NumberFormatException ignored) {
                // Tampilkan pesan validasi di bawah.
            }
            pesanError("Masukkan angka yang valid (minimal " + minimum + ").");
        }
    }

    private static double bacaDouble(String pesan, double minimum) {
        while (true) {
            System.out.print(pesan);
            try {
                String teks = INPUT.nextLine().trim().replace(",", ".");
                double nilai = Double.parseDouble(teks);
                if (Double.isFinite(nilai) && nilai >= minimum) {
                    return nilai;
                }
            } catch (NumberFormatException ignored) {
                // Tampilkan pesan validasi di bawah.
            }
            pesanError("Masukkan nominal angka yang valid dan tidak negatif.");
        }
    }

    private static int hitungJenis(boolean tetap) {
        int jumlah = 0;
        for (Pegawai pegawai : daftarPegawai) {
            if (tetap && pegawai instanceof PegawaiTetap) {
                jumlah++;
            } else if (!tetap && pegawai instanceof PegawaiHarian) {
                jumlah++;
            }
        }
        return jumlah;
    }

    private static double totalGaji() {
        double total = 0;
        for (Pegawai pegawai : daftarPegawai) {
            total += pegawai.hitungGaji();
        }
        return total;
    }

    private static String potong(String teks, int panjang) {
        return teks.length() <= panjang ? teks : teks.substring(0, panjang - 1) + ".";
    }

    public static String formatRupiah(double nilai) {
        NumberFormat format = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
        format.setMaximumFractionDigits(0);
        format.setMinimumFractionDigits(0);
        return format.format(nilai);
    }

    private static void tampilkanJudul(String judul) {
        garisAtas();
        System.out.println(CYAN + "  " + judul + RESET);
        garisBawah();
    }

    private static void pesanSukses(String pesan) {
        System.out.println(HIJAU + "[BERHASIL] " + pesan + RESET);
    }

    private static void pesanError(String pesan) {
        System.out.println(MERAH + "[PERHATIAN] " + pesan + RESET);
    }

    private static void jeda() {
        System.out.println();
        System.out.print("Tekan ENTER untuk melanjutkan...");
        INPUT.nextLine();
    }

    private static void garisAtas() {
        System.out.println("╔══════════════════════════════════════════════════════════════════════╗");
    }

    private static void garisTengah() {
        System.out.println("╠══════════════════════════════════════════════════════════════════════╣");
    }

    private static void garisBawah() {
        System.out.println("╚══════════════════════════════════════════════════════════════════════╝");
    }
}
