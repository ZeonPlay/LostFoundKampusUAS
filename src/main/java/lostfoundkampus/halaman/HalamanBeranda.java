package lostfoundkampus.halaman;

import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import lostfoundkampus.model.Barang;
import lostfoundkampus.model.BarangHilang;
import lostfoundkampus.model.BarangTemuan;
import lostfoundkampus.model.DaftarBarang;

// HALAMAN 1 - BERANDA (Anggota 1)
// Menampilkan ringkasan: 5 kartu angka dan tabel 5 laporan terbaru.
//
// INHERITANCE: mewarisi Halaman, jadi judul, keterangan, getDaftar(),
// dan alat bantu tabel sudah tersedia tanpa ditulis ulang.
public class HalamanBeranda extends Halaman {

    // Angka-angka di dalam kartu. Teksnya diisi di segarkan().
    private final Label angkaTotal = new Label();
    private final Label angkaHilang = new Label();
    private final Label angkaTemuan = new Label();
    private final Label angkaMenunggu = new Label();
    private final Label angkaSelesai = new Label();

    private final TableView<Barang> tabelTerbaru = buatTabel("Belum ada laporan.");

    public HalamanBeranda(DaftarBarang daftar) {
        super("Beranda", "Ringkasan laporan barang hilang dan temuan di kampus.", daftar);
    }


    // Menyusun tampilan: baris kartu di atas, tabel di bawah
    @Override
    protected Node buatIsi() {
        HBox barisKartu = new HBox(12);
        barisKartu.getChildren().add(buatKartu(angkaTotal, "Total laporan"));
        barisKartu.getChildren().add(buatKartu(angkaHilang, "Barang hilang belum ditemukan"));
        barisKartu.getChildren().add(buatKartu(angkaTemuan, "Temuan menunggu pemilik"));
        barisKartu.getChildren().add(buatKartu(angkaMenunggu, "Menunggu serah terima"));
        barisKartu.getChildren().add(buatKartu(angkaSelesai, "Sudah dikembalikan"));

        tambahKolom(tabelTerbaru, "ID", "id", 50);
        tambahKolom(tabelTerbaru, "Jenis", "jenis", 80);
        tambahKolom(tabelTerbaru, "Nama Barang", "nama", 180);
        tambahKolom(tabelTerbaru, "Lokasi", "lokasi", 180);
        tambahKolom(tabelTerbaru, "Status", "status", 140);
        VBox.setVgrow(tabelTerbaru, Priority.ALWAYS);

        Label judulTabel = new Label("Laporan terbaru");
        judulTabel.getStyleClass().add("subjudul");

        VBox bagianTabel = new VBox(8, judulTabel, tabelTerbaru);
        VBox.setVgrow(bagianTabel, Priority.ALWAYS);

        return new VBox(16, barisKartu, bagianTabel);
    }

    // Satu kartu = angka besar + keterangan di bawahnya
    private VBox buatKartu(Label angka, String keterangan) {
        angka.getStyleClass().add("kartu-angka");

        Label labelKeterangan = new Label(keterangan);
        labelKeterangan.getStyleClass().add("kartu-label");
        labelKeterangan.setWrapText(true);

        VBox kartu = new VBox(4, angka, labelKeterangan);
        kartu.getStyleClass().add("kartu");
        kartu.setMaxWidth(Double.MAX_VALUE);
        HBox.setHgrow(kartu, Priority.ALWAYS);   // semua kartu sama lebar
        return kartu;
    }


    // POLYMORPHISM: menimpa segarkan() milik Halaman.
    // Dipanggil setiap kali menu Beranda diklik, jadi angkanya selalu terbaru.
    @Override
    public void segarkan() {
        DaftarBarang daftar = getDaftar();

        angkaTotal.setText("" + daftar.jumlah());
        angkaHilang.setText("" + daftar.hitung(BarangHilang.JENIS, Barang.TAHAP_AKTIF));
        angkaTemuan.setText("" + daftar.hitung(BarangTemuan.JENIS, Barang.TAHAP_AKTIF));

        // Satu pasangan = 1 temuan + 1 hilang.
        // Cukup hitung sisi temuannya saja, supaya angkanya tidak dobel.
        angkaMenunggu.setText("" + daftar.hitung(BarangTemuan.JENIS, Barang.TAHAP_COCOK));
        angkaSelesai.setText("" + daftar.hitung(BarangTemuan.JENIS, Barang.TAHAP_SELESAI));

        isiTabel(tabelTerbaru, daftar.terbaru(5));
    }
}
