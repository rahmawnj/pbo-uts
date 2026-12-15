package tokotoko;

/**
 * Pegawai tetap menerima gaji bulanan dengan nominal tetap.
 */
public class PegawaiTetap extends Pegawai {
    private double gajiBulanan;

    public PegawaiTetap(String nama, String idPegawai, String posisi, double gajiBulanan) {
        super(nama, idPegawai, posisi);
        setGajiBulanan(gajiBulanan);
    }

    public double getGajiBulanan() {
        return gajiBulanan;
    }

    public void setGajiBulanan(double gajiBulanan) {
        if (gajiBulanan < 0) {
            throw new IllegalArgumentException("Gaji bulanan tidak boleh negatif.");
        }
        this.gajiBulanan = gajiBulanan;
    }

    @Override
    public double hitungGaji() {
        return gajiBulanan;
    }

    @Override
    public String getJenisPegawai() {
        return "Pegawai Tetap";
    }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Gaji Bulanan : " + Main.formatRupiah(gajiBulanan));
    }
}
