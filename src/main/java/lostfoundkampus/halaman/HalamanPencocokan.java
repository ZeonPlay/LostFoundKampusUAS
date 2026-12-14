package lostfoundkampus.halaman;

import javafx.beans.property.SimpleStringProperty;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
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

// HALAMAN 5 - PENCOCOKAN (Anggota 3)
// Memasangkan satu barang temuan dengan satu laporan barang hilang,
// dan membatalkan pasangan yang ternyata keliru.
public class HalamanPencocokan extends Halaman {

    private final ProsesLaporan proses;

    private final TableView<Barang> tabelTemuan = buatTabel("Tidak ada temuan yang menunggu pemilik.");
    private final TableView<Barang> tabelHilang = buatTabel("Tidak ada laporan hilang yang aktif.");
    private final TableView<Barang> tabelPasangan = buatTabel("Belum ada pasangan.");

    // Tulisan "Temuan: ... Hilang: ..." di samping tombol Cocokkan
    private final Label labelTemuanDipilih = new Label();
    private final Label labelHilangDipilih = new Label();
    private final Button tombolCocokkan = new Button("Cocokkan yang Dipilih");

    public HalamanPencocokan(DaftarBarang daftar, ProsesLaporan proses) {
        super("Pencocokan",
              "Pilih satu barang temuan dan satu laporan hilang yang menurut Anda barangnya sama.",
              daftar);
        this.proses = proses;
    }


    @Override
    protected Node buatIsi() {
        // --- Dua tabel berdampingan: temuan di kiri, hilang di kanan ---
        tambahKolom(tabelTemuan, "ID", "id", 45);
        tambahKolom(tabelTemuan, "Nama Barang", "nama", 140);
        tambahKolom(tabelTemuan, "Deskripsi", "deskripsi", 160);
        tambahKolom(tabelTemuan, "Lokasi", "lokasi", 130);
        tambahKolom(tabelTemuan, "Penemu", "namaPenemu", 90);

        tambahKolom(tabelHilang, "ID", "id", 45);
        tambahKolom(tabelHilang, "Nama Barang", "nama", 140);
        tambahKolom(tabelHilang, "Deskripsi", "deskripsi", 160);
        tambahKolom(tabelHilang, "Lokasi", "lokasi", 130);
        tambahKolom(tabelHilang, "Pelapor", "namaPelapor", 90);

        HBox duaTabel = new HBox(12,
                buatBagian("Barang temuan (menunggu pemilik)", tabelTemuan),
                buatBagian("Barang hilang (belum ditemukan)", tabelHilang));
        VBox.setVgrow(duaTabel, Priority.ALWAYS);

        // --- Tombol Cocokkan dan ringkasan pilihan ---
        tombolCocokkan.getStyleClass().add("tombol-utama");
        tombolCocokkan.setOnAction(event -> cocokkan());

        // Listener: setiap kali pilihan di salah satu tabel berubah, ringkasan ikut diperbarui
        tabelTemuan.getSelectionModel().selectedItemProperty().addListener(
                (observable, pilihanLama, pilihanBaru) -> perbaruiPilihan());
        tabelHilang.getSelectionModel().selectedItemProperty().addListener(
                (observable, pilihanLama, pilihanBaru) -> perbaruiPilihan());
        perbaruiPilihan();

        HBox barisPilihan = new HBox(12, tombolCocokkan,
                new Label("Temuan:"), labelTemuanDipilih,
                new Label("Hilang:"), labelHilangDipilih);
        barisPilihan.setAlignment(Pos.CENTER_LEFT);
        barisPilihan.getStyleClass().add("pilihan");

        // --- Tabel pasangan ---
        // Satu baris = satu laporan TEMUAN yang sudah dicocokkan.
        // Cukup sisi temuannya saja, supaya satu pasangan tampil satu baris.
        tambahKolom(tabelPasangan, "ID Temuan", "id", 70);
        tambahKolom(tabelPasangan, "Barang Temuan", "nama", 170);
        tambahKolom(tabelPasangan, "ID Hilang", "idTerkait", 70);

        // Kolom ini isinya diambil dari laporan HILANG pasangannya, bukan dari baris itu
        // sendiri, jadi tidak bisa memakai tambahKolom() dan ditulis manual di sini.
        TableColumn<Barang, String> kolomBarangHilang = new TableColumn<>("Barang Hilang");
        kolomBarangHilang.setCellValueFactory(baris -> {
            Barang temuan = baris.getValue();
            Barang hilang = getDaftar().cariById(temuan.getIdTerkait());
            return new SimpleStringProperty(hilang.getNama());
        });
        tabelPasangan.getColumns().add(kolomBarangHilang);
        tabelPasangan.setPrefHeight(150);

        Button tombolBatalkan = new Button("Batalkan Pasangan");
        tombolBatalkan.setOnAction(event -> batalkan());

        return new VBox(10, duaTabel, barisPilihan,
                buatBagian("Pasangan yang sudah dicocokkan", tabelPasangan), tombolBatalkan);
    }

    // Judul kecil di atas tabel
    private VBox buatBagian(String judul, TableView<Barang> tabel) {
        Label labelJudul = new Label(judul);
        labelJudul.getStyleClass().add("subjudul");
        VBox.setVgrow(tabel, Priority.ALWAYS);

        VBox bagian = new VBox(6, labelJudul, tabel);
        HBox.setHgrow(bagian, Priority.ALWAYS);
        return bagian;
    }


    // POLYMORPHISM: menimpa segarkan() milik Halaman
    @Override
    public void segarkan() {
        isiTabel(tabelTemuan, getDaftar().cariTahap(BarangTemuan.JENIS, Barang.TAHAP_AKTIF));
        isiTabel(tabelHilang, getDaftar().cariTahap(BarangHilang.JENIS, Barang.TAHAP_AKTIF));
        isiTabel(tabelPasangan, getDaftar().cariTahap(BarangTemuan.JENIS, Barang.TAHAP_COCOK));
    }


    // Menulis barang yang sedang dipilih, dan mengaktifkan tombol Cocokkan
    // hanya kalau kedua tabel sudah ada pilihannya.
    private void perbaruiPilihan() {
        Barang temuan = tabelTemuan.getSelectionModel().getSelectedItem();
        Barang hilang = tabelHilang.getSelectionModel().getSelectedItem();

        tulisPilihan(labelTemuanDipilih, temuan);
        tulisPilihan(labelHilangDipilih, hilang);

        tombolCocokkan.setDisable(temuan == null || hilang == null);
    }

    private void tulisPilihan(Label label, Barang barang) {
        label.getStyleClass().removeAll("pilihan-kosong", "pilihan-terisi");

        if (barang == null) {
            label.setText("belum dipilih");
            label.getStyleClass().add("pilihan-kosong");
        } else {
            label.setText(barang.getNama() + " (ID " + barang.getId() + ")");
            label.getStyleClass().add("pilihan-terisi");
        }
    }


    private void cocokkan() {
        Barang temuan = tabelTemuan.getSelectionModel().getSelectedItem();
        Barang hilang = tabelHilang.getSelectionModel().getSelectedItem();

        try {
            proses.cocokkan(temuan.getId(), hilang.getId());
            segarkan();
            Pesan.info("Berhasil",
                    "\"" + temuan.getNama() + "\" dicocokkan dengan laporan hilang \"" + hilang.getNama() + "\".\n"
                    + "Lanjutkan di halaman Serah Terima.");
        } catch (LaporanException e) {
            Pesan.peringatan("Tidak Dapat Dicocokkan", e.getMessage());
        }
    }

    private void batalkan() {
        Barang pasangan = tabelPasangan.getSelectionModel().getSelectedItem();
        if (pasangan == null) {
            Pesan.peringatan("Belum Dipilih", "Pilih pasangan yang ingin dibatalkan.");
            return;
        }

        try {
            proses.batalkanKecocokan(pasangan.getId());
            segarkan();
            Pesan.info("Berhasil", "Pasangan dibatalkan, kedua laporan kembali aktif.");
        } catch (LaporanException e) {
            Pesan.peringatan("Tidak Dapat Dibatalkan", e.getMessage());
        }
    }
}
