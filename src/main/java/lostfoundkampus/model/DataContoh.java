package lostfoundkampus.model;

// Mengisi 7 laporan contoh saat aplikasi dibuka, supaya setiap halaman
// sudah ada isinya waktu demo presentasi.
//
// Keadaan akhirnya:
//   ID 1 & 2  -> sudah selesai serah terima (muncul di Riwayat)
//   ID 5 & 6  -> sudah dicocokkan (siap diserahkan)
//   ID 3, 4, 7 -> masih aktif, bisa dicoba dicocokkan
public class DataContoh {

    public static void isi(DaftarBarang daftar) {
        BarangHilang dompetHilang = new BarangHilang(daftar.buatId(), "Dompet hitam",
                "Kulit, ada KTM atas nama Rina", "Perpustakaan lantai 2", "Rina", "081234567890");

        BarangTemuan dompetTemuan = new BarangTemuan(daftar.buatId(), "Dompet kulit hitam",
                "Berisi KTM dan uang", "Ruang baca perpustakaan", "Andi", "Pos satpam Gedung A");

        BarangHilang kunciMotor = new BarangHilang(daftar.buatId(), "Kunci motor",
                "Gantungan boneka beruang", "Parkiran FMIPA", "Dimas", "085712345678");

        BarangTemuan tumbler = new BarangTemuan(daftar.buatId(), "Tumbler biru",
                "Stiker logo himpunan", "Kantin pusat", "Sari", "Sekretariat BEM");

        BarangHilang kalkulatorHilang = new BarangHilang(daftar.buatId(), "Kalkulator Casio fx-991",
                "Ada nama Putri di belakang", "Gedung H ruang 3", "Putri", "081398765432");

        BarangTemuan kalkulatorTemuan = new BarangTemuan(daftar.buatId(), "Kalkulator Casio",
                "Warna abu-abu", "Gedung H ruang 3", "Bayu", "Pos satpam Gedung H");

        BarangHilang flashdisk = new BarangHilang(daftar.buatId(), "Flashdisk 32GB",
                "Merah, ada file skripsi", "Lab komputer", "Fajar", "089611112222");

        daftar.tambah(dompetHilang);
        daftar.tambah(dompetTemuan);
        daftar.tambah(kunciMotor);
        daftar.tambah(tumbler);
        daftar.tambah(kalkulatorHilang);
        daftar.tambah(kalkulatorTemuan);
        daftar.tambah(flashdisk);

        // Pencocokan dan serah terima contoh dilakukan lewat ProsesLaporan,
        // jadi data contoh juga mengikuti aturan yang sama dengan aplikasi.
        ProsesLaporan proses = new ProsesLaporan(daftar);
        try {
            proses.cocokkan(dompetTemuan.getId(), dompetHilang.getId());
            proses.serahTerima(dompetHilang.getId());
            proses.cocokkan(kalkulatorTemuan.getId(), kalkulatorHilang.getId());
        } catch (LaporanException e) {
            // Tidak akan terjadi karena data di atas sudah pasti benar
            System.out.println("Data contoh gagal diproses: " + e.getMessage());
        }
    }
}
