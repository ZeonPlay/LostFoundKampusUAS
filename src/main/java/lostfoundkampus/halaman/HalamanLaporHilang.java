package lostfoundkampus.halaman;

import lostfoundkampus.model.Barang;
import lostfoundkampus.model.BarangHilang;
import lostfoundkampus.model.DaftarBarang;

// HALAMAN 3 - LAPOR BARANG HILANG (Anggota 2)
//
// INHERITANCE: Halaman -> HalamanFormLaporan -> HalamanLaporHilang
// Tampilan form dan cara simpannya sudah diwarisi dari HalamanFormLaporan.
// Class ini cukup mengisi bagian yang khusus untuk laporan hilang.
public class HalamanLaporHilang extends HalamanFormLaporan {

    public HalamanLaporHilang(DaftarBarang daftar) {
        super("Lapor Barang Hilang",
              "Isi data barang yang hilang agar bisa dicocokkan dengan barang temuan.",
              daftar);
    }

    @Override
    protected String getLabelLokasi() {
        return "Perkiraan lokasi hilang";
    }

    @Override
    protected String getLabelOrang() {
        return "Nama pelapor";
    }

    @Override
    protected String getLabelKeterangan() {
        return "No. HP pelapor";
    }

    // Form ini membuat objek BarangHilang
    @Override
    protected Barang buatLaporan(int id, String nama, String deskripsi,
                                 String lokasi, String orang, String keterangan) {
        return new BarangHilang(id, nama, deskripsi, lokasi, orang, keterangan);
    }

    // POLYMORPHISM: menimpa pemeriksaan bawaan (yang selalu lolos).
    // Laporan hilang wajib punya No. HP yang benar supaya pemilik bisa dihubungi.
    @Override
    protected String periksaKeterangan(String noHp) {
        // Spasi dan tanda strip boleh dipakai, contoh "0812-3456-7890"
        String angka = noHp.replace(" ", "").replace("-", "");

        if (!angka.startsWith("0")) {
            return "No. HP harus diawali angka 0.";
        }
        if (angka.length() < 10 || angka.length() > 13) {
            return "No. HP harus 10 sampai 13 digit.";
        }
        for (int i = 0; i < angka.length(); i++) {
            if (!Character.isDigit(angka.charAt(i))) {
                return "No. HP hanya boleh berisi angka.";
            }
        }
        return null;   // lolos
    }
}
