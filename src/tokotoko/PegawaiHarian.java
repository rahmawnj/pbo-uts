package tokotoko;

/**
 * Pegawai harian menerima upah berdasarkan jam kerja.
 */
public class PegawaiHarian extends Pegawai {
    private int jamKerja;
    private double upahPerJam;

    public PegawaiHarian(String nama, String idPegawai, String posisi,
                         int jamKerja, double upahPerJam) {
        super(nama, idPegawai, posisi);
        setJamKerja(jamKerja);
        setUpahPerJam(upahPerJam);
    }

    public int getJamKerja() {
        return jamKerja;
    }

    public void setJamKerja(int jamKerja) {
        if (jamKerja < 0) {
            throw new IllegalArgumentException("Jam kerja tidak boleh negatif.");
        }
        this.jamKerja = jamKerja;
    }

    public double getUpahPerJam() {
        return upahPerJam;
    }

    public void setUpahPerJam(double upahPerJam) {
        if (upahPerJam < 0) {
            throw new IllegalArgumentException("Upah per jam tidak boleh negatif.");
        }
        this.upahPerJam = upahPerJam;
    }

    @Override
    public double hitungGaji() {
        return jamKerja * upahPerJam;
    }

    @Override
    public String getJenisPegawai() {
        return "Pegawai Harian";
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Jam Kerja     : " + jamKerja + " jam");
        System.out.println("Upah per Jam  : " + Main.formatRupiah(upahPerJam));
    }
}
