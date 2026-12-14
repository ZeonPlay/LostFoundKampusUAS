package lostfoundkampus.halaman;

import lostfoundkampus.model.Barang;
import lostfoundkampus.model.BarangTemuan;
import lostfoundkampus.model.DaftarBarang;

// HALAMAN 4 - LAPOR BARANG TEMUAN (Anggota 2)
//
// INHERITANCE: Halaman -> HalamanFormLaporan -> HalamanLaporTemuan
// Sama seperti HalamanLaporHilang, tampilan dan cara simpannya diwarisi.
public class HalamanLaporTemuan extends HalamanFormLaporan {

    public HalamanLaporTemuan(DaftarBarang daftar) {
        super("Lapor Barang Temuan",
              "Catat barang yang ditemukan dan di mana barang itu dititipkan.",
              daftar);
    }

    @Override
    protected String getLabelLokasi() {
        return "Lokasi ditemukan";
    }

    @Override
    protected String getLabelOrang() {
        return "Nama penemu";
    }

    @Override
    protected String getLabelKeterangan() {
        return "Barang dititipkan di";
    }

    // Form ini membuat objek BarangTemuan
    @Override
    protected Barang buatLaporan(int id, String nama, String deskripsi,
                                 String lokasi, String orang, String keterangan) {
        return new BarangTemuan(id, nama, deskripsi, lokasi, orang, keterangan);
    }

    // periksaKeterangan() sengaja TIDAK di-override:
    // tempat penitipan cukup tidak kosong, jadi pemeriksaan bawaan sudah cukup.
}
