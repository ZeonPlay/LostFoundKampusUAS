package lostfoundkampus.halaman;

import java.util.List;

import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import lostfoundkampus.model.Barang;
import lostfoundkampus.model.DaftarBarang;

// ABSTRACTION
// Halaman adalah induk dari keenam halaman aplikasi.
// Dibuat abstract karena tidak ada "halaman kosong": setiap halaman pasti
// punya isi sendiri (Beranda, Daftar Laporan, dan seterusnya).
//
// Yang disediakan class ini untuk semua halaman:
//   - judul dan keterangan di bagian atas
//   - akses ke data laporan (getDaftar)
//   - alat bantu membuat tabel (buatTabel, tambahKolom, isiTabel)
public abstract class Halaman {

    // ENCAPSULATION: atribut private, class anak memakai getter
    private final String judul;
    private final String keterangan;
    private final DaftarBarang daftar;
    private Parent tampilan;   // disusun saat halaman pertama kali dibuka

    public Halaman(String judul, String keterangan, DaftarBarang daftar) {
        this.judul = judul;
        this.keterangan = keterangan;
        this.daftar = daftar;
    }

    public String getJudul() {
        return judul;
    }

    protected DaftarBarang getDaftar() {
        return daftar;
    }


    // ===== Method yang diisi / boleh diganti class anak =====

    // ABSTRACTION: setiap halaman WAJIB menyusun isinya sendiri
    protected abstract Node buatIsi();

    // Dipanggil setiap kali halaman dibuka, supaya data yang tampil selalu terbaru.
    // Isinya kosong di sini. Halaman yang punya tabel atau angka akan meng-override method ini.
    public void segarkan() {
    }


    // ===== Tampilan halaman =====

    // Dipanggil JendelaUtama untuk menampilkan halaman ini.
    public Parent getTampilan() {
        // Tampilan disusun sekali saja, saat pertama kali diminta, lalu disimpan.
        // (Tidak disusun di constructor, karena saat constructor Halaman berjalan,
        //  komponen milik class anak seperti tabel dan tombol belum dibuat.)
        if (tampilan == null) {
            Label labelJudul = new Label(judul);
            labelJudul.getStyleClass().add("judul-halaman");

            Label labelKeterangan = new Label(keterangan);
            labelKeterangan.getStyleClass().add("keterangan-halaman");

            // POLYMORPHISM: buatIsi() yang dijalankan adalah milik halaman anaknya
            Node isi = buatIsi();
            VBox.setVgrow(isi, Priority.ALWAYS);

            VBox kotak = new VBox(labelJudul, labelKeterangan, isi);
            kotak.getStyleClass().add("halaman");
            tampilan = kotak;
        }
        return tampilan;
    }


    // ===== Alat bantu tabel (diwarisi semua halaman) =====

    // Membuat tabel kosong. teksSaatKosong muncul kalau tabel belum ada isinya.
    protected TableView<Barang> buatTabel(String teksSaatKosong) {
        TableView<Barang> tabel = new TableView<>();
        tabel.setPlaceholder(new Label(teksSaatKosong));
        tabel.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_ALL_COLUMNS);
        return tabel;
    }

    // Menambah satu kolom ke tabel.
    // namaAtribut menentukan getter yang dipanggil untuk mengisi kolom.
    // Contoh: "nama" -> getNama(), "status" -> getStatus(), "namaPenemu" -> getNamaPenemu()
    protected void tambahKolom(TableView<Barang> tabel, String judulKolom, String namaAtribut, double lebar) {
        TableColumn<Barang, Object> kolom = new TableColumn<>(judulKolom);
        kolom.setCellValueFactory(new PropertyValueFactory<>(namaAtribut));
        kolom.setPrefWidth(lebar);
        tabel.getColumns().add(kolom);
    }

    // Mengganti isi tabel dengan data baru
    protected void isiTabel(TableView<Barang> tabel, List<Barang> data) {
        tabel.getItems().setAll(data);
        // refresh() memaksa tabel menggambar ulang, karena status laporan bisa
        // berubah walaupun objek laporannya tetap objek yang sama
        tabel.refresh();
    }
}
