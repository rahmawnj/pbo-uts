package tokotoko;

/**
 * Kelas dasar untuk seluruh jenis pegawai toko.
 * Dibuat abstract agar setiap subclass menentukan cara menghitung gajinya.
 */
public abstract class Pegawai {
    private String nama;
    private String idPegawai;
    private String posisi;

    public Pegawai(String nama, String idPegawai, String posisi) {
        setNama(nama);
        setIdPegawai(idPegawai);
        setPosisi(posisi);
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        if (nama == null || nama.trim().isEmpty()) {
            throw new IllegalArgumentException("Nama tidak boleh kosong.");
        }
        this.nama = nama.trim();
    }

    public String getIdPegawai() {
        return idPegawai;
    }

    public void setIdPegawai(String idPegawai) {
        if (idPegawai == null || idPegawai.trim().isEmpty()) {
            throw new IllegalArgumentException("ID pegawai tidak boleh kosong.");
        }
        this.idPegawai = idPegawai.trim().toUpperCase();
    }

    public String getPosisi() {
        return posisi;
    }

    public void setPosisi(String posisi) {
        if (posisi == null || posisi.trim().isEmpty()) {
            throw new IllegalArgumentException("Posisi tidak boleh kosong.");
        }
        this.posisi = posisi.trim();
    }

    public abstract double hitungGaji();

    public abstract String getJenisPegawai();

    public void tampilkanInfo() {
        System.out.println("ID Pegawai    : " + idPegawai);
        System.out.println("Nama          : " + nama);
        System.out.println("Posisi        : " + posisi);
        System.out.println("Jenis Pegawai : " + getJenisPegawai());
        System.out.println("Total Gaji    : " + Main.formatRupiah(hitungGaji()));
    }
}
