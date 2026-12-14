package lostfoundkampus.halaman;

import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import lostfoundkampus.model.Barang;
import lostfoundkampus.model.DaftarBarang;
import lostfoundkampus.util.Pesan;

// INDUK HALAMAN 3 & 4 (Anggota 2)
//
// Form Lapor Barang Hilang dan Lapor Barang Temuan hampir sama persis:
// sama-sama punya 5 kolom isian dan cara simpan yang sama.
// Yang berbeda cuma 3 hal:
//   1. tulisan label kolom 3, 4, dan 5
//   2. objek yang dibuat (BarangHilang atau BarangTemuan)
//   3. pemeriksaan tambahan (hanya form hilang yang mengecek No. HP)
//
// Jadi bagian yang sama ditulis SEKALI di sini, dan bagian yang berbeda
// dijadikan method yang diisi oleh class anaknya.
//
// ABSTRACTION: class ini abstract karena tidak ada form "laporan umum".
// INHERITANCE: mewarisi Halaman, lalu diwarisi lagi oleh HalamanLaporHilang
//              dan HalamanLaporTemuan (pewarisan 3 tingkat).
public abstract class HalamanFormLaporan extends Halaman {

    // ENCAPSULATION: kolom isian private, hanya class ini yang mengurusnya
    private final TextField inputNama = new TextField();
    private final TextField inputDeskripsi = new TextField();
    private final TextField inputLokasi = new TextField();
    private final TextField inputOrang = new TextField();
    private final TextField inputKeterangan = new TextField();

    public HalamanFormLaporan(String judul, String keterangan, DaftarBarang daftar) {
        super(judul, keterangan, daftar);
    }


    // ===== Bagian yang BERBEDA, wajib diisi class anak =====

    protected abstract String getLabelLokasi();

    protected abstract String getLabelOrang();

    protected abstract String getLabelKeterangan();

    // Membuat objek laporan: BarangHilang atau BarangTemuan
    protected abstract Barang buatLaporan(int id, String nama, String deskripsi,
                                          String lokasi, String orang, String keterangan);

    // Pemeriksaan tambahan untuk kolom terakhir.
    // Hasilnya pesan kesalahan, atau null kalau isiannya sudah benar.
    // Di sini selalu lolos (null). Class anak boleh meng-override kalau perlu.
    protected String periksaKeterangan(String keterangan) {
        return null;
    }


    // ===== Bagian yang SAMA untuk kedua form =====

    @Override
    protected Node buatIsi() {
        GridPane form = new GridPane();
        form.setHgap(12);
        form.setVgap(12);
        form.getStyleClass().add("kartu");

        tambahBaris(form, 0, "Nama barang", inputNama, "Contoh: Dompet hitam");
        tambahBaris(form, 1, "Deskripsi (ciri-ciri)", inputDeskripsi, "Warna, merek, isi, tanda khusus");
        // POLYMORPHISM: tulisan label diambil dari class anak
        tambahBaris(form, 2, getLabelLokasi(), inputLokasi, "Contoh: Perpustakaan lantai 2");
        tambahBaris(form, 3, getLabelOrang(), inputOrang, "");
        tambahBaris(form, 4, getLabelKeterangan(), inputKeterangan, "");

        Button tombolSimpan = new Button("Simpan Laporan");
        tombolSimpan.getStyleClass().add("tombol-utama");
        tombolSimpan.setDefaultButton(true);   // menekan Enter = menekan Simpan
        tombolSimpan.setOnAction(event -> simpan());

        Button tombolBersihkan = new Button("Bersihkan");
        tombolBersihkan.setOnAction(event -> kosongkanForm());

        form.add(new HBox(8, tombolSimpan, tombolBersihkan), 1, 5);

        // Dibungkus HBox supaya kotak form setinggi isinya, tidak ditarik sampai bawah layar
        HBox wadah = new HBox(form);
        wadah.setFillHeight(false);
        return wadah;
    }

    // Satu baris form = label di kolom kiri, kotak isian di kolom kanan
    private void tambahBaris(GridPane form, int baris, String label, TextField kotakIsian, String contoh) {
        kotakIsian.setPrefWidth(380);
        kotakIsian.setPromptText(contoh);
        form.add(new Label(label), 0, baris);
        form.add(kotakIsian, 1, baris);
    }


    private void simpan() {
        // 1. Ambil isian (trim = buang spasi di awal dan akhir)
        String nama = inputNama.getText().trim();
        String deskripsi = inputDeskripsi.getText().trim();
        String lokasi = inputLokasi.getText().trim();
        String orang = inputOrang.getText().trim();
        String keterangan = inputKeterangan.getText().trim();

        // 2. Semua kolom wajib diisi
        if (nama.isEmpty() || deskripsi.isEmpty() || lokasi.isEmpty()
                || orang.isEmpty() || keterangan.isEmpty()) {
            Pesan.peringatan("Data Belum Lengkap", "Semua kolom wajib diisi sebelum laporan disimpan.");
            return;
        }

        // 3. Pemeriksaan tambahan. POLYMORPHISM: kalau class anak meng-override
        //    periksaKeterangan(), versi class anak itulah yang dijalankan.
        String pesanSalah = periksaKeterangan(keterangan);
        if (pesanSalah != null) {
            Pesan.peringatan("Isian Belum Benar", pesanSalah);
            inputKeterangan.requestFocus();
            return;
        }

        // 4. Buat objek laporan.
        //    POLYMORPHISM: tipe variabelnya Barang, tapi objek aslinya
        //    BarangHilang atau BarangTemuan, tergantung halaman mana yang dipakai.
        Barang laporan = buatLaporan(getDaftar().buatId(), nama, deskripsi, lokasi, orang, keterangan);

        // 5. Simpan, kosongkan form, beri tahu pengguna
        getDaftar().tambah(laporan);
        kosongkanForm();
        Pesan.info("Berhasil", "Laporan dicatat dengan ID " + laporan.getId() + ".");
    }

    private void kosongkanForm() {
        inputNama.clear();
        inputDeskripsi.clear();
        inputLokasi.clear();
        inputOrang.clear();
        inputKeterangan.clear();
        inputNama.requestFocus();   // kursor kembali ke kolom pertama
    }
}
