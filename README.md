# Sistem Manajemen Pegawai Toko

Aplikasi console berbasis Java untuk mengelola data pegawai tetap dan pegawai harian. Project ini dibuat sebagai studi kasus mata kuliah Pemrograman Berorientasi Objek.

## Fitur

- Menambahkan pegawai tetap dan pegawai harian.
- Menampilkan seluruh data pegawai.
- Mencari pegawai berdasarkan ID.
- Menampilkan laporan penggajian.
- Validasi input dan ID pegawai unik.
- Dashboard console dengan warna ANSI.

## Konsep OOP

- **Abstract class:** `Pegawai` menjadi superclass abstrak.
- **Inheritance:** `PegawaiTetap` dan `PegawaiHarian` mewarisi `Pegawai`.
- **Encapsulation:** atribut dibuat private dan diakses melalui getter/setter.
- **Abstraction:** setiap subclass mengimplementasikan `hitungGaji()`.
- **Polymorphism:** objek subclass disimpan dalam `ArrayList<Pegawai>` dan diproses melalui referensi superclass.

## Struktur Project

```
src/
└── tokotoko/
    ├── Pegawai.java
    ├── PegawaiTetap.java
    ├── PegawaiHarian.java
    └── Main.java
```

## Menjalankan Program

Pastikan Java JDK sudah terpasang. Dari folder utama project, jalankan:

```bash
javac -d out src/tokotoko/*.java
java -cp out tokotoko.Main
```

Data contoh sudah disediakan agar menu dashboard dan laporan dapat langsung dicoba. Data yang ditambahkan pengguna tersimpan selama aplikasi berjalan dan akan hilang ketika program ditutup.
