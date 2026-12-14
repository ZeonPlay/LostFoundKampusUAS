package lostfoundkampus.halaman;

import java.util.List;

import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import lostfoundkampus.model.Barang;
import lostfoundkampus.model.BarangHilang;
import lostfoundkampus.model.BarangTemuan;
import lostfoundkampus.model.DaftarBarang;
import lostfoundkampus.model.LaporanException;
import lostfoundkampus.model.ProsesLaporan;
import lostfoundkampus.util.Pesan;

// HALAMAN 2 - DAFTAR LAPORAN (Anggota 1)
// Mencari laporan, melihat detailnya, dan menutup laporan hilang
// kalau pemiliknya sudah menemukan barangnya sendiri.
public class HalamanDaftarLaporan extends Halaman {

    private static final String SEMUA_JENIS = "Semua jenis";

    private final ProsesLaporan proses;

    private final TextField inputCari = new TextField();
    private final ComboBox<String> pilihanJenis = new ComboBox<>();
    private final TableView<Barang> tabel = buatTabel("Tidak ada laporan yang cocok.");
    private final Label labelJumlah = new Label();
    private final TextArea kotakDetail = new TextArea();
    private final Button tombolTutup = new Button("Tutup Laporan (Ditemukan Sendiri)");

    public HalamanDaftarLaporan(DaftarBarang daftar, ProsesLaporan proses) {
        super("Daftar Laporan", "Cari laporan berdasarkan nama, deskripsi, atau lokasi.", daftar);
        this.proses = proses;
    }


    @Override
    protected Node buatIsi() {
        // --- Baris pencarian ---
        inputCari.setPromptText("Ketik kata kunci lalu tekan Enter");
        HBox.setHgrow(inputCari, Priority.ALWAYS);

        pilihanJenis.getItems().addAll(SEMUA_JENIS, BarangHilang.JENIS, BarangTemuan.JENIS);
        pilihanJenis.setValue(SEMUA_JENIS);

        Button tombolCari = new Button("Cari");
        Button tombolSemua = new Button("Tampilkan Semua");

        HBox barisCari = new HBox(8, inputCari, pilihanJenis, tombolCari, tombolSemua);
        barisCari.setAlignment(Pos.CENTER_LEFT);

        // --- Tabel ---
        tambahKolom(tabel, "ID", "id", 50);
        tambahKolom(tabel, "Jenis", "jenis", 80);
        tambahKolom(tabel, "Nama Barang", "nama", 160);
        tambahKolom(tabel, "Lokasi", "lokasi", 160);
        tambahKolom(tabel, "Tanggal", "tanggal", 90);
        tambahKolom(tabel, "Status", "status", 130);
        VBox.setVgrow(tabel, Priority.ALWAYS);

        // --- Kotak detail ---
        kotakDetail.setEditable(false);
        kotakDetail.setPrefRowCount(8);
        kotakDetail.getStyleClass().add("detail");
        kotakDetail.setPromptText("Pilih satu baris untuk melihat detail laporan.");

        tombolTutup.setDisable(true);   // baru aktif setelah memilih laporan hilang

        // --- Aksi ---
        // Tombol Cari, Enter di kotak cari, dan ganti pilihan jenis: semuanya memuat ulang tabel
        tombolCari.setOnAction(event -> segarkan());
        inputCari.setOnAction(event -> segarkan());
        pilihanJenis.setOnAction(event -> segarkan());

        tombolSemua.setOnAction(event -> {
            inputCari.clear();
            pilihanJenis.setValue(SEMUA_JENIS);   // ini otomatis memanggil segarkan()
        });

        // Listener: dijalankan setiap kali baris yang dipilih di tabel berubah
        tabel.getSelectionModel().selectedItemProperty().addListener(
                (observable, pilihanLama, pilihanBaru) -> tampilkanDetail(pilihanBaru));

        tombolTutup.setOnAction(event -> tutupLaporan());

        return new VBox(10, barisCari, tabel, labelJumlah, kotakDetail, tombolTutup);
    }


    // POLYMORPHISM: menimpa segarkan() milik Halaman
    @Override
    public void segarkan() {
        String jenis = pilihanJenis.getValue();
        if (jenis.equals(SEMUA_JENIS)) {
            jenis = null;   // null = jangan disaring berdasarkan jenis
        }

        List<Barang> hasil = getDaftar().cari(inputCari.getText(), jenis);
        isiTabel(tabel, hasil);

        labelJumlah.setText("Menampilkan " + hasil.size() + " dari " + getDaftar().jumlah() + " laporan");
        tampilkanDetail(null);
    }


    private void tampilkanDetail(Barang laporan) {
        if (laporan == null) {
            kotakDetail.clear();
            tombolTutup.setDisable(true);
            return;
        }

        // POLYMORPHISM: getDetail() versi BarangHilang atau BarangTemuan,
        // tergantung objek aslinya
        kotakDetail.setText(laporan.getDetail());

        // Tombol Tutup hanya boleh dipakai untuk laporan HILANG yang masih AKTIF
        boolean bisaDitutup = (laporan instanceof BarangHilang) && laporan.isAktif();
        tombolTutup.setDisable(!bisaDitutup);
    }


    private void tutupLaporan() {
        Barang laporan = tabel.getSelectionModel().getSelectedItem();
        if (laporan == null) {
            return;
        }

        boolean setuju = Pesan.konfirmasi("Tutup Laporan",
                "Tandai \"" + laporan.getNama() + "\" sudah ditemukan sendiri oleh pemiliknya?");
        if (!setuju) {
            return;
        }

        try {
            proses.tutupLaporanHilang(laporan.getId());
            segarkan();
            Pesan.info("Berhasil", "Laporan ID " + laporan.getId() + " sekarang berstatus: " + laporan.getStatus());
        } catch (LaporanException e) {
            Pesan.peringatan("Tidak Dapat Ditutup", e.getMessage());
        }
    }
}
