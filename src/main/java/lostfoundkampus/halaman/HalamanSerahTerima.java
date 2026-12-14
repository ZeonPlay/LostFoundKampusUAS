package lostfoundkampus.halaman;

import javafx.beans.property.SimpleStringProperty;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import lostfoundkampus.model.Barang;
import lostfoundkampus.model.BarangHilang;
import lostfoundkampus.model.BarangTemuan;
import lostfoundkampus.model.DaftarBarang;
import lostfoundkampus.model.LaporanException;
import lostfoundkampus.model.ProsesLaporan;
import lostfoundkampus.util.Pesan;

// HALAMAN 6 - SERAH TERIMA (Anggota 3)
// Mencatat pengembalian barang ke pemiliknya, dan menampilkan riwayatnya.
//
// Setiap baris tabel adalah laporan TEMUAN.
// Data pemiliknya (nama & No. HP) diambil dari laporan HILANG pasangannya.
public class HalamanSerahTerima extends Halaman {

    private final ProsesLaporan proses;

    private final TableView<Barang> tabelSiap = buatTabel("Belum ada barang yang siap diserahkan.");
    private final TableView<Barang> tabelRiwayat = buatTabel("Belum ada barang yang dikembalikan.");

    public HalamanSerahTerima(DaftarBarang daftar, ProsesLaporan proses) {
        super("Serah Terima", "Serahkan barang yang sudah dicocokkan kepada pemiliknya.", daftar);
        this.proses = proses;
    }


    @Override
    protected Node buatIsi() {
        // --- Tabel barang yang siap diserahkan ---
        tambahKolom(tabelSiap, "ID", "id", 45);
        tambahKolom(tabelSiap, "Nama Barang", "nama", 150);
        tambahKolom(tabelSiap, "Disimpan di", "lokasiPenyimpanan", 150);
        tambahKolomPemilik(tabelSiap, "Pemilik", false);
        tambahKolomPemilik(tabelSiap, "No. HP Pemilik", true);

        // --- Tabel riwayat ---
        tambahKolom(tabelRiwayat, "ID", "id", 45);
        tambahKolom(tabelRiwayat, "Nama Barang", "nama", 150);
        tambahKolom(tabelRiwayat, "Penemu", "namaPenemu", 110);
        tambahKolomPemilik(tabelRiwayat, "Pemilik", false);
        tambahKolom(tabelRiwayat, "Status", "status", 130);

        Button tombolSerahkan = new Button("Konfirmasi Serah Terima");
        tombolSerahkan.getStyleClass().add("tombol-utama");
        tombolSerahkan.setOnAction(event -> serahkan());

        return new VBox(10,
                buatBagian("Siap diserahkan", tabelSiap),
                tombolSerahkan,
                buatBagian("Riwayat barang yang sudah dikembalikan", tabelRiwayat));
    }

    // Kolom berisi data pemilik. Isinya diambil dari laporan hilang pasangannya,
    // bukan dari baris itu sendiri, jadi ditulis manual (tidak memakai tambahKolom).
    // tampilkanNoHp = true  -> kolom berisi No. HP pemilik
    // tampilkanNoHp = false -> kolom berisi nama pemilik
    private void tambahKolomPemilik(TableView<Barang> tabel, String judulKolom, boolean tampilkanNoHp) {
        TableColumn<Barang, String> kolom = new TableColumn<>(judulKolom);

        kolom.setCellValueFactory(baris -> {
            BarangHilang pemilik = cariPemilik(baris.getValue());
            if (tampilkanNoHp) {
                return new SimpleStringProperty(pemilik.getKontakPelapor());
            }
            return new SimpleStringProperty(pemilik.getNamaPelapor());
        });

        tabel.getColumns().add(kolom);
    }

    // Mencari laporan hilang pasangan dari sebuah laporan temuan.
    // Cast (BarangHilang) aman, karena pasangan laporan temuan pasti laporan hilang.
    private BarangHilang cariPemilik(Barang temuan) {
        return (BarangHilang) getDaftar().cariById(temuan.getIdTerkait());
    }

    private VBox buatBagian(String judul, TableView<Barang> tabel) {
        Label labelJudul = new Label(judul);
        labelJudul.getStyleClass().add("subjudul");
        VBox.setVgrow(tabel, Priority.ALWAYS);

        VBox bagian = new VBox(6, labelJudul, tabel);
        VBox.setVgrow(bagian, Priority.ALWAYS);
        return bagian;
    }


    // POLYMORPHISM: menimpa segarkan() milik Halaman
    @Override
    public void segarkan() {
        isiTabel(tabelSiap, getDaftar().cariTahap(BarangTemuan.JENIS, Barang.TAHAP_COCOK));
        isiTabel(tabelRiwayat, getDaftar().cariTahap(BarangTemuan.JENIS, Barang.TAHAP_SELESAI));
    }


    private void serahkan() {
        Barang temuan = tabelSiap.getSelectionModel().getSelectedItem();
        if (temuan == null) {
            Pesan.peringatan("Belum Dipilih", "Pilih barang yang akan diserahkan.");
            return;
        }

        BarangHilang pemilik = cariPemilik(temuan);

        // Serah terima tidak bisa dibatalkan, jadi minta konfirmasi dulu
        boolean setuju = Pesan.konfirmasi("Konfirmasi Serah Terima",
                "Serahkan \"" + temuan.getNama() + "\" kepada " + pemilik.getNamaPelapor() + "?\n"
                + "Pastikan pemilik sudah menunjukkan identitas.");
        if (!setuju) {
            return;
        }

        try {
            proses.serahTerima(temuan.getId());
            segarkan();
            Pesan.info("Serah Terima Berhasil",
                    "Laporan temuan ID " + temuan.getId() + ": " + temuan.getStatus() + "\n"
                    + "Laporan hilang ID " + pemilik.getId() + ": " + pemilik.getStatus());
        } catch (LaporanException e) {
            Pesan.peringatan("Serah Terima Gagal", e.getMessage());
        }
    }
}
