package lostfoundkampus.model;

import java.time.LocalDate;

// ABSTRACTION
// Barang adalah induk dari semua laporan. Class ini dibuat abstract karena
// tidak ada laporan yang "cuma barang": setiap laporan pasti barang hilang
// atau barang temuan. Jadi kita tidak bisa menulis new Barang(...).
public abstract class Barang {

    // Tahap (status) sebuah laporan, disimpan sebagai angka
    public static final int TAHAP_AKTIF = 0;    // baru dilaporkan, belum ada pasangan
    public static final int TAHAP_COCOK = 1;    // sudah dicocokkan, menunggu serah terima
    public static final int TAHAP_SELESAI = 2;  // barang sudah dikembalikan ke pemilik
    public static final int TAHAP_DITUTUP = 3;  // laporan hilang ditutup karena ditemukan sendiri

    // Nilai idTerkait kalau laporan belum punya pasangan
    public static final int TANPA_PASANGAN = 0;

    // ENCAPSULATION
    // Semua atribut private. Class lain hanya bisa membaca lewat getter,
    // dan hanya tahap & idTerkait yang boleh diubah (lewat setter di bawah).
    private final int id;
    private final String nama;
    private final String deskripsi;
    private final String lokasi;
    private final LocalDate tanggal;
    private int tahap;
    private int idTerkait;   // ID laporan pasangannya

    public Barang(int id, String nama, String deskripsi, String lokasi) {
        this.id = id;
        this.nama = nama;
        this.deskripsi = deskripsi;
        this.lokasi = lokasi;
        this.tanggal = LocalDate.now();     // tanggal laporan = hari ini
        this.tahap = TAHAP_AKTIF;           // laporan baru selalu aktif
        this.idTerkait = TANPA_PASANGAN;    // dan belum punya pasangan
    }


    // ===== Getter =====

    public int getId() {
        return id;
    }

    public String getNama() {
        return nama;
    }

    public String getDeskripsi() {
        return deskripsi;
    }

    public String getLokasi() {
        return lokasi;
    }

    public LocalDate getTanggal() {
        return tanggal;
    }

    public int getTahap() {
        return tahap;
    }

    public int getIdTerkait() {
        return idTerkait;
    }

    public boolean isAktif() {
        return tahap == TAHAP_AKTIF;
    }

    public boolean isCocok() {
        return tahap == TAHAP_COCOK;
    }

    public boolean punyaPasangan() {
        return idTerkait != TANPA_PASANGAN;
    }


    // ===== Setter =====
    // ENCAPSULATION: setter memeriksa nilainya dulu.
    // Nilai yang tidak masuk akal diabaikan, jadi data laporan tidak bisa rusak.

    public void setTahap(int tahapBaru) {
        if (tahapBaru >= TAHAP_AKTIF && tahapBaru <= TAHAP_DITUTUP) {
            this.tahap = tahapBaru;
        }
    }

    public void setIdTerkait(int idBaru) {
        if (idBaru >= 0) {
            this.idTerkait = idBaru;
        }
    }


    // ===== Jenis laporan =====

    // ABSTRACTION: method abstract tidak punya isi di sini.
    // Setiap class anak WAJIB mengisinya, kalau tidak program tidak bisa di-compile.
    public abstract String getJenis();


    // ===== Status =====

    // POLYMORPHISM
    // getStatus() mengubah angka tahap menjadi tulisan.
    // Tulisannya diambil dari method getLabel...() di bawah, yang boleh
    // di-override class anak. Jadi laporan hilang dan temuan bisa punya
    // tulisan status yang berbeda walaupun method yang dipanggil sama.
    public String getStatus() {
        if (tahap == TAHAP_COCOK) {
            return getLabelCocok();
        }
        if (tahap == TAHAP_SELESAI) {
            return getLabelSelesai();
        }
        if (tahap == TAHAP_DITUTUP) {
            return getLabelDitutup();
        }
        return getLabelAktif();
    }

    // Tulisan bawaan. Class anak boleh menggantinya (override).
    protected String getLabelAktif() {
        return "Aktif";
    }

    protected String getLabelCocok() {
        return "Ada Kecocokan";
    }

    protected String getLabelSelesai() {
        return "Selesai";
    }

    protected String getLabelDitutup() {
        return "Ditutup";
    }


    // ===== Detail =====

    // Teks lengkap laporan untuk kotak detail di halaman Daftar Laporan.
    // Class anak menambahkan datanya sendiri di bawah teks ini.
    public String getDetail() {
        String detail = "ID         : " + id + "\n"
                      + "Jenis      : " + getJenis() + "\n"
                      + "Nama       : " + nama + "\n"
                      + "Deskripsi  : " + deskripsi + "\n"
                      + "Lokasi     : " + lokasi + "\n"
                      + "Tanggal    : " + tanggal + "\n"
                      + "Status     : " + getStatus() + "\n";

        if (punyaPasangan()) {
            detail = detail + "Pasangan   : ID " + idTerkait + "\n";
        }
        return detail;
    }
}
